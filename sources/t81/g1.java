package t81;

import android.graphics.Point;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class g1 implements l61.j {

    /* renamed from: a */
    public final p003if.f f362298a;

    /* renamed from: b */
    public final f1 f362299b = new f1(this, null);

    public g1(p003if.f fVar) {
        this.f362298a = fVar;
        y0 y0Var = new y0(this);
        fVar.D1 = y0Var;
        kf.e eVar = fVar.f269647i;
        if (eVar != null) {
            b0 b0Var = (b0) eVar;
            synchronized (b0Var) {
                b0Var.f362279h = y0Var;
            }
        }
        z0 z0Var = new z0(this);
        fVar.E1 = z0Var;
        kf.e eVar2 = fVar.f269647i;
        if (eVar2 != null) {
            b0 b0Var2 = (b0) eVar2;
            synchronized (b0Var2) {
                b0Var2.f362280i = z0Var;
            }
        }
    }

    public boolean a() {
        return this.f362298a.K1.get();
    }

    @Override // l61.j
    public void e(p5 p5Var, l61.i iVar) {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = p5Var.getF139120e();
        p003if.f fVar = this.f362298a;
        if (f139120e == null) {
            m2.s("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "getVideoPositionAsync, null == jsRuntime", null);
            iVar.a(fVar.D(), fVar.E());
            return;
        }
        String str = "document.querySelector('embed[embed-id=\"" + fVar.f298014d + "\"]').getBoundingClientRect().toJSON()";
        m2.j("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "getVideoPositionAsync, jsScript: " + str, null);
        f139120e.evaluateJavascript(str, new a1(this, iVar));
    }

    @Override // l61.j
    public int h() {
        p003if.f fVar = this.f362298a;
        int i16 = (int) (fVar.F1 * fVar.E);
        fVar.B();
        return i16;
    }

    @Override // l61.j
    public boolean isPlaying() {
        return this.f362298a.G();
    }

    @Override // l61.j
    public int k() {
        p003if.f fVar = this.f362298a;
        int i16 = (int) (fVar.G1 * fVar.F);
        fVar.B();
        return i16;
    }

    @Override // l61.j
    public Point m() {
        p003if.f fVar = this.f362298a;
        return new Point(fVar.D(), fVar.E());
    }

    @Override // l61.j
    public l61.o n() {
        return this.f362299b;
    }
}
