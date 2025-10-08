package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import wq4.q45;

/* loaded from: classes4.dex */
public class o implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ay2.l f224562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224563b;

    public o(HoneyPayCardManagerUI honeyPayCardManagerUI, ay2.l lVar) {
        this.f224563b = honeyPayCardManagerUI;
        this.f224562a = lVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        q45 q45Var = this.f224562a.f10325r;
        int i18 = HoneyPayCardManagerUI.Z;
        this.f224563b.O6(q45Var);
    }
}
