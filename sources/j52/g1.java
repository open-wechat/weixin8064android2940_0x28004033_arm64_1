package j52;

import wq4.s21;
import wq4.xo1;

/* loaded from: classes.dex */
public final class g1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f277007a;

    public g1(v1 v1Var) {
        this.f277007a = v1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        v1 v1Var = this.f277007a;
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "doGetGiftList errType:" + i16 + ", errCode:" + i17, null);
        if (i16 == 0 && i17 == 0) {
            xo1 xo1Var = (xo1) ((s21) fVar.f66523d).getCustom(5);
            v1Var.L = (xo1Var != null ? xo1Var.getInteger(0) : v1.N) + 1;
            v1Var.K3(null);
        }
        v1.E3(v1Var, "initView");
        return oh5.f0.f319900a;
    }
}
