package y62;

import wq4.wr4;

/* loaded from: classes3.dex */
public final class qm implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ vm f431548d;

    public qm(vm vmVar) {
        this.f431548d = vmVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        lm lmVar;
        wr4 wr4Var = (wr4) obj;
        vm vmVar = this.f431548d;
        com.tencent.mm.sdk.platformtools.m2.j(vmVar.f431995m, "expiredGiftRecommend receive info = " + wr4Var, null);
        if (wr4Var == null) {
            vmVar.Q3("expiredGiftRecommend", true);
        } else {
            if (!vm.N3(vmVar, wr4Var) || (lmVar = (lm) vmVar.controller(lm.class)) == null) {
                return;
            }
            lmVar.f431199r = Long.valueOf(wr4Var.getLong(0));
        }
    }
}
