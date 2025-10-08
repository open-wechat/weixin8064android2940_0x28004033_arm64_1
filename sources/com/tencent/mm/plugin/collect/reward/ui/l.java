package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes10.dex */
public class l implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.j f90897a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90898b;

    public l(QrRewardMainUI qrRewardMainUI, fp1.j jVar) {
        this.f90898b = qrRewardMainUI;
        this.f90897a = jVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.j jVar = this.f90897a;
        String str2 = jVar.f232585p;
        QrRewardMainUI qrRewardMainUI = this.f90898b;
        m2.j("MicroMsg.QrRewardMainUI", "set succ: %s, %s", str2, qrRewardMainUI.f90823q.getText());
        if (jVar.f232585p.equals(qrRewardMainUI.B)) {
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_WORD_STRING_SYNC, qrRewardMainUI.B);
            qrRewardMainUI.Q6();
        }
    }
}
