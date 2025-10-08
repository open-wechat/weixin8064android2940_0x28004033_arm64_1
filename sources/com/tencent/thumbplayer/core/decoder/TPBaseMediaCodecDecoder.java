package com.tencent.thumbplayer.core.decoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.tencent.thumbplayer.core.common.TPCodecUtils;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.tmediacodec.TCodecManager;
import com.tencent.thumbplayer.tmediacodec.TMediaCodec;
import com.tencent.thumbplayer.tmediacodec.callback.SimpleCodecCallback;
import com.tencent.thumbplayer.tmediacodec.util.ILogProxy;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes13.dex */
public abstract class TPBaseMediaCodecDecoder implements ITPMediaCodecDecoder {
    private static final int DUMP_BYTE_BUFFER_BYTES = 100;
    private static final int DUMP_ONE_LINE_BYTES = 20;
    private static final int MEDIA_CODEC_ERROR_INDEX = -1000;
    private static long MEDIA_CODEC_INPUT_TIMEOUT_US = 2000;
    private static long MEDIA_CODEC_OUTPUT_TIMEOUT_US = 2000;
    private static final int MSG_FLUSH = 1002;
    private static final int MSG_RELEASE = 1003;
    private static final int MSG_RELEASE_OUTPUT_BUFFER = 1000;
    private static final String MSG_RELEASE_OUTPUT_BUFFER_INDEX_KEY = "index";
    private static final String MSG_RELEASE_OUTPUT_BUFFER_RENDER_KEY = "render";
    private static final String MSG_RELEASE_OUTPUT_BUFFER_RENDER_TIME_NS_KEY = "renderTimestampNs";
    private static final int MSG_SET_OUTPUT_SURFACE = 1001;
    private static boolean sTMediaCodecInited;
    protected int mCodecId;
    private TMediaCodec mCodec = null;
    protected Surface mSurface = null;
    protected boolean mStarted = false;
    private TPFrameInfo mFrameInfo = new TPFrameInfo();
    private boolean mEnableSetOutputSurfaceApi = false;
    private boolean mEnableReleaseOutputBufferWithTimestamp = false;
    private MediaCodec.CryptoInfo mCryptoInfo = null;
    protected MediaCrypto mMediaCrypto = null;
    protected boolean mEnableAsyncMode = false;
    private HandlerThread mDecodeThread = null;
    private AsyncDecodeHandler mDecoderHandler = null;
    private BlockingQueue<Integer> mInputQueue = new LinkedBlockingQueue();
    private BlockingQueue<TPFrameInfo> mOutputQueue = new LinkedBlockingQueue();
    protected int mEnableRendererSharpen = 0;
    protected boolean mEnableHdrCustomRender = false;
    protected String mSharpenShaderPath = "assets/shaders";
    protected boolean mSwitchEnableRendererSharpen = true;
    protected boolean mEnableDefaultCodecForDolby = false;
    protected boolean mIsDolbyCodecFallback = false;
    private boolean mRestartCodecOnException = false;
    protected int mDrmType = -1;
    private boolean mEnableAudioPassThrough = false;
    protected boolean mEnableMediaCodecReuse = false;
    private final Object mThreadLock = new Object();
    private int mHandlerResult = 0;

    /* renamed from: com.tencent.thumbplayer.core.decoder.TPBaseMediaCodecDecoder$1 */
    public class AnonymousClass1 implements ILogProxy {
        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void d(String str, String str2) {
            TPNativeLog.printLog(1, str, str2);
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void e(String str, String str2, Throwable th6) {
            TPNativeLog.printLog(4, str, str2);
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void i(String str, String str2) {
            TPNativeLog.printLog(2, str, str2);
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void v(String str, String str2) {
            TPNativeLog.printLog(0, str, str2);
        }

        @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
        public void w(String str, String str2, Throwable th6) {
            TPNativeLog.printLog(3, str, str2);
        }
    }

    /* renamed from: com.tencent.thumbplayer.core.decoder.TPBaseMediaCodecDecoder$2 */
    public class AnonymousClass2 extends SimpleCodecCallback {
        public AnonymousClass2() {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.callback.SimpleCodecCallback, com.tencent.thumbplayer.tmediacodec.callback.CodecCallback
        public void onReuseCodecAPIException(String str, Throwable th6) {
            super.onReuseCodecAPIException(str, th6);
            TPMediaCodecManager.onMediaCodecException(TPBaseMediaCodecDecoder.this.mCodecId, str);
        }

        @Override // com.tencent.thumbplayer.tmediacodec.callback.SimpleCodecCallback, com.tencent.thumbplayer.tmediacodec.callback.CodecCallback
        public void onStarted(Boolean bool, String str) {
            super.onStarted(bool, str);
            TPMediaCodecManager.onMediaCodecReady(TPBaseMediaCodecDecoder.this.mCodecId, str);
        }
    }

    public class AsyncDecodeHandler extends Handler {
        public AsyncDecodeHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iOnReleaseOutputBuffer;
            synchronized (TPBaseMediaCodecDecoder.this.mThreadLock) {
                switch (message.what) {
                    case 1000:
                        iOnReleaseOutputBuffer = TPBaseMediaCodecDecoder.this.onReleaseOutputBuffer(message.getData());
                        break;
                    case 1001:
                        iOnReleaseOutputBuffer = TPBaseMediaCodecDecoder.this.onSetOutputSurface((Surface) message.obj);
                        break;
                    case 1002:
                        iOnReleaseOutputBuffer = TPBaseMediaCodecDecoder.this.onFlush();
                        break;
                    case 1003:
                        iOnReleaseOutputBuffer = TPBaseMediaCodecDecoder.this.onRelease();
                        break;
                    default:
                        iOnReleaseOutputBuffer = 0;
                        break;
                }
                TPBaseMediaCodecDecoder.this.handleMessageComplete(iOnReleaseOutputBuffer);
            }
        }
    }

    public class BufferCallback extends TMediaCodec.Callback {
        private BufferCallback() {
        }

        @Override // com.tencent.thumbplayer.tmediacodec.TMediaCodec.Callback
        public void onError(TMediaCodec tMediaCodec, MediaCodec.CodecException codecException) {
            TPNativeLog.printLog(4, TPBaseMediaCodecDecoder.this.getLogTag(), "onError: " + TPBaseMediaCodecDecoder.this.getStackTrace(codecException));
            TPBaseMediaCodecDecoder.this.handleRelease();
        }

        @Override // com.tencent.thumbplayer.tmediacodec.TMediaCodec.Callback
        public void onInputBufferAvailable(TMediaCodec tMediaCodec, int i16) throws InterruptedException {
            try {
                TPBaseMediaCodecDecoder.this.mInputQueue.put(Integer.valueOf(i16));
            } catch (Exception e16) {
                TPNativeLog.printLog(3, TPBaseMediaCodecDecoder.this.getLogTag(), TPBaseMediaCodecDecoder.this.getStackTrace(e16));
            }
        }

        @Override // com.tencent.thumbplayer.tmediacodec.TMediaCodec.Callback
        public void onOutputBufferAvailable(TMediaCodec tMediaCodec, int i16, MediaCodec.BufferInfo bufferInfo) throws InterruptedException {
            try {
                TPFrameInfo tPFrameInfo = new TPFrameInfo();
                tPFrameInfo.errCode = 0;
                tPFrameInfo.bufferIndex = i16;
                tPFrameInfo.ptsUs = bufferInfo.presentationTimeUs;
                TPBaseMediaCodecDecoder.this.processOutputBuffer(tMediaCodec, i16, bufferInfo, tPFrameInfo);
                TPBaseMediaCodecDecoder.this.mOutputQueue.put(tPFrameInfo);
            } catch (Exception e16) {
                TPNativeLog.printLog(3, TPBaseMediaCodecDecoder.this.getLogTag(), TPBaseMediaCodecDecoder.this.getStackTrace(e16));
            }
        }

        @Override // com.tencent.thumbplayer.tmediacodec.TMediaCodec.Callback
        public void onOutputFormatChanged(TMediaCodec tMediaCodec, MediaFormat mediaFormat) {
            TPBaseMediaCodecDecoder.this.processOutputFormatChanged(mediaFormat);
        }

        public /* synthetic */ BufferCallback(TPBaseMediaCodecDecoder tPBaseMediaCodecDecoder, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public TPBaseMediaCodecDecoder(int i16) {
        this.mCodecId = i16;
        initTMediaCodec();
    }

    private void bufferSizeCheck(ByteBuffer byteBuffer, byte[] bArr) {
        if (byteBuffer.remaining() < bArr.length) {
            TPNativeLog.printLog(4, getLogTag(), "decodeAsync, not enough space, byteBuffer.remaining:" + byteBuffer.remaining() + ", buffer size:" + bArr.length);
            try {
                dumpByteArray(bArr, 0, 100, 20);
            } catch (Exception e16) {
                TPNativeLog.printLog(4, getLogTag(), e16.toString());
            }
        }
    }

    private int decodeAsync(byte[] bArr, boolean z16, long j16, boolean z17) {
        Integer numPoll = this.mInputQueue.poll();
        if (numPoll == null) {
            return 1;
        }
        try {
            ByteBuffer inputBuffer = this.mCodec.getInputBuffer(numPoll.intValue());
            if (inputBuffer != null) {
                bufferSizeCheck(inputBuffer, bArr);
                inputBuffer.put(bArr);
            }
            if (!z17 || this.mCryptoInfo == null) {
                this.mCodec.queueInputBuffer(numPoll.intValue(), 0, bArr.length, j16, z16 ? 1 : 0);
            } else {
                this.mCodec.queueSecureInputBuffer(numPoll.intValue(), 0, this.mCryptoInfo, j16, z16 ? 1 : 0);
            }
            return 0;
        } catch (Exception e16) {
            return onMediaCodecException(e16);
        }
    }

    private TPFrameInfo dequeueOutputBufferAsync() {
        this.mFrameInfo.errCode = 1;
        TPFrameInfo tPFrameInfoPoll = this.mOutputQueue.poll();
        return tPFrameInfoPoll == null ? this.mFrameInfo : tPFrameInfoPoll;
    }

    private void dumpByteArray(byte[] bArr, int i16, int i17, int i18) {
        if (bArr == null || i16 < 0 || i17 <= 0 || i16 >= bArr.length || i16 >= i17 || i18 <= 0) {
            throw new IllegalArgumentException();
        }
        if (bArr.length <= i17) {
            i17 = bArr.length;
        }
        int iMin = Math.min(i17 - i16, 100) + i16;
        StringBuilder sb6 = new StringBuilder();
        TPNativeLog.printLog(2, getLogTag(), "dumpByteArray begin:");
        int i19 = 0;
        while (i16 < iMin) {
            String hexString = Integer.toHexString(bArr[i16] & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb6.append(hexString.toUpperCase());
            i19++;
            if (i19 % i18 == 0) {
                TPNativeLog.printLog(2, getLogTag(), sb6.toString());
                sb6.setLength(0);
            } else {
                sb6.append(" ");
            }
            i16++;
        }
        TPNativeLog.printLog(2, getLogTag(), "dumpByteArray end.");
    }

    private void exitDecodeThread() throws InterruptedException {
        HandlerThread handlerThread = this.mDecodeThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.mDecodeThread.join();
            } catch (InterruptedException unused) {
            }
            this.mDecodeThread = null;
        }
    }

    private int flushAsync() {
        TPNativeLog.printLog(2, getLogTag(), "flushAsync: ");
        Message messageObtainMessage = this.mDecoderHandler.obtainMessage();
        messageObtainMessage.what = 1002;
        return waitingForHandleMessage(messageObtainMessage);
    }

    private int handleFlush() {
        TPNativeLog.printLog(2, getLogTag(), "handleFlush: ");
        TMediaCodec tMediaCodec = this.mCodec;
        if (tMediaCodec == null) {
            return 104;
        }
        try {
            tMediaCodec.flush();
            return 0;
        } catch (Exception e16) {
            return onMediaCodecException(e16);
        }
    }

    public void handleMessageComplete(int i16) {
        this.mHandlerResult = i16;
        this.mThreadLock.notify();
    }

    public int handleRelease() {
        TMediaCodec tMediaCodec = this.mCodec;
        if (tMediaCodec == null) {
            return 101;
        }
        this.mStarted = false;
        try {
            try {
                tMediaCodec.stop();
                return 0;
            } catch (Exception e16) {
                TPNativeLog.printLog(4, getLogTag(), "stop: failed!" + getStackTrace(e16));
                this.mCodec.release();
                this.mCodec = null;
                return 3;
            }
        } finally {
            this.mCodec.release();
            this.mCodec = null;
        }
    }

    private int handleReleaseOutputBuffer(int i16, boolean z16, long j16) {
        TMediaCodec tMediaCodec = this.mCodec;
        if (tMediaCodec == null || i16 < 0) {
            return 3;
        }
        try {
            if (this.mEnableReleaseOutputBufferWithTimestamp && z16) {
                tMediaCodec.releaseOutputBuffer(i16, j16);
                return 0;
            }
            tMediaCodec.releaseOutputBuffer(i16, z16);
            return 0;
        } catch (Exception e16) {
            return onMediaCodecException(e16);
        }
    }

    private int handleSetOutputSurface(Surface surface) {
        TPNativeLog.printLog(2, getLogTag(), "setOutputSurface: " + surface);
        Surface surface2 = this.mSurface;
        int i16 = 3;
        if (surface2 == surface) {
            TPNativeLog.printLog(3, getLogTag(), "setOutputSurface: set the same surface.");
            return 0;
        }
        this.mSurface = surface;
        if (this.mCodec == null) {
            return 0;
        }
        if (surface2 != null && surface != null) {
            try {
                if (surface.isValid() && this.mEnableSetOutputSurfaceApi) {
                    this.mCodec.setOutputSurface(surface);
                    i16 = 0;
                }
            } catch (Exception e16) {
                TPNativeLog.printLog(4, getLogTag(), "setOutputSurface onMediaCodecException:\n" + getStackTrace(e16));
                return 3;
            }
        }
        return i16;
    }

    private int handleSignalEndOfStream(int i16) {
        try {
            this.mCodec.queueInputBuffer(i16, 0, 0, 0L, 4);
            return 0;
        } catch (Exception e16) {
            TPNativeLog.printLog(4, getLogTag(), "handleSignalEndOfStream: failed!" + getStackTrace(e16));
            return 3;
        }
    }

    private boolean initMediaCodecInternal() {
        String str = "video/hevc";
        try {
            List<String> mimeCandidates = getMimeCandidates();
            boolean z16 = false;
            String decoderName = null;
            String str2 = null;
            for (int i16 = 0; i16 < mimeCandidates.size() && decoderName == null; i16++) {
                str2 = mimeCandidates.get(i16);
                TPNativeLog.printLog(2, getLogTag(), "initMediaCodec with mime:" + str2 + " mDrmType:" + this.mDrmType);
                MediaCrypto mediaCrypto = this.mMediaCrypto;
                boolean zRequiresSecureDecoderComponent = mediaCrypto != null ? mediaCrypto.requiresSecureDecoderComponent(str2) : false;
                if (zRequiresSecureDecoderComponent && TPCodecUtils.isInDRMLevel1Blacklist(this.mDrmType)) {
                    TPNativeLog.printLog(2, getLogTag(), "Device " + TPSystemInfo.getDeviceName() + " DrmType " + this.mDrmType + " fallback to L3.");
                    z16 = false;
                } else {
                    z16 = zRequiresSecureDecoderComponent;
                }
                decoderName = getCodecName(str2, z16);
                TPNativeLog.printLog(2, getLogTag(), "initMediaCodec got codecName:" + decoderName + " secureComponent " + z16);
            }
            if (decoderName == null) {
                TPNativeLog.printLog(4, getLogTag(), "initMediaCodec failed, codecName is null.");
                if (this.mEnableDefaultCodecForDolby && "video/dolby-vision".equalsIgnoreCase(str2)) {
                    TPNativeLog.printLog(4, getLogTag(), "initMediaCodec failed, try use mime type:video/hevc");
                    decoderName = TPCodecUtils.getDecoderName("video/hevc", z16);
                    TPNativeLog.printLog(2, getLogTag(), "retry initMediaCodec codecName:" + decoderName);
                    if (decoderName == null) {
                        TPNativeLog.printLog(2, getLogTag(), "retry initMediaCodec failed codecName is null");
                        return false;
                    }
                    this.mIsDolbyCodecFallback = true;
                }
                return false;
            }
            str = str2;
            if (MimeTypes.AUDIO_DTS.equals(str)) {
                TPNativeLog.printLog(2, getLogTag(), "initMediaCodec current mime type:" + str + " is audio dts, need set input timeout to 0!");
                MEDIA_CODEC_INPUT_TIMEOUT_US = 0L;
                MEDIA_CODEC_OUTPUT_TIMEOUT_US = 0L;
            }
            TMediaCodec tMediaCodecCreateByCodecName = TMediaCodec.createByCodecName(decoderName);
            this.mCodec = tMediaCodecCreateByCodecName;
            tMediaCodecCreateByCodecName.setReuseEnable(this.mEnableMediaCodecReuse && !this.mEnableAsyncMode);
            this.mCodec.setCodecCallback(new SimpleCodecCallback() { // from class: com.tencent.thumbplayer.core.decoder.TPBaseMediaCodecDecoder.2
                public AnonymousClass2() {
                }

                @Override // com.tencent.thumbplayer.tmediacodec.callback.SimpleCodecCallback, com.tencent.thumbplayer.tmediacodec.callback.CodecCallback
                public void onReuseCodecAPIException(String str3, Throwable th6) {
                    super.onReuseCodecAPIException(str3, th6);
                    TPMediaCodecManager.onMediaCodecException(TPBaseMediaCodecDecoder.this.mCodecId, str3);
                }

                @Override // com.tencent.thumbplayer.tmediacodec.callback.SimpleCodecCallback, com.tencent.thumbplayer.tmediacodec.callback.CodecCallback
                public void onStarted(Boolean bool, String str3) {
                    super.onStarted(bool, str3);
                    TPMediaCodecManager.onMediaCodecReady(TPBaseMediaCodecDecoder.this.mCodecId, str3);
                }
            });
            TPNativeLog.printLog(2, getLogTag(), "initMediaCodec codec name: " + decoderName);
            if (this.mEnableAsyncMode) {
                TPNativeLog.printLog(2, getLogTag(), "MediaCodec EnableAsyncMode\uff01");
                HandlerThread handlerThread = new HandlerThread("MediaCodecThread");
                this.mDecodeThread = handlerThread;
                handlerThread.start();
                this.mDecoderHandler = new AsyncDecodeHandler(this.mDecodeThread.getLooper());
                this.mCodec.setCallback(new BufferCallback(), this.mDecoderHandler);
            }
            TPMediaCodecManager.onMediaCodecReportEvent(this.mCodecId, 1);
            configCodec(this.mCodec, str);
            TPMediaCodecManager.onMediaCodecReportEvent(this.mCodecId, 2);
            TPMediaCodecManager.onMediaCodecReportEvent(this.mCodecId, 3);
            TPNativeLog.printLog(2, getLogTag(), "initMediaCodec, start codec start");
            this.mCodec.start();
            TPNativeLog.printLog(2, getLogTag(), "initMediaCodec, start codec finished");
            TPMediaCodecManager.onMediaCodecReportEvent(this.mCodecId, 4);
            this.mStarted = true;
            if (this.mDrmType != -1) {
                boolean z17 = TPCodecUtils.getDecoderName(str, true) != null;
                TPMediaDrmInfo tPMediaDrmInfo = new TPMediaDrmInfo();
                tPMediaDrmInfo.supportSecureDecoder = z17;
                tPMediaDrmInfo.supportSecureDecrypt = z16;
                tPMediaDrmInfo.componentName = decoderName;
                tPMediaDrmInfo.drmType = this.mDrmType;
                TPNativeLog.printLog(2, getLogTag(), "DRM Info: supportSecureDecoder: " + tPMediaDrmInfo.supportSecureDecoder + " supportSecureDecrypt:" + tPMediaDrmInfo.supportSecureDecrypt + " componentName: " + tPMediaDrmInfo.componentName + " drmType: " + tPMediaDrmInfo.drmType);
                TPMediaCodecManager.onMediaDrmInfo(this.mCodecId, tPMediaDrmInfo);
            }
            return true;
        } catch (Exception e16) {
            onInitMediaCodecError();
            TPMediaCodecManager.onMediaCodecReportEvent(this.mCodecId, 4);
            TPNativeLog.printLog(4, getLogTag(), getStackTrace(e16));
            return false;
        }
    }

    private static synchronized void initTMediaCodec() {
        if (sTMediaCodecInited) {
            return;
        }
        TCodecManager.init();
        TCodecManager.getInstance().setLogEnable(true);
        TCodecManager.getInstance().setLogProxy(new ILogProxy() { // from class: com.tencent.thumbplayer.core.decoder.TPBaseMediaCodecDecoder.1
            @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
            public void d(String str, String str2) {
                TPNativeLog.printLog(1, str, str2);
            }

            @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
            public void e(String str, String str2, Throwable th6) {
                TPNativeLog.printLog(4, str, str2);
            }

            @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
            public void i(String str, String str2) {
                TPNativeLog.printLog(2, str, str2);
            }

            @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
            public void v(String str, String str2) {
                TPNativeLog.printLog(0, str, str2);
            }

            @Override // com.tencent.thumbplayer.tmediacodec.util.ILogProxy
            public void w(String str, String str2, Throwable th6) {
                TPNativeLog.printLog(3, str, str2);
            }
        });
        sTMediaCodecInited = true;
    }

    public int onFlush() {
        this.mInputQueue.clear();
        this.mOutputQueue.clear();
        int iHandleFlush = handleFlush();
        this.mCodec.start();
        return iHandleFlush;
    }

    private int onMediaCodecException(Exception exc) {
        TPNativeLog.printLog(4, getLogTag(), "onMediaCodecException!\n" + getStackTrace(exc));
        resetFrameInfo();
        processMediaCodecException(exc);
        if (this.mRestartCodecOnException) {
            initMediaCodecInternal();
            return 4;
        }
        handleRelease();
        return 103;
    }

    public int onRelease() {
        this.mInputQueue.clear();
        this.mOutputQueue.clear();
        return handleRelease();
    }

    public int onReleaseOutputBuffer(Bundle bundle) {
        if (bundle == null) {
            return 3;
        }
        return handleReleaseOutputBuffer(bundle.getInt("index"), bundle.getBoolean(MSG_RELEASE_OUTPUT_BUFFER_RENDER_KEY), bundle.getLong(MSG_RELEASE_OUTPUT_BUFFER_RENDER_TIME_NS_KEY));
    }

    public int onSetOutputSurface(Surface surface) {
        return handleSetOutputSurface(surface);
    }

    private int queueInputBuffer(byte[] bArr, long j16, boolean z16) {
        MediaCodec.CryptoInfo cryptoInfo;
        try {
            ByteBuffer[] inputBuffers = this.mCodec.getInputBuffers();
            int iDequeueInputBuffer = this.mCodec.dequeueInputBuffer(MEDIA_CODEC_INPUT_TIMEOUT_US);
            if (iDequeueInputBuffer < 0) {
                return iDequeueInputBuffer == -1 ? 1 : 103;
            }
            ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
            bufferSizeCheck(byteBuffer, bArr);
            byteBuffer.put(bArr);
            if (!z16 || (cryptoInfo = this.mCryptoInfo) == null) {
                this.mCodec.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j16, 0);
            } else {
                this.mCodec.queueSecureInputBuffer(iDequeueInputBuffer, 0, cryptoInfo, j16, 0);
            }
            return 0;
        } catch (Exception e16) {
            return onMediaCodecException(e16);
        }
    }

    private int releaseAsync() throws InterruptedException {
        TPNativeLog.printLog(2, getLogTag(), "releaseAsync: ");
        Message messageObtainMessage = this.mDecoderHandler.obtainMessage();
        messageObtainMessage.what = 1003;
        int iWaitingForHandleMessage = waitingForHandleMessage(messageObtainMessage);
        exitDecodeThread();
        return iWaitingForHandleMessage;
    }

    private int releaseOutputBufferAsync(int i16, boolean z16, long j16) {
        Message messageObtainMessage = this.mDecoderHandler.obtainMessage();
        messageObtainMessage.what = 1000;
        Bundle bundle = new Bundle();
        bundle.putInt("index", i16);
        bundle.putBoolean(MSG_RELEASE_OUTPUT_BUFFER_RENDER_KEY, z16);
        bundle.putLong(MSG_RELEASE_OUTPUT_BUFFER_RENDER_TIME_NS_KEY, j16);
        messageObtainMessage.setData(bundle);
        return waitingForHandleMessage(messageObtainMessage);
    }

    private void resetFrameInfo() {
        TPFrameInfo tPFrameInfo = this.mFrameInfo;
        tPFrameInfo.bufferIndex = -1000;
        tPFrameInfo.ptsUs = -1L;
        tPFrameInfo.renderTimestampNs = -1L;
        tPFrameInfo.data = null;
        tPFrameInfo.errCode = 103;
    }

    private MediaCodecInfo selectCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    private int setOutputSurfaceAsync(Surface surface) {
        TPNativeLog.printLog(2, getLogTag(), "setOutputSurfaceAsync: " + surface);
        Message messageObtainMessage = this.mDecoderHandler.obtainMessage();
        messageObtainMessage.what = 1001;
        messageObtainMessage.obj = surface;
        return waitingForHandleMessage(messageObtainMessage);
    }

    private int signalEndOfStreamAsync() {
        Integer numPoll = this.mInputQueue.poll();
        if (numPoll == null) {
            return 1;
        }
        return handleSignalEndOfStream(numPoll.intValue());
    }

    private int waitingForHandleMessage(Message message) {
        synchronized (this.mThreadLock) {
            message.sendToTarget();
            try {
                this.mThreadLock.wait();
            } catch (InterruptedException unused) {
            }
        }
        return this.mHandlerResult;
    }

    public abstract void configCodec(TMediaCodec tMediaCodec, String str);

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int decode(byte[] bArr, boolean z16, long j16, boolean z17) {
        if (!this.mStarted || this.mCodec == null) {
            return 101;
        }
        return this.mEnableAsyncMode ? decodeAsync(bArr, z16, j16, z17) : queueInputBuffer(bArr, j16, z17);
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public TPFrameInfo dequeueOutputBuffer() {
        if (this.mCodec == null) {
            return this.mFrameInfo;
        }
        resetFrameInfo();
        if (this.mEnableAsyncMode) {
            return dequeueOutputBufferAsync();
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        try {
            int iDequeueOutputBuffer = this.mCodec.dequeueOutputBuffer(bufferInfo, MEDIA_CODEC_OUTPUT_TIMEOUT_US);
            if (iDequeueOutputBuffer >= 0) {
                int i16 = bufferInfo.flags;
                if (i16 == 4) {
                    TPNativeLog.printLog(2, getLogTag(), "dequeueOutputBuffer: BUFFER_FLAG_END_OF_STREAM");
                    this.mFrameInfo.errCode = 2;
                } else if (i16 == 2 && this.mEnableAudioPassThrough) {
                    TPNativeLog.printLog(2, getLogTag(), "dequeueOutputBuffer: BUFFER_FLAG_CODEC_CONFIG, AudioPassThrough");
                    TPFrameInfo tPFrameInfo = this.mFrameInfo;
                    tPFrameInfo.bufferIndex = iDequeueOutputBuffer;
                    tPFrameInfo.ptsUs = bufferInfo.presentationTimeUs;
                    processOutputConfigData(this.mCodec, iDequeueOutputBuffer, bufferInfo, tPFrameInfo);
                } else {
                    TPFrameInfo tPFrameInfo2 = this.mFrameInfo;
                    tPFrameInfo2.bufferIndex = iDequeueOutputBuffer;
                    tPFrameInfo2.ptsUs = bufferInfo.presentationTimeUs;
                    tPFrameInfo2.renderTimestampNs = System.nanoTime();
                    TPFrameInfo tPFrameInfo3 = this.mFrameInfo;
                    tPFrameInfo3.errCode = 0;
                    processOutputBuffer(this.mCodec, iDequeueOutputBuffer, bufferInfo, tPFrameInfo3);
                }
            } else if (iDequeueOutputBuffer == -2) {
                processOutputFormatChanged(this.mCodec.getOutputFormat());
                this.mFrameInfo.errCode = 1;
            } else if (iDequeueOutputBuffer == -1) {
                this.mFrameInfo.errCode = 1;
            } else if (iDequeueOutputBuffer == -3) {
                TPNativeLog.printLog(2, getLogTag(), "dequeueOutputBuffer: INFO_OUTPUT_BUFFERS_CHANGED!");
                this.mFrameInfo.errCode = 1;
            } else if (bufferInfo.flags == 4) {
                TPNativeLog.printLog(2, getLogTag(), "dequeueOutputBuffer: BUFFER_FLAG_END_OF_STREAM!");
                this.mFrameInfo.errCode = 2;
            } else {
                TPNativeLog.printLog(4, getLogTag(), "dequeueOutputBuffer: TP_ERROR_DECODE_FAILED! index = " + iDequeueOutputBuffer);
                this.mFrameInfo.errCode = 103;
            }
            return this.mFrameInfo;
        } catch (Exception e16) {
            this.mFrameInfo.errCode = onMediaCodecException(e16);
            return this.mFrameInfo;
        }
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int flush() {
        TPNativeLog.printLog(2, getLogTag(), "flush: ");
        if (this.mCodec == null) {
            return 104;
        }
        return this.mEnableAsyncMode ? flushAsync() : handleFlush();
    }

    public abstract String getCodecName(String str, boolean z16);

    public abstract String getLogTag();

    public abstract List<String> getMimeCandidates();

    public String getStackTrace(Throwable th6) {
        StringWriter stringWriter = new StringWriter();
        th6.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public void onInitMediaCodecError() {
        release();
    }

    public abstract void processMediaCodecException(Exception exc);

    public abstract void processOutputBuffer(TMediaCodec tMediaCodec, int i16, MediaCodec.BufferInfo bufferInfo, TPFrameInfo tPFrameInfo);

    public abstract void processOutputConfigData(TMediaCodec tMediaCodec, int i16, MediaCodec.BufferInfo bufferInfo, TPFrameInfo tPFrameInfo);

    public abstract void processOutputFormatChanged(MediaFormat mediaFormat);

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int release() {
        return this.mEnableAsyncMode ? releaseAsync() : handleRelease();
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int releaseOutputBuffer(int i16, boolean z16, long j16) {
        if (this.mCodec == null || i16 < 0) {
            return 3;
        }
        return this.mEnableAsyncMode ? releaseOutputBufferAsync(i16, z16, j16) : handleReleaseOutputBuffer(i16, z16, j16);
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public void setCryptoInfo(int i16, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i17, int i18, int i19) {
        if (this.mCryptoInfo == null) {
            this.mCryptoInfo = new MediaCodec.CryptoInfo();
        }
        this.mCryptoInfo.set(i16, iArr, iArr2, bArr, bArr2, i17);
        this.mCryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(i18, i19));
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int setOperateRate(float f16) {
        if (this.mCodec != null) {
            try {
                TPNativeLog.printLog(2, getLogTag(), "setOperateRate: " + f16);
                Bundle bundle = new Bundle();
                bundle.putShort(DownloadInfo.PRIORITY, (short) 0);
                bundle.putFloat("operating-rate", f16);
                this.mCodec.setParameters(bundle);
            } catch (Exception unused) {
                TPNativeLog.printLog(3, getLogTag(), "setOperateRate: " + f16 + " failed.");
            }
        }
        return 0;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int setOutputSurface(Surface surface) {
        return this.mEnableAsyncMode ? setOutputSurfaceAsync(surface) : handleSetOutputSurface(surface);
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamBool(int i16, boolean z16) {
        if (i16 == 0) {
            this.mEnableSetOutputSurfaceApi = z16;
        } else if (i16 != 1) {
            if (i16 == 3) {
                this.mEnableAudioPassThrough = z16;
                TPNativeLog.printLog(2, getLogTag(), "BOOL_SET_IS_AUDIO_PASSTHROUGH mEnableAudioPassThrough:" + this.mEnableAudioPassThrough);
            } else if (i16 == 4) {
                this.mEnableMediaCodecReuse = z16;
            } else if (i16 == 7) {
                this.mEnableReleaseOutputBufferWithTimestamp = z16;
            } else if (i16 == 99) {
                this.mEnableHdrCustomRender = z16;
            } else {
                if (i16 != 299) {
                    TPNativeLog.printLog(3, getLogTag(), "Unknown paramKey: " + i16);
                    return false;
                }
                this.mEnableDefaultCodecForDolby = z16;
                TPNativeLog.printLog(2, getLogTag(), "BOOL_SET mEnableDefaultCodecForDolby:" + this.mEnableDefaultCodecForDolby);
            }
        } else if (this.mStarted) {
            TPNativeLog.printLog(3, getLogTag(), "BOOL_ENABLE_ASYNC_MODE must setup before started!");
        } else {
            this.mEnableAsyncMode = z16;
        }
        return true;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamBytes(int i16, byte[] bArr) {
        return false;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamInt(int i16, int i17) {
        if (i16 == 100) {
            this.mEnableRendererSharpen = i17;
            return true;
        }
        TPNativeLog.printLog(3, getLogTag(), "Unknown paramKey: " + i16);
        return false;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamLong(int i16, long j16) {
        return false;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamObject(int i16, Object obj) {
        if (i16 != 300) {
            return false;
        }
        this.mMediaCrypto = (MediaCrypto) obj;
        return true;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean setParamString(int i16, String str) {
        if (i16 == 101) {
            this.mSharpenShaderPath = str;
            return true;
        }
        TPNativeLog.printLog(3, getLogTag(), "Unknown paramKey: " + i16);
        return false;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int setSharpenSwitch() {
        this.mSwitchEnableRendererSharpen = !this.mSwitchEnableRendererSharpen;
        return 0;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int signalEndOfStream() {
        TPNativeLog.printLog(2, getLogTag(), "signalEndOfStream: ");
        TMediaCodec tMediaCodec = this.mCodec;
        if (tMediaCodec == null) {
            return 3;
        }
        if (this.mEnableAsyncMode) {
            return signalEndOfStreamAsync();
        }
        int iDequeueInputBuffer = tMediaCodec.dequeueInputBuffer(MEDIA_CODEC_INPUT_TIMEOUT_US);
        return iDequeueInputBuffer >= 0 ? handleSignalEndOfStream(iDequeueInputBuffer) : iDequeueInputBuffer == -1 ? 1 : 3;
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public boolean startDecoder() {
        return initMediaCodecInternal();
    }

    @Override // com.tencent.thumbplayer.core.decoder.ITPMediaCodecDecoder
    public int switchHdrModeWithSurface(Surface surface, int i16) {
        return 0;
    }
}
