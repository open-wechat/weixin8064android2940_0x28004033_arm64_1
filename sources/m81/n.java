package m81;

import af.n0;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.pip.y;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements l61.o {

    /* renamed from: a, reason: collision with root package name */
    public l61.m f303326a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f303327b = -1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f303328c;

    public n(o oVar, l lVar) {
        this.f303328c = oVar;
        m mVar = new m(this);
        df.b bVar = oVar.f303329a;
        bVar.L = mVar;
        n0.a(bVar.M, mVar);
    }

    @Override // l61.o
    public boolean b() {
        return this.f303328c.f303329a.R;
    }

    @Override // l61.o
    public Integer c() {
        df.b bVar = this.f303328c.f303329a;
        ze.f fVar = bVar.f210837p;
        if (fVar == null) {
            m2.s(bVar.w(), "getOriginPageViewId, invokeContext is null", null);
            return null;
        }
        p5 p5VarF = af.d.f(fVar);
        if (p5VarF != null) {
            return Integer.valueOf(p5VarF.hashCode());
        }
        m2.s(bVar.w(), "getOriginPageViewId, pageView is null", null);
        return null;
    }

    @Override // l61.o
    public u1 g() {
        com.tencent.mm.plugin.appbrand.jsapi.media.n nVar = com.tencent.mm.plugin.appbrand.jsapi.media.n.f77090e;
        df.b bVar = this.f303328c.f303329a;
        return nVar.i1(bVar.f210842u, bVar.f210843v);
    }

    @Override // l61.o
    public String getKey() {
        return this.f303328c.f303329a.v();
    }

    @Override // l61.o
    public l61.n getType() {
        return l61.n.LivePlayer;
    }

    @Override // l61.o
    public int getVideoHeight() {
        return -1;
    }

    @Override // l61.o
    public int getVideoWidth() {
        return -1;
    }

    @Override // l61.o
    public void j(l61.m mVar) {
        this.f303326a = mVar;
        if (mVar != null) {
            switch (this.f303327b) {
                case 0:
                    ((y) mVar).c(this);
                    break;
                case 1:
                    ((y) mVar).b(this);
                    break;
                case 2:
                    y yVar = (y) mVar;
                    yVar.b(this);
                    yVar.e(this, true);
                    break;
                case 3:
                    y yVar2 = (y) mVar;
                    yVar2.b(this);
                    yVar2.e(this, false);
                    break;
                case 4:
                    ((y) mVar).d(this);
                    break;
                case 5:
                    ((y) mVar).a(this);
                    break;
                case 6:
                    ((y) mVar).g(this);
                    break;
                case 7:
                    ((y) mVar).f(this);
                    break;
            }
        }
    }

    @Override // l61.o
    public void pause() {
        this.f303328c.f303329a.C("stop", null);
    }

    @Override // l61.o
    public void release() {
        final df.b bVar = this.f303328c.f303329a;
        bVar.getClass();
        bVar.L(new Runnable() { // from class: df.b$$e
            @Override // java.lang.Runnable
            public final void run() {
                bVar.J();
            }
        });
    }

    @Override // l61.o
    public void start() {
        this.f303328c.f303329a.H();
    }
}
