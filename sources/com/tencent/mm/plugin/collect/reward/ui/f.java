package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class f implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.g f90880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI f90881b;

    public f(QrRewardGrantUI qrRewardGrantUI, fp1.g gVar) {
        this.f90881b = qrRewardGrantUI;
        this.f90880a = gVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.g gVar = this.f90880a;
        m2.e("MicroMsg.QrRewardGrantUI", "place order error: %s, %s", Integer.valueOf(gVar.f232574n.f407637d), gVar.f232574n.f407638e);
        boolean zK0 = x8.K0(gVar.f232574n.f407638e);
        QrRewardGrantUI qrRewardGrantUI = this.f90881b;
        if (!zK0) {
            co.a.makeText(qrRewardGrantUI, gVar.f232574n.f407638e, 0).show();
        }
        if (((WalletBaseUI) qrRewardGrantUI).mKindaEnable) {
            qrRewardGrantUI.hideLoading();
        }
    }
}
