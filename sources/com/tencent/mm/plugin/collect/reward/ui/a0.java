package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a0 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90871a;

    public a0(QrRewardMainUI qrRewardMainUI) {
        this.f90871a = qrRewardMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) throws ClassNotFoundException {
        QrRewardMainUI qrRewardMainUI = this.f90871a;
        m2.j("MicroMsg.QrRewardMainUI", "click set code, %s", Boolean.valueOf(qrRewardMainUI.I));
        QrRewardMainUI.L6(qrRewardMainUI, false);
    }
}
