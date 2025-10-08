package ff;

import android.graphics.Point;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e0 implements l61.j, l61.o, af.m0 {

    /* renamed from: a */
    public final i0 f228484a;

    /* renamed from: b */
    public int f228485b;

    /* renamed from: c */
    public l61.m f228486c;

    public e0(i0 pluginHandler) {
        kotlin.jvm.internal.o.g(pluginHandler, "pluginHandler");
        this.f228484a = pluginHandler;
        gf.c cVar = pluginHandler.f228512o;
        if (cVar != null) {
            p81.h hVar = (p81.h) cVar;
            hVar.f325770i = this;
            af.n0.a(hVar.f325771j, this);
        }
        this.f228485b = -1;
    }

    @Override // af.m0
    public void a() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).a(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 5;
        }
    }

    @Override // l61.o
    public boolean b() {
        return false;
    }

    @Override // l61.o
    public Integer c() {
        i0 i0Var = this.f228484a;
        ze.f fVar = i0Var.f228513p;
        if (fVar == null) {
            m2.s(i0Var.x(), "getOriginPageViewId, invokeContext is null", null);
            return null;
        }
        p5 p5VarF = af.d.f(fVar);
        if (p5VarF != null) {
            return Integer.valueOf(p5VarF.hashCode());
        }
        m2.s(i0Var.x(), "getOriginPageViewId, pageView is null", null);
        return null;
    }

    @Override // af.m0
    public void d(boolean z16) {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).e(this, z16);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = z16 ? 2 : 3;
        }
    }

    @Override // l61.j
    public void e(p5 pageView, l61.i onVideoPositionGotCallback) {
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(onVideoPositionGotCallback, "onVideoPositionGotCallback");
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = pageView.getF139120e();
        i0 i0Var = this.f228484a;
        if (f139120e == null) {
            m2.s("MicroMsg.AppBrand.LivePusherOriginVideoContainer", "getVideoPositionAsync, jsRuntime is null", null);
            onVideoPositionGotCallback.a(i0Var.N, i0Var.P);
        } else {
            f139120e.evaluateJavascript("document.querySelector('embed[embed-id=" + i0Var.f298014d + "]').getBoundingClientRect().toJSON()", new d0(this, onVideoPositionGotCallback));
        }
    }

    @Override // af.m0
    public void f() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).f(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 7;
        }
    }

    @Override // l61.o
    public u1 g() {
        return com.tencent.mm.plugin.appbrand.jsapi.media.n.f77090e.i1(true, true);
    }

    @Override // l61.o
    public String getKey() {
        String strW = this.f228484a.w();
        kotlin.jvm.internal.o.f(strW, "also(...)");
        return strW;
    }

    @Override // l61.o
    public l61.n getType() {
        return l61.n.LivePusher;
    }

    @Override // l61.o
    public int getVideoHeight() {
        return -1;
    }

    @Override // l61.o
    public int getVideoWidth() {
        return -1;
    }

    @Override // l61.j
    public int h() {
        return this.f228484a.f228514q;
    }

    @Override // af.m0
    public void i() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).c(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 0;
        }
    }

    @Override // l61.j
    public boolean isPlaying() {
        o oVar = this.f228484a.f228509i;
        if (oVar != null) {
            return oVar.isPushing();
        }
        return false;
    }

    @Override // l61.o
    public void j(l61.m mVar) {
        this.f228486c = mVar;
        if (mVar != null) {
            switch (this.f228485b) {
                case 0:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).c(this);
                    break;
                case 1:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).b(this);
                    break;
                case 2:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).e(this, true);
                    break;
                case 3:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).e(this, false);
                    break;
                case 4:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).d(this);
                    break;
                case 5:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).a(this);
                    break;
                case 6:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).g(this);
                    break;
                case 7:
                    ((com.tencent.mm.plugin.appbrand.pip.y) mVar).f(this);
                    break;
            }
            this.f228485b = -1;
        }
    }

    @Override // l61.j
    public int k() {
        return this.f228484a.f228515r;
    }

    @Override // af.m0
    public void l() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).b(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 1;
        }
    }

    @Override // l61.j
    public Point m() {
        i0 i0Var = this.f228484a;
        return new Point(i0Var.N, i0Var.P);
    }

    @Override // l61.j
    public l61.o n() {
        return this;
    }

    public final boolean o(Surface surface) {
        i0 i0Var = this.f228484a;
        o oVar = i0Var.f228509i;
        if (oVar != null) {
            oVar.setSurface(surface);
            return true;
        }
        m2.s(i0Var.x(), "setSurface, Adapter is null", null);
        return false;
    }

    @Override // af.m0
    public void onPause() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).d(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 4;
        }
    }

    @Override // af.m0
    public void onStop() {
        oh5.f0 f0Var;
        l61.m mVar = this.f228486c;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).g(this);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f228485b = 6;
        }
    }

    public final boolean p(int i16, int i17) {
        o oVar;
        i0 i0Var = this.f228484a;
        i0Var.x();
        if (i16 == 0 || i17 == 0 || (oVar = i0Var.f228509i) == null) {
            m2.s(i0Var.x(), "setSurfaceSize, Adapter is null", null);
            return false;
        }
        oVar.setSurfaceSize(i16, i17);
        return true;
    }

    @Override // l61.o
    public void pause() {
        i0 i0Var = this.f228484a;
        i0Var.getClass();
        m2.j("MicroMsg.SameLayer.LivePusherPluginHandler", "pauseExternal", null);
        i0Var.H = true;
        i0Var.G(new i0$$f(i0Var, "pause"));
    }

    @Override // l61.o
    public void release() {
        final i0 i0Var = this.f228484a;
        i0Var.H = false;
        i0Var.G(new Runnable() { // from class: ff.i0$$b
            @Override // java.lang.Runnable
            public final void run() {
                i0Var.E();
            }
        });
    }

    @Override // l61.o
    public void start() {
        i0 i0Var = this.f228484a;
        m2.j("MicroMsg.SameLayer.LivePusherPluginHandler", "startExternal mHadPauseFromExternal:%b mAdapter.isPushing():%b", Boolean.valueOf(i0Var.H), Boolean.valueOf(((n1) i0Var.f228509i).isPushing()));
        o oVar = i0Var.f228509i;
        if (oVar != null && !((n1) oVar).isPushing()) {
            i0Var.G(new i0$$f(i0Var, "start"));
        } else if (i0Var.H && ((n1) i0Var.f228509i).isPushing()) {
            i0Var.G(new i0$$f(i0Var, "resume"));
        }
        i0Var.H = false;
    }
}
