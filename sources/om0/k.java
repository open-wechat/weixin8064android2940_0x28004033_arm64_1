package om0;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.opengl.EGLExt;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k {

    /* renamed from: a */
    public final pm0.c f320726a;

    /* renamed from: b */
    public final String f320727b;

    /* renamed from: c */
    public final HandlerThread f320728c;

    /* renamed from: d */
    public final q3 f320729d;

    /* renamed from: e */
    public um0.h f320730e;

    /* renamed from: f */
    public di5.l f320731f;

    /* renamed from: g */
    public Surface f320732g;

    /* renamed from: h */
    public SurfaceTexture f320733h;

    /* renamed from: i */
    public volatile boolean f320734i;

    /* renamed from: j */
    public volatile boolean f320735j;

    /* renamed from: k */
    public final Object f320736k;

    /* renamed from: l */
    public di5.l f320737l;

    /* renamed from: m */
    public Bitmap f320738m;

    /* renamed from: n */
    public di5.l f320739n;

    /* renamed from: o */
    public volatile boolean f320740o;

    /* renamed from: p */
    public final Object f320741p;

    /* renamed from: q */
    public di5.a f320742q;

    /* renamed from: r */
    public int f320743r;

    /* renamed from: s */
    public int f320744s;

    /* renamed from: t */
    public long f320745t;

    /* renamed from: u */
    public volatile long f320746u;

    /* renamed from: v */
    public volatile boolean f320747v;

    /* renamed from: w */
    public long f320748w;

    /* renamed from: x */
    public long f320749x;

    public k(pm0.c renderer) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        this.f320726a = renderer;
        this.f320727b = "MicroMsg.CodecInputSurface";
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("CodecInputSurface_renderThread", 5);
        this.f320728c = handlerThreadA;
        this.f320736k = new Object();
        this.f320741p = new Object();
        this.f320743r = 33000000;
        handlerThreadA.start();
        this.f320729d = new q3(handlerThreadA.getLooper());
    }

    public static final void a(k kVar, long j16, Bitmap bitmap, Bitmap bitmap2) {
        um0.h hVar;
        long j17 = j16;
        kVar.getClass();
        try {
            if (!kVar.f320747v) {
                m2.e(kVar.f320727b, "requestDraw not init now", null);
                return;
            }
            m2.j(kVar.f320727b, "render pts:" + j17, null);
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            pm0.c cVar = kVar.f320726a;
            if (cVar instanceof pm0.d) {
                kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.media.render.MixRenderer");
                ((pm0.d) cVar).v(bitmap, bitmap2);
            }
            SystemClock.elapsedRealtime();
            SurfaceTexture surfaceTexture = kVar.f320733h;
            if (surfaceTexture != null) {
                surfaceTexture.getTimestamp();
            }
            if (kVar.f320733h != null && kVar.f320734i) {
                long j18 = kVar.f320748w;
                SurfaceTexture surfaceTexture2 = kVar.f320733h;
                Long lValueOf = surfaceTexture2 != null ? Long.valueOf(surfaceTexture2.getTimestamp()) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                if (j18 > lValueOf.longValue()) {
                    m2.e(kVar.f320727b, "not stickily monotonic increase timestamp", null);
                    kVar.f320740o = false;
                    di5.a aVar = kVar.f320742q;
                    if (aVar != null) {
                        aVar.invoke();
                        return;
                    }
                    return;
                }
            }
            SurfaceTexture surfaceTexture3 = kVar.f320733h;
            kVar.f320746u = surfaceTexture3 != null ? surfaceTexture3.getTimestamp() : 0L;
            SystemClock.elapsedRealtime();
            SurfaceTexture surfaceTexture4 = kVar.f320733h;
            if (surfaceTexture4 != null) {
                Long lValueOf2 = Long.valueOf(surfaceTexture4.getTimestamp());
                kotlin.jvm.internal.o.d(lValueOf2);
                long jLongValue = lValueOf2.longValue();
                SurfaceTexture surfaceTexture5 = kVar.f320733h;
                if (surfaceTexture5 != null && kVar.f320748w == surfaceTexture5.getTimestamp()) {
                    m2.j(kVar.f320727b, "same frame timestamp!!", null);
                } else {
                    j17 = jLongValue;
                }
                kVar.f320748w = j17;
                if (kVar.f320732g != null) {
                    long j19 = kVar.f320745t;
                    if (j19 > 0) {
                        j17 -= j19 * 1000000;
                    }
                    kVar.i(j17);
                }
            } else if (kVar.f320732g != null) {
                long j26 = kVar.f320745t;
                if (j26 > 0) {
                    j17 -= j26 * 1000000;
                }
                kVar.i(j17);
            }
            if (kVar.f320732g != null && (hVar = kVar.f320730e) != null) {
                um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
            }
            SystemClock.elapsedRealtime();
            di5.l lVar = kVar.f320731f;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } catch (Exception e16) {
            m2.n(kVar.f320727b, e16, "", new Object[0]);
            di5.l lVar2 = kVar.f320731f;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
    }

    public final void b(Surface surface, boolean z16, int i16, int i17, long j16, di5.l lVar) {
        this.f320732g = surface;
        String str = this.f320727b;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" initForRemuxer, surface:");
        sb6.append(surface);
        sb6.append(", callback:");
        sb6.append(lVar == null);
        sb6.append(", drawInOnFrameAvailable:");
        sb6.append(this.f320740o);
        m2.j(str, sb6.toString(), null);
        if (z16) {
            m2.j(this.f320727b, "default use drawInFrameAvailable", null);
            h(true);
        } else {
            m2.j(this.f320727b, "cannot use drawInFrameAvailable!", null);
            h(false);
        }
        this.f320744s = 0;
        this.f320745t = j16;
        d(new a(this, surface, i16, i17, lVar));
    }

    public final void c(Surface surface, EGLContext eGLContext, boolean z16, di5.l lVar) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f320732g = surface;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" initWithSurface, eglContext:");
        sb6.append(eGLContext);
        sb6.append(", surface:");
        sb6.append(surface);
        sb6.append(", waitNewFrame:");
        sb6.append(z16);
        sb6.append(", callback:");
        sb6.append(lVar == null);
        m2.j(this.f320727b, sb6.toString(), null);
        d(new c(eGLContext, this, surface, lVar));
    }

    public final void d(di5.a aVar) {
        synchronized (this.f320736k) {
            if (!this.f320728c.isAlive() || this.f320735j) {
                m2.e(this.f320727b, hashCode() + " queue already release", null);
            } else {
                this.f320729d.post(aVar != null ? new i(aVar) : null);
            }
        }
    }

    public final void e() {
        m2.j(this.f320727b, hashCode() + " release resources", null);
        d dVar = new d(this);
        synchronized (this.f320736k) {
            if (!this.f320728c.isAlive() || this.f320735j) {
                m2.e(this.f320727b, hashCode() + " queueFirst already release", null);
            } else {
                this.f320729d.removeCallbacksAndMessages(null);
                this.f320729d.post(new i(dVar));
            }
        }
        synchronized (this.f320736k) {
            this.f320735j = true;
            this.f320747v = false;
        }
    }

    public final void f(di5.l lVar) {
        StringBuilder sb6 = new StringBuilder("setDrawBlendBitmapProvider:");
        sb6.append(lVar != null ? lVar.hashCode() : 0);
        m2.j(this.f320727b, sb6.toString(), null);
        this.f320737l = lVar;
    }

    public final void g(di5.l lVar) {
        StringBuilder sb6 = new StringBuilder("setDrawBlurBgBitmapProvider:");
        sb6.append(lVar != null ? lVar.hashCode() : 0);
        m2.j(this.f320727b, sb6.toString(), null);
        this.f320739n = lVar;
    }

    public final void h(boolean z16) {
        synchronized (this.f320741p) {
            this.f320740o = z16;
            m2.j(this.f320727b, "setDrawInOnFrameAvailable:" + z16, null);
        }
    }

    public final void i(long j16) {
        um0.h hVar = this.f320730e;
        if (hVar != null) {
            EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, j16);
        }
        this.f320746u = j16;
        um0.i.f374260a.c("eglPresentationTimeANDROID", "MicroMsg.GLEnvironmentUtil");
    }

    public final void j(MediaFormat mediaFormat) {
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        pm0.c cVar = this.f320726a;
        cVar.getClass();
        if (qy1.d.g().l("clicfg_handle_media_format_change", true, true, true)) {
            if (mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
                cVar.f328709a = mediaFormat.getInteger("width");
                int integer = mediaFormat.getInteger("height");
                cVar.f328710b = integer;
                rm0.a aVar = cVar.f328715g;
                if (aVar != null) {
                    aVar.w(cVar.f328709a, integer);
                }
            }
            int integer2 = cVar.f328710b;
            int integer3 = cVar.f328709a;
            int integer4 = mediaFormat.containsKey("crop-left") ? mediaFormat.getInteger("crop-left") : 0;
            int integer5 = mediaFormat.containsKey("crop-top") ? mediaFormat.getInteger("crop-top") : 0;
            if (mediaFormat.containsKey("crop-right")) {
                integer3 = mediaFormat.getInteger("crop-right") + 1;
            }
            if (mediaFormat.containsKey("crop-bottom")) {
                integer2 = mediaFormat.getInteger("crop-bottom") + 1;
            }
            m2.j("MicroMsg.Media.AbsSurfaceRenderer", "updateTextureSizeByMediaFormat:textureWidth->" + cVar.f328709a + " textureHeight->" + cVar.f328710b + " validLeft->" + integer4 + " validTop->" + integer2 + " validRight->" + integer3 + "  validBottom -> " + integer5, null);
            rm0.a aVar2 = cVar.f328715g;
            if (aVar2 != null) {
                Point point = new Point(integer4, integer2 + 1);
                Point point2 = new Point(integer3 + 1, integer5);
                aVar2.A = point;
                aVar2.B = point2;
            }
        }
    }
}
