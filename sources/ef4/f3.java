package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class f3 implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ WeCoinRechargeView f220970a;

    public f3(WeCoinRechargeView weCoinRechargeView) {
        this.f220970a = weCoinRechargeView;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        df4.n0 n0Var = this.f220970a.f169168e;
        if (n0Var != null) {
            n0Var.C3();
        } else {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        df4.n0 n0Var = this.f220970a.f169168e;
        if (n0Var != null) {
            n0Var.C3();
        } else {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
    }
}
