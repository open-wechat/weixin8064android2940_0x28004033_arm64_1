package cb4;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.mediaplus.AudioSoftDecoderJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.codec.IMediaCodec;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.core.ExportRuntimeException;
import eo.d0;
import fj1.w0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements IMediaCodec {

    /* renamed from: a, reason: collision with root package name */
    public final String f21794a;

    /* renamed from: b, reason: collision with root package name */
    public long f21795b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f21796c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f21797d;

    /* renamed from: e, reason: collision with root package name */
    public long f21798e;

    public a() {
        w0.aa();
        d0.n("mediaplus");
        this.f21794a = "AudioSoftDecoder";
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void bindSurfaceTexture(SurfaceTexture p06) {
        o.g(p06, "p0");
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public Surface createInputSurface() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public int dequeueInputBuffer(long j16) {
        return 0;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public int dequeueOutputBuffer(MediaCodec.BufferInfo info, long j16) {
        o.g(info, "info");
        byte[] bArrNGetOutputBuffer = AudioSoftDecoderJni.nGetOutputBuffer(this.f21795b);
        if (bArrNGetOutputBuffer == null) {
            return -1;
        }
        if (bArrNGetOutputBuffer.length == 0) {
            return -1;
        }
        int length = bArrNGetOutputBuffer.length;
        ByteBuffer byteBuffer = this.f21797d;
        int iMin = Math.min(length, byteBuffer != null ? byteBuffer.capacity() : 0);
        int length2 = bArrNGetOutputBuffer.length;
        String str = this.f21794a;
        if (iMin < length2) {
            m2.s(str, "output size not enough " + iMin + ", " + bArrNGetOutputBuffer.length, null);
        }
        info.presentationTimeUs = this.f21798e;
        info.size = iMin;
        ByteBuffer byteBuffer2 = this.f21797d;
        if (byteBuffer2 != null) {
            byteBuffer2.position(0);
            if (byteBuffer2.limit() != iMin) {
                m2.j(str, "output buffer size changed " + byteBuffer2.limit() + " -> " + iMin, null);
            }
            byteBuffer2.limit(iMin);
            byteBuffer2.put(bArrNGetOutputBuffer, 0, iMin);
        }
        return 0;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void flush() {
        AudioSoftDecoderJni.nFlush(this.f21795b);
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public ByteBuffer getInputBuffer(int i16) {
        ByteBuffer byteBuffer = this.f21796c;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        return this.f21796c;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public MediaFormat getInputFormat() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public ByteBuffer getOutputBuffer(int i16) {
        return this.f21797d;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public MediaFormat getOutputFormat() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public boolean isSoft() {
        return false;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) {
        this.f21798e = j16;
        ByteBuffer byteBuffer = this.f21796c;
        if (byteBuffer != null) {
            AudioSoftDecoderJni.nDecodeSample(this.f21795b, byteBuffer, i18);
        }
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void release() {
        AudioSoftDecoderJni.nDestroy(this.f21795b);
        this.f21795b = 0L;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void releaseOutputBuffer(int i16, boolean z16) {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void reset() {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void setDataSource(String path) {
        o.g(path, "path");
        long jNInit = AudioSoftDecoderJni.nInit(path);
        this.f21795b = jNInit;
        int iNGetOutputBufferSize = AudioSoftDecoderJni.nGetOutputBufferSize(jNInit);
        int iNGetErrCode = AudioSoftDecoderJni.nGetErrCode(this.f21795b);
        m2.j(this.f21794a, "configure " + this.f21795b + ' ' + iNGetOutputBufferSize + ' ' + iNGetErrCode, null);
        if (iNGetErrCode != 0) {
            throw new ExportRuntimeException(new ExportErrorStatus(-202, null, ""));
        }
        this.f21796c = ByteBuffer.allocateDirect(8192).order(ByteOrder.nativeOrder());
        this.f21797d = ByteBuffer.allocateDirect(iNGetOutputBufferSize).order(ByteOrder.nativeOrder());
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void signalEndOfInputStream() {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void start() {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void stop() {
    }
}
