package qb2;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import wq4.kj1;
import wq4.s21;

/* loaded from: classes.dex */
public final class b1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f334177b;

    public b1(e4 e4Var, di5.p pVar) {
        this.f334176a = e4Var;
        this.f334177b = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        e4 e4Var = this.f334176a;
        com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "doGetGiftList errType:" + i16 + ", errCode:" + i17, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.p pVar = this.f334177b;
        if (i16 == 0 && i17 == 0) {
            nc ncVar = nc.f334681a;
            nc.f334680J = ((s21) fVar.f66523d).getByteString(2);
            nc.K = ((s21) fVar.f66523d).getInteger(3);
            nc.L = ((s21) fVar.f66523d).getInteger(4);
            if (md2.k4.f304092a.A1()) {
                kj1 kj1Var = new kj1();
                kj1Var.set(1, g32.i4.f235504a.a(11250));
                kj1Var.set(2, np2.c.f(e4Var.f334292c));
                ma5.g gVarJ = kj1Var.d().j();
                gVarJ.K(new a1(pVar, i17, e4Var));
                if (e4Var.J() == null || !(e4Var.J() instanceof MMActivity)) {
                    return gVarJ;
                }
                Context contextJ = e4Var.J();
                kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) contextJ);
                return gVarJ;
            }
            if (pVar == null) {
                return null;
            }
            pVar.invoke(Boolean.TRUE, Integer.valueOf(i17));
        } else {
            if (pVar == null) {
                return null;
            }
            pVar.invoke(Boolean.FALSE, Integer.valueOf(i17));
        }
        return f0Var;
    }
}
