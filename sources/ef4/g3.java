package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class g3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ WeCoinRechargeView f220976a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f220977b;

    public g3(WeCoinRechargeView weCoinRechargeView, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f220976a = weCoinRechargeView;
        this.f220977b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        df4.n0 n0Var = this.f220976a.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.B3(10);
        this.f220977b.z();
    }
}
