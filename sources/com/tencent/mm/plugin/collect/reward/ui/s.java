package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class s extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(QrRewardMainUI qrRewardMainUI) {
        super(false);
        this.f90915d = qrRewardMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        QrRewardMainUI.L6(this.f90915d, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 1);
    }
}
