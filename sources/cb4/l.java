package cb4;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.mediaplus.VideoSoftDecoderJni;
import com.tencent.tav.codec.IMediaCodec;
import com.tencent.tav.core.ExportErrorStatus;
import com.tencent.tav.core.ExportRuntimeException;
import com.tencent.tav.decoder.RenderContext;
import eo.d0;
import fj1.w0;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class l implements IMediaCodec {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f21842a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f21843b;

    /* renamed from: c, reason: collision with root package name */
    public RenderContext f21844c;

    /* renamed from: d, reason: collision with root package name */
    public int f21845d;

    /* renamed from: e, reason: collision with root package name */
    public int f21846e;

    /* renamed from: f, reason: collision with root package name */
    public int f21847f;

    /* renamed from: g, reason: collision with root package name */
    public int f21848g;

    /* renamed from: h, reason: collision with root package name */
    public int f21849h;

    /* renamed from: i, reason: collision with root package name */
    public c f21850i;

    /* renamed from: j, reason: collision with root package name */
    public c f21851j;

    /* renamed from: k, reason: collision with root package name */
    public d f21852k;

    /* renamed from: l, reason: collision with root package name */
    public long f21853l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f21854m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f21855n;

    static {
        w0.aa();
        d0.n("mediaplus");
    }

    public l() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("video_soft_gl", -4);
        this.f21842a = handlerThreadA;
        this.f21850i = new c(3, 0, "in");
        this.f21851j = new c(3, 0, "out");
        this.f21854m = new Object();
        handlerThreadA.start();
        this.f21843b = new Handler(handlerThreadA.getLooper());
    }

    public final void a(final di5.a r16) {
        o.g(r16, "r");
        this.f21843b.post(new Runnable(r16) { // from class: cb4.k

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f21841d;

            {
                o.g(r16, "function");
                this.f21841d = r16;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f21841d.invoke();
            }
        });
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void bindSurfaceTexture(SurfaceTexture surfaceTexture) {
        o.g(surfaceTexture, "surfaceTexture");
        surfaceTexture.setDefaultBufferSize(this.f21845d, this.f21846e);
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i16) {
        if (mediaFormat == null || surface == null) {
            r65.b.b("VideoSoftDecoder", "format:" + mediaFormat + ", surface:" + surface, new Object[0]);
            return;
        }
        this.f21845d = mediaFormat.getInteger("width");
        this.f21846e = mediaFormat.getInteger("height");
        this.f21847f = um0.o.a(mediaFormat, "rotation-degrees", 0);
        this.f21848g = um0.o.a(mediaFormat, "max-input-size", 0);
        r65.b.c("VideoSoftDecoder", "configure [" + this.f21845d + ", " + this.f21846e + "], " + this.f21847f + ", " + this.f21848g + ", " + this.f21849h, new Object[0]);
        if (this.f21848g <= 0) {
            this.f21848g = this.f21845d * this.f21846e;
        }
        this.f21850i = new c(3, this.f21848g, "in");
        this.f21851j = new c(5, this.f21849h, "out");
        a(new f(this, surface));
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public Surface createInputSurface() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public int dequeueInputBuffer(long j16) {
        int iB = this.f21850i.b(j16);
        if (iB >= 0) {
            return iB;
        }
        return -1;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public int dequeueOutputBuffer(MediaCodec.BufferInfo info, long j16) {
        o.g(info, "info");
        int iA = this.f21851j.a(j16);
        if (iA < 0) {
            return -1;
        }
        MediaCodec.BufferInfo bufferInfo = this.f21851j.c(iA).f21799a;
        info.presentationTimeUs = bufferInfo.presentationTimeUs;
        info.size = bufferInfo.size;
        return iA;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void flush() {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public ByteBuffer getInputBuffer(int i16) {
        return this.f21850i.c(i16).f21800b;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public MediaFormat getInputFormat() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public ByteBuffer getOutputBuffer(int i16) {
        return this.f21851j.c(i16).f21800b;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public MediaFormat getOutputFormat() {
        return null;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public boolean isSoft() {
        return true;
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void queueInputBuffer(int i16, int i17, int i18, long j16, int i19) {
        MediaCodec.BufferInfo bufferInfo = this.f21850i.c(i16).f21799a;
        bufferInfo.presentationTimeUs = j16;
        bufferInfo.size = i18;
        c cVar = this.f21850i;
        ReentrantLock reentrantLock = cVar.f21804d;
        reentrantLock.lock();
        try {
            cVar.f21808h++;
            cVar.f21805e.signalAll();
            reentrantLock.unlock();
            a(new g(this, i18));
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void release() {
        this.f21843b.post(new h(this));
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void releaseOutputBuffer(int i16, boolean z16) {
        if (!z16) {
            a(new j(this));
            return;
        }
        a(new i(this, i16));
        synchronized (this.f21854m) {
            this.f21854m.wait(5000L);
        }
        if (this.f21855n) {
            this.f21855n = false;
            throw new RuntimeException("render error");
        }
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void reset() {
    }

    @Override // com.tencent.tav.codec.IMediaCodec
    public void setDataSource(String path) {
        o.g(path, "path");
        long jNInit = VideoSoftDecoderJni.nInit(path);
        this.f21853l = jNInit;
        int iNGetErrCode = VideoSoftDecoderJni.nGetErrCode(jNInit);
        this.f21849h = VideoSoftDecoderJni.nGetOutputBufferSize(this.f21853l);
        r65.b.c("VideoSoftDecoder", "init " + this.f21853l + ' ' + this.f21849h + ' ' + iNGetErrCode, new Object[0]);
        if (iNGetErrCode != 0) {
            throw new ExportRuntimeException(new ExportErrorStatus(-201, null, ""));
        }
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
