package com.tencent.liteav.videoconsumer2;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.Range;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.b.b;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.common.MediaCodecAbility;
import com.tencent.liteav.videobase.utils.d;
import com.tencent.liteav.videoconsumer.a.a;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class HardwareVideoDecoder2 implements SurfaceTexture.OnFrameAvailableListener {
    private static final int DRAIN_ERROR = -1;
    private static final int DRAIN_SUCCESS = 0;
    private static final int DRAIN_SUCCESS_MEET_END_OF_STREAM = 1;
    private static final int INVALID_COLOR_FORMAT = 0;
    private Surface mExternalSurface;
    private int mHeight;
    private boolean mIsHevc;
    private boolean mIsRealTime;
    private boolean mIsStarted;
    private long mNativeVideoDecoderImplAndroid;
    private Surface mOutputSurface;
    private SurfaceTexture mSurfaceTexture;
    private final String mTAG;
    private boolean mUseAsyncMode;
    private boolean mUseByteBuffer;
    private boolean mUseSoftwareDecoder;
    private int mWidth;
    private final b mThrottlers = new b();
    private MediaCodec mMediaCodec = null;
    private final Queue<Integer> mInputBufferQueue = new LinkedList();
    private final Queue<Pair<Integer, MediaCodec.BufferInfo>> mOutputBufferQueue = new LinkedList();
    private boolean mEnableLimitMaxDecFrameBufferingInH264Sps = true;
    private final com.tencent.liteav.videoconsumer.a.a mSPSModifier = new com.tencent.liteav.videoconsumer.a.a();
    private long mLastPresentationTimeUs = 0;

    public HardwareVideoDecoder2(String str, boolean z16, boolean z17, int i16, int i17, boolean z18, boolean z19, boolean z26, long j16) {
        this.mUseSoftwareDecoder = false;
        this.mUseByteBuffer = false;
        this.mUseAsyncMode = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mIsHevc = false;
        this.mTAG = str + "HardwareVideoDecoder2";
        this.mIsRealTime = z16;
        this.mUseSoftwareDecoder = z18;
        this.mUseByteBuffer = z19;
        this.mUseAsyncMode = z26;
        this.mNativeVideoDecoderImplAndroid = j16;
        this.mWidth = i16;
        this.mHeight = i17;
        this.mIsHevc = z17;
    }

    private boolean configureDecoder(MediaCodec mediaCodec, MediaFormat mediaFormat, Surface surface) {
        try {
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
            mediaCodec.setVideoScalingMode(1);
            mediaCodec.start();
            LiteavLog.i(this.mTAG, "Start MediaCodec(%s) success.", mediaCodec.getName());
            return true;
        } catch (Throwable th6) {
            LiteavLog.e(this.mTAG, "Configure MediaCodec failed: ", th6);
            return false;
        }
    }

    private void destroyMediaCodec(MediaCodec mediaCodec) {
        if (mediaCodec != null) {
            try {
                try {
                    LiteavLog.i(this.mTAG, "mediaCodec stop");
                    mediaCodec.stop();
                    LiteavLog.i(this.mTAG, "mediaCodec release");
                    mediaCodec.release();
                } catch (Throwable th6) {
                    LiteavLog.e(this.mTAG, "release MediaCodec failed.", th6);
                }
            } catch (Throwable th7) {
                try {
                    LiteavLog.e(this.mTAG, "Stop MediaCodec failed." + th7.getMessage());
                    LiteavLog.i(this.mTAG, "mediaCodec release");
                    mediaCodec.release();
                } catch (Throwable th8) {
                    try {
                        LiteavLog.i(this.mTAG, "mediaCodec release");
                        mediaCodec.release();
                    } catch (Throwable th9) {
                        LiteavLog.e(this.mTAG, "release MediaCodec failed.", th9);
                    }
                    throw th8;
                }
            }
        }
    }

    private int drainDecodedFrameAsyncMode() {
        if (this.mOutputBufferQueue.isEmpty()) {
            return -1;
        }
        Pair<Integer, MediaCodec.BufferInfo> pairPoll = this.mOutputBufferQueue.poll();
        int iIntValue = ((Integer) pairPoll.first).intValue();
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) pairPoll.second;
        this.mLastPresentationTimeUs = bufferInfo.presentationTimeUs;
        if ((bufferInfo.flags & 4) != 0) {
            LiteavLog.i(this.mTAG, "meet end of stream.");
            this.mMediaCodec.releaseOutputBuffer(iIntValue, true);
            return 1;
        }
        int iHandleOutputBuffer = this.mUseByteBuffer ? handleOutputBuffer(iIntValue, bufferInfo) : 0;
        this.mMediaCodec.releaseOutputBuffer(iIntValue, true);
        if (this.mExternalSurface != null) {
            long millis = TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs);
            long j16 = this.mNativeVideoDecoderImplAndroid;
            if (j16 != 0) {
                nativeOnDecodedFrameWithSurface(j16, millis);
            }
        }
        return iHandleOutputBuffer;
    }

    private int drainDecodedFrameSyncMode() {
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBuffer;
        int i16 = 0;
        while (true) {
            if (i16 >= 3 || (iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer((bufferInfo = new MediaCodec.BufferInfo()), TimeUnit.MILLISECONDS.toMicros(10L))) == -1) {
                return -1;
            }
            if (iDequeueOutputBuffer == -3) {
                LiteavLog.i(this.mTAG, "on output buffers changed");
            } else if (iDequeueOutputBuffer == -2) {
                outputFormatChange();
            } else {
                if (iDequeueOutputBuffer >= 0) {
                    this.mLastPresentationTimeUs = bufferInfo.presentationTimeUs;
                    if ((bufferInfo.flags & 4) != 0) {
                        LiteavLog.i(this.mTAG, "meet end of stream.");
                        this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                        return 1;
                    }
                    int iHandleOutputBuffer = this.mUseByteBuffer ? handleOutputBuffer(iDequeueOutputBuffer, bufferInfo) : 0;
                    this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    if (this.mExternalSurface != null) {
                        long millis = TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs);
                        long j16 = this.mNativeVideoDecoderImplAndroid;
                        if (j16 != 0) {
                            nativeOnDecodedFrameWithSurface(j16, millis);
                        }
                    }
                    return iHandleOutputBuffer;
                }
                LiteavLog.d(this.mTAG, "dequeueOutputBuffer get invalid index: %d", Integer.valueOf(iDequeueOutputBuffer));
            }
            i16++;
        }
        return -1;
    }

    private boolean feedDataToMediaCodec(EncodedVideoFrame encodedVideoFrame) throws MediaCodec.CryptoException {
        ByteBuffer inputBuffer;
        int i16;
        ByteBuffer byteBuffer;
        if (this.mMediaCodec == null) {
            LiteavLog.w(this.mTAG, "MediaCodec is stopped.");
            return false;
        }
        if (encodedVideoFrame == null || (!encodedVideoFrame.isEosFrame && ((byteBuffer = encodedVideoFrame.data) == null || byteBuffer.remaining() == 0))) {
            LiteavLog.w(this.mTAG, "receive empty buffer.");
            return true;
        }
        if (!this.mUseAsyncMode) {
            ByteBuffer[] inputBuffers = this.mMediaCodec.getInputBuffers();
            if (inputBuffers == null || inputBuffers.length == 0) {
                LiteavLog.e(this.mTAG, "get invalid input buffers.");
                return false;
            }
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(10000L);
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            inputBuffer = inputBuffers[iDequeueInputBuffer];
            i16 = iDequeueInputBuffer;
        } else {
            if (this.mInputBufferQueue.isEmpty()) {
                return false;
            }
            int iIntValue = this.mInputBufferQueue.poll().intValue();
            inputBuffer = this.mMediaCodec.getInputBuffer(iIntValue);
            i16 = iIntValue;
        }
        if (encodedVideoFrame.isEosFrame) {
            LiteavLog.i(this.mTAG, "feedDataToMediaCodec BUFFER_FLAG_END_OF_STREAM");
            this.mMediaCodec.queueInputBuffer(i16, 0, 0, 0L, 4);
        } else {
            limitMaxDecFrameBufferingInH264Sps(encodedVideoFrame);
            int iRemaining = encodedVideoFrame.data.remaining();
            inputBuffer.put(encodedVideoFrame.data);
            this.mMediaCodec.queueInputBuffer(i16, 0, iRemaining, TimeUnit.MILLISECONDS.toMicros(encodedVideoFrame.pts), 0);
        }
        return true;
    }

    private byte[] getSpsData(byte[] bArr, int[] iArr) {
        int nextNALHeaderPos = 0;
        while (true) {
            if (nextNALHeaderPos + 4 >= bArr.length || (nextNALHeaderPos = EncodedVideoFrame.getNextNALHeaderPos(nextNALHeaderPos, ByteBuffer.wrap(bArr))) < 0) {
                break;
            }
            if ((bArr[nextNALHeaderPos] & 31) == 7) {
                iArr[0] = nextNALHeaderPos;
                break;
            }
        }
        int i16 = iArr[0];
        if (i16 < 0) {
            return null;
        }
        int length = bArr.length - i16;
        while (true) {
            int i17 = i16 + 3;
            if (i17 < bArr.length) {
                byte b16 = bArr[i16];
                if ((b16 == 0 && bArr[i16 + 1] == 0 && bArr[i16 + 2] == 1) || (b16 == 0 && bArr[i16 + 1] == 0 && bArr[i16 + 2] == 0 && bArr[i17] == 1)) {
                    break;
                }
                i16++;
            } else {
                break;
            }
        }
        length = i16 - iArr[0];
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, iArr[0], bArr2, 0, length);
        return bArr2;
    }

    private int getSupportedByteBufferColorFormat(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        boolean z16 = false;
        boolean z17 = false;
        for (int i16 : codecCapabilities.colorFormats) {
            if (i16 == 19) {
                z16 = true;
            } else if (i16 == 21) {
                z17 = true;
            }
        }
        if (z16) {
            return 19;
        }
        if (z17) {
            return 21;
        }
        LiteavLog.e(this.mTAG, "I420/NV12 not found, formats: " + Arrays.toString(codecCapabilities.colorFormats));
        return 0;
    }

    private void handleDecoderError(int i16) {
        long j16 = this.mNativeVideoDecoderImplAndroid;
        if (j16 != 0) {
            nativeOnDecodedFrameFailed(j16, i16);
        }
    }

    private int handleOutputBuffer(int i16, MediaCodec.BufferInfo bufferInfo) {
        int value;
        synchronized (this) {
            ByteBuffer outputBuffer = this.mMediaCodec.getOutputBuffer(i16);
            outputBuffer.position(bufferInfo.offset);
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            outputBuffer.rewind();
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            int integer = outputFormat.getInteger("color-format");
            if (integer == 19) {
                value = GLConstants.PixelFormatType.I420.getValue();
            } else {
                if (integer != 21) {
                    LiteavLog.e(this.mTAG, "Unsupported color format:".concat(String.valueOf(integer)));
                    handleDecoderError(6);
                    return -1;
                }
                value = GLConstants.PixelFormatType.NV12.getValue();
            }
            int i17 = value;
            int integer2 = outputFormat.getInteger("width");
            int integer3 = outputFormat.getInteger("height");
            int iAbs = (outputFormat.containsKey("crop-right") && outputFormat.containsKey("crop-left")) ? Math.abs(outputFormat.getInteger("crop-right") - outputFormat.getInteger("crop-left")) + 1 : integer2;
            int iAbs2 = (outputFormat.containsKey("crop-bottom") && outputFormat.containsKey("crop-top")) ? Math.abs(outputFormat.getInteger("crop-bottom") - outputFormat.getInteger("crop-top")) + 1 : integer3;
            if (outputFormat.containsKey("stride")) {
                integer2 = outputFormat.getInteger("stride");
            }
            int i18 = integer2;
            int integer4 = outputFormat.containsKey("slice-height") ? outputFormat.getInteger("slice-height") : integer3;
            long millis = TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs);
            long j16 = this.mNativeVideoDecoderImplAndroid;
            if (j16 != 0) {
                nativeOnByteBuffer(j16, i17, outputBuffer, bufferInfo.size, iAbs, iAbs2, i18, integer4, millis);
            }
            return 0;
        }
    }

    private boolean initializeSurface(int i16) {
        synchronized (this) {
            try {
                this.mSurfaceTexture = new SurfaceTexture(i16);
                this.mOutputSurface = new Surface(this.mSurfaceTexture);
                this.mSurfaceTexture.setOnFrameAvailableListener(this);
            } catch (Surface.OutOfResourcesException e16) {
                LiteavLog.e(this.mTAG, "Initialize surface failed: ", e16);
                return false;
            }
        }
        LiteavLog.i(this.mTAG, "Initialize surface ok.");
        return true;
    }

    private boolean isResolutionSupported(MediaCodecInfo.CodecCapabilities codecCapabilities, int i16, int i17) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21 || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return true;
        }
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        if (supportedWidths == null || supportedHeights == null) {
            return true;
        }
        if (i16 < ((Integer) supportedWidths.getLower()).intValue() || i17 < ((Integer) supportedHeights.getLower()).intValue()) {
            LiteavLog.e(this.mTAG, "Resolution %dx%d below range: %sx%s", Integer.valueOf(i16), Integer.valueOf(i17), supportedWidths.toString(), supportedHeights.toString());
            return false;
        }
        if (i16 > ((Integer) supportedWidths.getUpper()).intValue() || i17 > ((Integer) supportedHeights.getUpper()).intValue()) {
            LiteavLog.w(this.mTAG, "Resolution %dx%d above range: %sx%s", Integer.valueOf(i16), Integer.valueOf(i17), supportedWidths.toString(), supportedHeights.toString());
        }
        return true;
    }

    public static /* synthetic */ boolean lambda$limitMaxDecFrameBufferingInH264Sps$0(HardwareVideoDecoder2 hardwareVideoDecoder2, int i16, int i17, int i18, int i19) {
        LiteavLog.e(hardwareVideoDecoder2.mTAG, "frame cropping flag exist, crop[l:" + i16 + ",r:" + i17 + ",t:" + i18 + ",b:" + i19 + "]");
        hardwareVideoDecoder2.mEnableLimitMaxDecFrameBufferingInH264Sps = false;
        long j16 = hardwareVideoDecoder2.mNativeVideoDecoderImplAndroid;
        if (j16 != 0) {
            hardwareVideoDecoder2.nativeOnFrameFlagCropExist(j16, i16, i17, i18, i19);
        }
        return false;
    }

    private void limitMaxDecFrameBufferingInH264Sps(EncodedVideoFrame encodedVideoFrame) {
        byte[] bArrA;
        byte[] bArr;
        ByteBuffer byteBufferB;
        byte[] bArr2;
        boolean z16;
        byte b16;
        if (encodedVideoFrame.isIDRFrame() && encodedVideoFrame.codecType == CodecType.H264 && this.mEnableLimitMaxDecFrameBufferingInH264Sps && this.mIsRealTime && (bArrA = d.a(encodedVideoFrame.data.remaining())) != null) {
            encodedVideoFrame.data.get(bArrA);
            encodedVideoFrame.data.rewind();
            int[] iArr = {-1};
            byte[] spsData = getSpsData(bArrA, iArr);
            if (spsData == null || iArr[0] < 0) {
                return;
            }
            try {
                com.tencent.liteav.videoconsumer.a.a aVar = this.mSPSModifier;
                a.InterfaceC0014a interfaceC0014a = new a.InterfaceC0014a(this) { // from class: com.tencent.liteav.videoconsumer2.a

                    /* renamed from: a, reason: collision with root package name */
                    private final HardwareVideoDecoder2 f28519a;

                    {
                        this.f28519a = this;
                    }

                    @Override // com.tencent.liteav.videoconsumer.a.a.InterfaceC0014a
                    public final boolean a(int i16, int i17, int i18, int i19) {
                        return HardwareVideoDecoder2.lambda$limitMaxDecFrameBufferingInH264Sps$0(this.f28519a, i16, i17, i18, i19);
                    }
                };
                byte[] bArr3 = new byte[spsData.length];
                int i16 = 0;
                int i17 = 0;
                while (i16 < spsData.length) {
                    if (i16 < spsData.length - 3 && (b16 = spsData[i16]) == 0) {
                        int i18 = i16 + 1;
                        if (spsData[i18] == 0 && spsData[i16 + 2] == 3) {
                            int i19 = i16 + 3;
                            if (spsData[i19] <= 3) {
                                int i26 = i17 + 1;
                                bArr3[i17] = b16;
                                i17 = i26 + 1;
                                bArr3[i26] = spsData[i18];
                                i16 = i19;
                            }
                        }
                    }
                    bArr3[i17] = spsData[i16];
                    i16++;
                    i17++;
                }
                if (i17 != spsData.length) {
                    bArr2 = new byte[i17];
                    System.arraycopy(bArr3, 0, bArr2, 0, i17);
                } else {
                    bArr2 = null;
                }
                if (bArr2 != null) {
                    z16 = true;
                } else {
                    bArr2 = spsData;
                    z16 = false;
                }
                byte[] bArrA2 = aVar.a(new ByteArrayInputStream(bArr2), interfaceC0014a);
                if (bArrA2 != null && z16) {
                    bArrA2 = com.tencent.liteav.videoconsumer.a.a.a(bArrA2);
                }
                bArr = bArrA2;
            } catch (Throwable th6) {
                LiteavLog.e(this.mTAG, "modify dec buffer error ", th6);
                bArr = null;
            }
            if (bArr == null || (byteBufferB = d.b((bArrA.length - spsData.length) + bArr.length)) == null) {
                return;
            }
            encodedVideoFrame.data = byteBufferB;
            int i27 = iArr[0];
            if (i27 > 0) {
                byteBufferB.put(bArrA, 0, i27);
            }
            encodedVideoFrame.data.put(bArr);
            ByteBuffer byteBuffer = encodedVideoFrame.data;
            int i28 = iArr[0];
            byteBuffer.put(bArrA, spsData.length + i28, (bArrA.length - i28) - spsData.length);
            encodedVideoFrame.data.rewind();
        }
    }

    private native void nativeOnByteBuffer(long j16, int i16, ByteBuffer byteBuffer, int i17, int i18, int i19, int i26, int i27, long j17);

    private native void nativeOnDecodedFrameFailed(long j16, int i16);

    private native void nativeOnDecodedFrameWithSurface(long j16, long j17);

    private native void nativeOnFrameAvailable(long j16, long j17);

    private native void nativeOnFrameFlagCropExist(long j16, int i16, int i17, int i18, int i19);

    private native void nativeOnInputBufferAvailable(long j16);

    private native void nativeOnOutputBufferAvailable(long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaCodecError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecOutputBufferAvailable: MediaCodec changed.");
            return;
        }
        LiteavLog.e(this.mTAG, "onMediaCodecError: " + codecException.toString());
        handleDecoderError(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaCodecInputBufferAvailable(MediaCodec mediaCodec, int i16) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecInputBufferAvailable: MediaCodec changed.");
            return;
        }
        this.mInputBufferQueue.offer(Integer.valueOf(i16));
        long j16 = this.mNativeVideoDecoderImplAndroid;
        if (j16 != 0) {
            nativeOnInputBufferAvailable(j16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaCodecOutputBufferAvailable(MediaCodec mediaCodec, int i16, MediaCodec.BufferInfo bufferInfo) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecOutputBufferAvailable: MediaCodec changed.");
            return;
        }
        this.mOutputBufferQueue.offer(new Pair<>(Integer.valueOf(i16), bufferInfo));
        long j16 = this.mNativeVideoDecoderImplAndroid;
        if (j16 != 0) {
            nativeOnOutputBufferAvailable(j16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaCodecOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecOutputFormatChanged: MediaCodec changed.");
        } else {
            LiteavLog.i(this.mTAG, "onMediaCodecOutputFormatChanged: ".concat(String.valueOf(mediaFormat)));
        }
    }

    private void outputFormatChange() {
        LiteavLog.i(this.mTAG, "decode output format changed: ".concat(String.valueOf(this.mMediaCodec.getOutputFormat())));
    }

    private void setCallback(MediaCodec mediaCodec) {
        MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: com.tencent.liteav.videoconsumer2.HardwareVideoDecoder2.1
            @Override // android.media.MediaCodec.Callback
            public final void onError(MediaCodec mediaCodec2, MediaCodec.CodecException codecException) {
                HardwareVideoDecoder2.this.onMediaCodecError(mediaCodec2, codecException);
            }

            @Override // android.media.MediaCodec.Callback
            public final void onInputBufferAvailable(MediaCodec mediaCodec2, int i16) {
                HardwareVideoDecoder2.this.onMediaCodecInputBufferAvailable(mediaCodec2, i16);
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputBufferAvailable(MediaCodec mediaCodec2, int i16, MediaCodec.BufferInfo bufferInfo) {
                HardwareVideoDecoder2.this.onMediaCodecOutputBufferAvailable(mediaCodec2, i16, bufferInfo);
            }

            @Override // android.media.MediaCodec.Callback
            public final void onOutputFormatChanged(MediaCodec mediaCodec2, MediaFormat mediaFormat) {
                HardwareVideoDecoder2.this.onMediaCodecOutputFormatChanged(mediaCodec2, mediaFormat);
            }
        };
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            mediaCodec.setCallback(callback);
        } else {
            mediaCodec.setCallback(callback, new Handler(Looper.myLooper()));
        }
    }

    private int startInternal() {
        Surface surface;
        int i16;
        try {
            com.tencent.liteav.videobase.utils.b bVar = new com.tencent.liteav.videobase.utils.b();
            bVar.f28325c = this.mIsHevc ? "video/hevc" : "video/avc";
            bVar.f28323a = this.mWidth;
            bVar.f28324b = this.mHeight;
            bVar.f28326d = this.mIsRealTime;
            MediaFormat mediaFormatA = bVar.a();
            String string = mediaFormatA.getString("mime");
            LiteavLog.i(this.mTAG, "Start with media format: ".concat(String.valueOf(mediaFormatA)));
            MediaCodec mediaCodecCreateMediaCodecInternal = createMediaCodecInternal(this.mUseSoftwareDecoder, string);
            this.mMediaCodec = mediaCodecCreateMediaCodecInternal;
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecCreateMediaCodecInternal.getCodecInfo().getCapabilitiesForType(string);
            int i17 = this.mWidth;
            if (i17 > 0 && (i16 = this.mHeight) > 0 && !isResolutionSupported(capabilitiesForType, i17, i16)) {
                return 18;
            }
            if (this.mUseByteBuffer) {
                int supportedByteBufferColorFormat = getSupportedByteBufferColorFormat(capabilitiesForType);
                if (supportedByteBufferColorFormat == 0) {
                    return 6;
                }
                mediaFormatA.setInteger("color-format", supportedByteBufferColorFormat);
            }
            if (this.mUseAsyncMode) {
                setCallback(this.mMediaCodec);
            }
            if (this.mUseByteBuffer) {
                surface = null;
            } else {
                surface = this.mExternalSurface;
                if (surface == null) {
                    surface = this.mOutputSurface;
                }
            }
            boolean zConfigureDecoder = configureDecoder(this.mMediaCodec, mediaFormatA, surface);
            if (!zConfigureDecoder && this.mIsRealTime) {
                this.mIsRealTime = false;
                bVar.f28326d = false;
                zConfigureDecoder = configureDecoder(this.mMediaCodec, bVar.a(), surface);
            }
            if (!zConfigureDecoder) {
                return 1;
            }
            this.mIsStarted = true;
            LiteavLog.i(this.mTAG, "Start succeed");
            return 0;
        } catch (Throwable th6) {
            LiteavLog.e(this.mTAG, "Start MediaCodec failed: ", th6);
            return 1;
        }
    }

    private void uninitializeSurface() {
        LiteavLog.i(this.mTAG, "Uninitialize surface");
        synchronized (this) {
            Surface surface = this.mOutputSurface;
            if (surface != null) {
                surface.release();
                this.mOutputSurface = null;
            }
            SurfaceTexture surfaceTexture = this.mSurfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.mSurfaceTexture = null;
            }
        }
    }

    public MediaCodec createMediaCodecInternal(boolean z16, String str) {
        if (!z16) {
            return MediaCodec.createDecoderByType(str);
        }
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            if (!mediaCodecInfo.isEncoder()) {
                for (String str2 : supportedTypes) {
                    if (str2.contains(str) && MediaCodecAbility.isSoftOnlyDecoder(mediaCodecInfo)) {
                        LiteavLog.i(this.mTAG, "Use soft only decoder:%s", mediaCodecInfo.getName());
                        return MediaCodec.createByCodecName(mediaCodecInfo.getName());
                    }
                }
            }
        }
        return MediaCodec.createDecoderByType(str);
    }

    public boolean decodeFrame(EncodedVideoFrame encodedVideoFrame) {
        if (this.mMediaCodec == null) {
            LiteavLog.w(this.mTAG, "MediaCodec is stopped.");
            return false;
        }
        if (encodedVideoFrame == null) {
            return true;
        }
        try {
            if (!feedDataToMediaCodec(encodedVideoFrame)) {
                encodedVideoFrame.release();
                return false;
            }
        } catch (Throwable th6) {
            LiteavLog.e(this.mTAG, "Feed data failed: ", th6);
            handleDecoderError(4);
        }
        encodedVideoFrame.release();
        return true;
    }

    public int drainDecodedFrame() {
        try {
            return this.mUseAsyncMode ? drainDecodedFrameAsyncMode() : drainDecodedFrameSyncMode();
        } catch (Throwable th6) {
            LiteavLog.e(this.mTAG, "Drain frame failed: ", th6);
            handleDecoderError(4);
            return -1;
        }
    }

    public int getValidInputBufferCount() {
        return this.mInputBufferQueue.size();
    }

    public int getValidOutputBufferCount() {
        return this.mOutputBufferQueue.size();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            SurfaceTexture surfaceTexture2 = this.mSurfaceTexture;
            if (surfaceTexture2 != null && surfaceTexture2 == surfaceTexture) {
                long millis = TimeUnit.MICROSECONDS.toMillis(this.mLastPresentationTimeUs);
                long j16 = this.mNativeVideoDecoderImplAndroid;
                if (j16 != 0) {
                    nativeOnFrameAvailable(j16, millis);
                }
            }
        }
    }

    public void resetNativeHandle() {
        this.mNativeVideoDecoderImplAndroid = 0L;
    }

    public void setEnableVui(boolean z16) {
        this.mEnableLimitMaxDecFrameBufferingInH264Sps = z16;
    }

    public int start(int i16) {
        if (this.mIsStarted) {
            return 0;
        }
        LiteavLog.i(this.mTAG, "Start: texture_id = %d", Integer.valueOf(i16));
        if (!this.mUseByteBuffer && !initializeSurface(i16)) {
            return 16;
        }
        int iStartInternal = startInternal();
        if (iStartInternal != 0) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
            uninitializeSurface();
        }
        return iStartInternal;
    }

    public void stop() {
        LiteavLog.i(this.mTAG, "stop");
        if (this.mIsStarted) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
            uninitializeSurface();
            this.mIsStarted = false;
            this.mExternalSurface = null;
        }
    }

    public float[] updateTexImage() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture == null) {
            return null;
        }
        try {
            float[] fArr = new float[16];
            surfaceTexture.updateTexImage();
            this.mSurfaceTexture.getTransformMatrix(fArr);
            return fArr;
        } catch (Throwable th6) {
            LiteavLog.w(this.mThrottlers.a("updateImage"), this.mTAG, "updateTexImage exception: ".concat(String.valueOf(th6)), new Object[0]);
            return null;
        }
    }

    public int start(Surface surface) {
        if (this.mIsStarted) {
            return 0;
        }
        LiteavLog.i(this.mTAG, "Start with surface ".concat(String.valueOf(surface)));
        if (surface == null) {
            return 17;
        }
        this.mExternalSurface = surface;
        int iStartInternal = startInternal();
        if (iStartInternal != 0) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
        }
        return iStartInternal;
    }
}
