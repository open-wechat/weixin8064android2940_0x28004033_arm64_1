package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes3.dex */
public class q implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90910a;

    public q(QrRewardMainUI qrRewardMainUI) {
        this.f90910a = qrRewardMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        QrRewardMainUI qrRewardMainUI = this.f90910a;
        String str = qrRewardMainUI.E;
        r1.a0(qrRewardMainUI.getContext(), qrRewardMainUI.E, false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 6);
    }
}
