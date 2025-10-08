package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class d extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI f90876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(QrRewardGrantUI qrRewardGrantUI) {
        super(false);
        this.f90876d = qrRewardGrantUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f90876d.f90801p.setChecked(!r2.f90801p.isChecked());
    }
}
