package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes10.dex */
public class h0 implements fp1.b {

    /* renamed from: a */
    public final /* synthetic */ fp1.h f90886a;

    /* renamed from: b */
    public final /* synthetic */ QrRewardSelectMoneyUI f90887b;

    public h0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI, fp1.h hVar) {
        this.f90887b = qrRewardSelectMoneyUI;
        this.f90886a = hVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        m2.e("MicroMsg.QrRewardSelectMoneyUI", "net error: %s", this.f90886a);
        QrRewardSelectMoneyUI qrRewardSelectMoneyUI = this.f90887b;
        e1.F(qrRewardSelectMoneyUI.getContext(), qrRewardSelectMoneyUI.getString(R.string.l0g), null, false, new g0(this));
    }
}
