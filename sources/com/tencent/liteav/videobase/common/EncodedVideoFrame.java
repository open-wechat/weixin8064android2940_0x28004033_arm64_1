package com.tencent.liteav.videobase.common;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.ConsumerChainTimestamp;
import com.tencent.liteav.videobase.utils.ProducerChainTimestamp;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class EncodedVideoFrame {
    private static final String TAG = "EncodedVideoFrame";
    public ByteBuffer data;
    public long dts;
    public int height;
    public long pts;
    public int rotation;
    public MediaFormat videoFormat;
    public int width;
    public final ProducerChainTimestamp producerChainTimestamp = new ProducerChainTimestamp();
    public final ConsumerChainTimestamp consumerChainTimestamp = new ConsumerChainTimestamp();
    public long nativePtr = 0;
    public c nalType = c.UNKNOWN;
    public d profileType = d.UNKNOWN;
    public CodecType codecType = CodecType.H264;
    public long gopIndex = 0;
    public long gopFrameIndex = 0;
    public long frameIndex = 0;
    public long refFrameIndex = 0;
    public Integer svcInfo = null;
    public boolean isEosFrame = false;
    public b hdrType = b.UNKNOWN;
    public MediaCodec.BufferInfo info = null;

    public static EncodedVideoFrame createEncodedVideoFrame(ByteBuffer byteBuffer, int i16, int i17, int i18, long j16, long j17, long j18, long j19, long j26, long j27, int i19, long j28, int i26, int i27, boolean z16, int i28, int i29) {
        EncodedVideoFrame encodedVideoFrame = new EncodedVideoFrame();
        encodedVideoFrame.data = byteBuffer;
        encodedVideoFrame.nativePtr = j28;
        encodedVideoFrame.nalType = c.a(i16);
        encodedVideoFrame.profileType = d.a(i17);
        encodedVideoFrame.codecType = CodecType.a(i19);
        encodedVideoFrame.rotation = i18;
        encodedVideoFrame.dts = j16;
        encodedVideoFrame.pts = j17;
        encodedVideoFrame.gopIndex = j18;
        encodedVideoFrame.gopFrameIndex = j19;
        encodedVideoFrame.frameIndex = j26;
        encodedVideoFrame.refFrameIndex = j27;
        encodedVideoFrame.info = null;
        encodedVideoFrame.width = i26;
        encodedVideoFrame.height = i27;
        if (z16) {
            encodedVideoFrame.svcInfo = Integer.valueOf(i28);
        } else {
            encodedVideoFrame.svcInfo = null;
        }
        encodedVideoFrame.hdrType = b.a(i29);
        return encodedVideoFrame;
    }

    private c getNalTypeFromH264NALHeader(ByteBuffer byteBuffer, int i16) {
        int i17 = byteBuffer.get(i16) & 31;
        return i17 != 5 ? i17 != 6 ? i17 != 7 ? i17 != 8 ? c.UNKNOWN : c.PPS : c.SPS : c.SEI : c.IDR;
    }

    private c getNalTypeFromH265NALHeader(ByteBuffer byteBuffer, int i16) {
        int i17 = (byteBuffer.get(i16) & 126) >> 1;
        if (i17 == 39) {
            return c.SEI;
        }
        switch (i17) {
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return c.IDR;
            default:
                switch (i17) {
                    case 32:
                        return c.VPS;
                    case 33:
                        return c.SPS;
                    case 34:
                        return c.PPS;
                    default:
                        return c.UNKNOWN;
                }
        }
    }

    public static int getNextNALHeaderPos(int i16, ByteBuffer byteBuffer) {
        while (true) {
            int i17 = i16 + 3;
            if (i17 >= byteBuffer.remaining()) {
                return -1;
            }
            if (byteBuffer.get(i16) == 0 && byteBuffer.get(i16 + 1) == 0 && byteBuffer.get(i16 + 2) == 0 && byteBuffer.get(i17) == 1) {
                return i16 + 4;
            }
            if (byteBuffer.get(i16) == 0 && byteBuffer.get(i16 + 1) == 0 && byteBuffer.get(i16 + 2) == 1) {
                return i17;
            }
            i16++;
        }
    }

    private native void nativeRelease(long j16);

    public static long resetEncodedVideoFrame(EncodedVideoFrame encodedVideoFrame) {
        long j16 = encodedVideoFrame.nativePtr;
        if (j16 == 0 || encodedVideoFrame.data == null) {
            return 0L;
        }
        encodedVideoFrame.data = null;
        encodedVideoFrame.nativePtr = 0L;
        return j16;
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.nativePtr != 0) {
            LiteavLog.w(TAG, "nativePtr != 0, must call release before finalize ");
            release();
        }
    }

    public boolean isH265() {
        return this.codecType == CodecType.H265;
    }

    public boolean isHDRFrame() {
        b bVar = this.hdrType;
        return (bVar == null || bVar == b.UNKNOWN) ? false : true;
    }

    public boolean isIDRFrame() {
        c cVar = this.nalType;
        if (cVar != null) {
            if (cVar == c.IDR) {
                return true;
            }
        }
        return false;
    }

    public boolean isRPSEnable() {
        d dVar = this.profileType;
        return dVar == d.BASELINE_RPS || dVar == d.MAIN_RPS || dVar == d.HIGH_RPS;
    }

    public boolean isSVCEnable() {
        return this.svcInfo != null;
    }

    public boolean isValidFrame() {
        ByteBuffer byteBuffer = this.data;
        return byteBuffer != null && byteBuffer.remaining() > 0 && this.nalType != null && this.codecType != null && this.width > 0 && this.height > 0;
    }

    public void release() {
        long j16 = this.nativePtr;
        if (j16 != 0) {
            nativeRelease(j16);
            this.nativePtr = 0L;
        }
    }

    public String toString() {
        return "nalType = " + this.nalType + ", profiletype=" + this.profileType + ", rotation=" + this.rotation + ", codecType=" + this.codecType + ", dts=" + this.dts + ", pts=" + this.pts + ", gopIndex=" + this.gopIndex + ", gopFrameIndex=" + this.gopFrameIndex + ", frameIndex=" + this.frameIndex;
    }

    public void updateNALTypeAccordingNALHeader() {
        if (this.data == null) {
            return;
        }
        c cVar = this.nalType;
        if (cVar != null && cVar != c.UNKNOWN) {
            return;
        }
        int nextNALHeaderPos = 0;
        while (true) {
            nextNALHeaderPos = getNextNALHeaderPos(nextNALHeaderPos, this.data);
            if (nextNALHeaderPos == -1 || nextNALHeaderPos >= this.data.remaining()) {
                return;
            }
            c cVar2 = c.UNKNOWN;
            c nalTypeFromH265NALHeader = isH265() ? getNalTypeFromH265NALHeader(this.data, nextNALHeaderPos) : getNalTypeFromH264NALHeader(this.data, nextNALHeaderPos);
            c cVar3 = this.nalType;
            if (cVar3 == null || cVar3 == c.UNKNOWN || nalTypeFromH265NALHeader == c.IDR) {
                this.nalType = nalTypeFromH265NALHeader;
            }
            c cVar4 = this.nalType;
            if (cVar4 != c.SPS && cVar4 != c.PPS && cVar4 != c.VPS && cVar4 != c.SEI) {
                return;
            }
        }
    }
}
