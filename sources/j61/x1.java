package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.v5;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes6.dex */
public final class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277602d;

    /* renamed from: e */
    public final /* synthetic */ int f277603e;

    /* renamed from: f */
    public final /* synthetic */ y1 f277604f;

    public x1(com.tencent.mm.plugin.appbrand.y yVar, int i16, y1 y1Var) {
        this.f277602d = yVar;
        this.f277603e = i16;
        this.f277604f = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277602d;
        p5 p5VarL0 = yVar instanceof p5 ? (p5) yVar : yVar instanceof t8 ? ((t8) yVar).l0() : null;
        y1 y1Var = this.f277604f;
        int i16 = this.f277603e;
        if (p5VarL0 == null) {
            yVar.a(i16, y1Var.o("fail:page don't exist"));
        } else {
            p5VarL0.p(new v5(p5VarL0));
            yVar.a(i16, y1Var.o("ok"));
        }
    }
}
