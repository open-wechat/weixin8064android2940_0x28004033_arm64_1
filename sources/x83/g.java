package x83;

import wq4.cg4;
import wq4.dg4;

/* loaded from: classes9.dex */
public final class g implements s83.b {

    /* renamed from: a */
    public final /* synthetic */ o f421491a;

    public g(o oVar) {
        this.f421491a = oVar;
    }

    @Override // s83.b
    public void onComplete(boolean z16) {
        dg4 dg4Var;
        if (z16) {
            return;
        }
        b93.e eVar = this.f421491a.f421521b;
        cg4 cg4Var = (eVar == null || (dg4Var = ((b93.b) eVar).f13399c) == null) ? null : (cg4) dg4Var.getCustom(8);
        if (cg4Var == null) {
            return;
        }
        cg4Var.set(1, Boolean.FALSE);
    }
}
