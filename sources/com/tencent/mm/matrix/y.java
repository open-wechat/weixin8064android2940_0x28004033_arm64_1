package com.tencent.mm.matrix;

import com.tencent.matrix.openglleak.hook.OpenGLHook;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import tq4.lf;

/* loaded from: classes11.dex */
public class y implements com.tencent.mm.matrix.dice.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f64843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pg.c f64844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f64845f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f64846g;

    public y(o oVar, boolean z16, pg.c cVar, double d16) {
        this.f64846g = oVar;
        this.f64843d = z16;
        this.f64844e = cVar;
        this.f64845f = d16;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return 0L;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        if (this.f64843d) {
            sh.d dVar = new sh.d(a3.f181960a);
            o oVar = this.f64846g;
            oVar.f64831n = dVar;
            OpenGLHook.getInstance().setJavaStackDump(true);
            oVar.f64831n.getClass();
            OpenGLHook.getInstance().setNativeStackDump(true);
            sh.d dVar2 = oVar.f64831n;
            b0 b0Var = new b0(oVar);
            dVar2.getClass();
            if (sh.d.f356091m != null) {
                vi.j.b("matrix.OpenglLeakPlugin", "OpenglReportCallback register again, May be overwrite !!!", new Object[0]);
            }
            sh.d.f356091m = b0Var;
            this.f64844e.a(oVar.f64831n);
            m2.j("MatrixDelegate", "[OpenglLeakPlugin: Matrix add OpenglLeakPlugin success]", null);
            com.tencent.mm.app.x.INSTANCE.a(new x(this));
        }
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "OpenglLeakPlugin_Dice";
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (m2.g() <= 1 || lf.f366630k) {
            return 1.0d;
        }
        return this.f64845f;
    }
}
