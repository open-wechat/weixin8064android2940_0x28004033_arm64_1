package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;

/* loaded from: classes6.dex */
public final class c3 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeCoinRechargeView f220931a;

    public c3(WeCoinRechargeView weCoinRechargeView) {
        this.f220931a = weCoinRechargeView;
    }

    @Override // i90.t0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "changeSwitchWechatForStatus2CommonTips onCancalBtn.", null);
    }

    @Override // i90.t0
    public void onSuccess() {
        ((h90.z0) ((i90.u0) bv4.n0.c(i90.u0.class))).aa(false, 8L);
        df4.n0 n0Var = this.f220931a.f169168e;
        if (n0Var == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        n0Var.C3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "changeSwitchWechatForStatus2CommonTips onPositionBtn.", null);
    }
}
