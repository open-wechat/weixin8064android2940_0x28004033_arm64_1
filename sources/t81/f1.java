package t81;

import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import p003if.f$$c;

/* loaded from: classes8.dex */
public class f1 implements l61.o {

    /* renamed from: a, reason: collision with root package name */
    public final String f362288a = "MicroMsg.AppBrand.XWebVideoVideoController#" + hashCode();

    /* renamed from: b, reason: collision with root package name */
    public l61.m f362289b = null;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f362290c = false;

    /* renamed from: d, reason: collision with root package name */
    public final m71.m f362291d = new b1(this);

    /* renamed from: e, reason: collision with root package name */
    public final m71.n f362292e = new c1(this);

    /* renamed from: f, reason: collision with root package name */
    public final m71.g f362293f = new d1(this);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f362294g;

    public f1(g1 g1Var, y0 y0Var) {
        this.f362294g = g1Var;
        p003if.f fVar = g1Var.f362298a;
        e1 e1Var = new e1(this);
        fVar.C1 = e1Var;
        if (fVar.f269646h != null) {
            e1Var.a(fVar.f269675z);
        }
    }

    @Override // l61.o
    public boolean b() {
        return this.f362294g.f362298a.I1;
    }

    @Override // l61.o
    public Integer c() {
        p003if.f fVar = this.f362294g.f362298a;
        ze.f fVar2 = fVar.f269659s;
        if (fVar2 == null) {
            m2.s(fVar.B(), "getOriginPageViewId, invokeContext is null", null);
            return null;
        }
        p5 p5VarF = af.d.f(fVar2);
        if (p5VarF != null) {
            return Integer.valueOf(p5VarF.hashCode());
        }
        m2.s(fVar.B(), "getOriginPageViewId, pageView is null", null);
        return null;
    }

    @Override // l61.o
    public u1 g() {
        com.tencent.mm.plugin.appbrand.jsapi.media.n nVar = com.tencent.mm.plugin.appbrand.jsapi.media.n.f77090e;
        p003if.f fVar = this.f362294g.f362298a;
        return nVar.i1(fVar.P, fVar.Q);
    }

    @Override // l61.o
    public String getKey() {
        return this.f362294g.f362298a.A();
    }

    @Override // l61.o
    public l61.n getType() {
        return l61.n.Video;
    }

    @Override // l61.o
    public int getVideoHeight() {
        m71.e eVar = this.f362294g.f362298a.f269646h;
        m71.r rVar = !(eVar instanceof m71.r) ? null : (m71.r) eVar;
        if (rVar == null) {
            return 0;
        }
        return rVar.getVideoHeight();
    }

    @Override // l61.o
    public int getVideoWidth() {
        m71.e eVar = this.f362294g.f362298a.f269646h;
        m71.r rVar = !(eVar instanceof m71.r) ? null : (m71.r) eVar;
        if (rVar == null) {
            return 0;
        }
        return rVar.getVideoWidth();
    }

    @Override // l61.o
    public void j(l61.m mVar) {
        if (mVar != null) {
            if (this.f362290c) {
                m2.j(this.f362288a, "onLoadEnd from mPrepared", null);
                ((com.tencent.mm.plugin.appbrand.pip.y) mVar).b(this);
            } else {
                m2.j(this.f362288a, "onLoading from mPrepared", null);
                ((com.tencent.mm.plugin.appbrand.pip.y) mVar).c(this);
            }
        }
        this.f362289b = mVar;
    }

    @Override // l61.o
    public void pause() {
        p003if.f fVar = this.f362294g.f362298a;
        fVar.getClass();
        fVar.Q(new f$$c(fVar, false));
    }

    @Override // l61.o
    public void release() {
        p003if.f fVar = this.f362294g.f362298a;
        fVar.getClass();
        fVar.Q(new p003if.u(fVar));
    }

    @Override // l61.o
    public void start() {
        p003if.f fVar = this.f362294g.f362298a;
        fVar.getClass();
        fVar.Q(new p003if.t(fVar));
    }
}
