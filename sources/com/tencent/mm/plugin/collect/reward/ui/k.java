package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes10.dex */
public class k implements fp1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fp1.j f90894a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90895b;

    public k(QrRewardMainUI qrRewardMainUI, fp1.j jVar) {
        this.f90895b = qrRewardMainUI;
        this.f90894a = jVar;
    }

    @Override // fp1.b
    public void a(int i16, int i17, String str, n1 n1Var) {
        fp1.j jVar = this.f90894a;
        m2.e("MicroMsg.QrRewardMainUI", "set word error: %s, %s", Integer.valueOf(jVar.f232583n.f414638d), jVar.f232583n.f414639e);
        String str2 = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_WORD_STRING_SYNC, "");
        QrRewardMainUI qrRewardMainUI = this.f90895b;
        qrRewardMainUI.B = str2;
        qrRewardMainUI.R6(qrRewardMainUI.M6());
        qrRewardMainUI.f90823q.setText("");
        qrRewardMainUI.Q6();
        if (x8.K0(jVar.f232583n.f414639e)) {
            return;
        }
        co.a.makeText(qrRewardMainUI, jVar.f232583n.f414639e, 0).show();
    }
}
