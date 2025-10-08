package jr2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.logger.Logger;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class k0 implements o65.e, a {
    public static final /* synthetic */ int C = 0;
    public di5.a A;
    public di5.p B;

    /* renamed from: d */
    public final TextureRegistry.SurfaceTextureEntry f283168d;

    /* renamed from: e */
    public final g f283169e;

    /* renamed from: f */
    public final ir2.f f283170f;

    /* renamed from: g */
    public final String f283171g;

    /* renamed from: h */
    public final SurfaceTexture f283172h;

    /* renamed from: i */
    public final long f283173i;

    /* renamed from: m */
    public final o65.p f283174m;

    /* renamed from: n */
    public r0 f283175n;

    /* renamed from: o */
    public e f283176o;

    /* renamed from: p */
    public boolean f283177p;

    /* renamed from: q */
    public Surface f283178q;

    /* renamed from: r */
    public boolean f283179r;

    /* renamed from: s */
    public final HashMap f283180s;

    /* renamed from: t */
    public di5.a f283181t;

    /* renamed from: u */
    public b74.r f283182u;

    /* renamed from: v */
    public ho4.i0 f283183v;

    /* renamed from: w */
    public di5.a f283184w;

    /* renamed from: x */
    public di5.a f283185x;

    /* renamed from: y */
    public di5.a f283186y;

    /* renamed from: z */
    public di5.a f283187z;

    static {
        Logger.setLogProxy(new l65.l());
        Logger.setLevel(2);
    }

    public k0(TextureRegistry.SurfaceTextureEntry surface, g eventSinkProvider, ir2.f fVar) {
        kotlin.jvm.internal.o.g(surface, "surface");
        kotlin.jvm.internal.o.g(eventSinkProvider, "eventSinkProvider");
        this.f283168d = surface;
        this.f283169e = eventSinkProvider;
        this.f283170f = fVar;
        String str = "MicroMsg.FlutterTPEffectPlayer@" + hashCode();
        this.f283171g = str;
        SurfaceTexture surfaceTexture = surface.surfaceTexture();
        kotlin.jvm.internal.o.f(surfaceTexture, "surfaceTexture(...)");
        this.f283172h = surfaceTexture;
        long jId = surface.id();
        this.f283173i = jId;
        this.f283174m = new o65.p();
        this.f283180s = new HashMap();
        m2.j(str, "create FlutterTPEffectPlayer,textureId:" + jId, null);
    }

    @Override // o65.e
    public void a(SurfaceTexture surfaceTexture) {
        m2.j(this.f283171g, "onSurfaceDestroy", null);
        this.f283178q = null;
        r0 r0Var = this.f283175n;
        if (r0Var != null) {
            r0Var.stop();
        }
    }

    @Override // o65.e
    public void b(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j(this.f283171g, "onSurfaceAvailable size:[" + i16 + ", " + i17 + ']', null);
        Surface surface = new Surface(surfaceTexture);
        this.f283178q = surface;
        r0 r0Var = this.f283175n;
        if (r0Var != null) {
            r0Var.J(surface, this.f283179r);
        }
    }

    @Override // o65.e
    public void c(SurfaceTexture surfaceTexture) {
    }

    public final void d() {
        r0 r0Var = this.f283175n;
        if (r0Var != null) {
            r0Var.R();
        }
        r0 r0Var2 = this.f283175n;
        if (r0Var2 != null) {
            y64.b.i(r0Var2, null, 1, null);
        }
        r0 r0Var3 = this.f283175n;
        if (r0Var3 != null) {
            r0Var3.P();
        }
        r0 r0Var4 = this.f283175n;
        if (r0Var4 != null) {
            r0Var4.recycle();
        }
        this.f283175n = null;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        r0 r0Var5 = new r0(context);
        this.f283175n = r0Var5;
        r0Var5.E(new h(this));
        r0 r0Var6 = this.f283175n;
        if (r0Var6 != null) {
            r0Var6.f432478u = new i(this);
        }
        if (r0Var6 != null) {
            r0Var6.K = new j(this);
        }
        if (r0Var6 != null) {
            r0Var6.L = new k(this);
        }
        if (r0Var6 != null) {
            r0Var6.f432479v = new l(this);
        }
        if (r0Var6 != null) {
            r0Var6.f432480w = new m(this);
        }
        r0 r0Var7 = r0Var6 instanceof y64.v ? r0Var6 : null;
        if (r0Var7 == null) {
            return;
        }
        r0Var7.f432471n = this.f283182u;
    }

    public final void e() {
        m2.j(this.f283171g, "release", null);
        this.f283179r = false;
        r0 r0Var = this.f283175n;
        if (r0Var != null) {
            r0Var.R();
        }
        r0 r0Var2 = this.f283175n;
        if (r0Var2 != null) {
            y64.b.i(r0Var2, null, 1, null);
        }
        r0 r0Var3 = this.f283175n;
        if (r0Var3 != null) {
            r0Var3.stop();
        }
        r0 r0Var4 = this.f283175n;
        if (r0Var4 != null) {
            r0Var4.recycle();
        }
        this.f283175n = null;
        this.f283168d.release();
        o65.p pVar = this.f283174m;
        pVar.f();
        pVar.b();
        e eVar = this.f283176o;
        if (eVar != null) {
            ah0.v.V(new b(eVar));
        }
    }

    public void f(boolean z16, boolean z17) {
        if (!z17) {
            if (z16) {
                e eVar = this.f283176o;
                if (eVar != null) {
                    ah0.v.V(new b(eVar));
                }
            } else {
                e eVar2 = this.f283176o;
                if (eVar2 != null) {
                    ah0.v.V(new d(eVar2));
                }
            }
        }
        this.f283177p = z16;
        r0 r0Var = this.f283175n;
        if (r0Var != null) {
            r0Var.C(z16);
        }
    }
}
