package com.tencent.mm.plugin.collect.reward.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class w extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(QrRewardMainUI qrRewardMainUI) {
        super(false);
        this.f90919d = qrRewardMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        QrRewardMainUI qrRewardMainUI = this.f90919d;
        qrRewardMainUI.hideVKB();
        int i16 = QrRewardMainUI.K;
        qrRewardMainUI.getClass();
        i1 i1Var = new i1((Context) qrRewardMainUI, 1, false);
        i1Var.f198461i = new m(qrRewardMainUI);
        i1Var.f198469q = new n(qrRewardMainUI);
        i1Var.u();
    }
}
