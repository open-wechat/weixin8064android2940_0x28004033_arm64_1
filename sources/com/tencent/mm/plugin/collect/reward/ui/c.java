package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.sb;

/* loaded from: classes10.dex */
public class c extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI f90873e;

    public c(QrRewardGrantUI qrRewardGrantUI) {
        this.f90873e = qrRewardGrantUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        QrRewardGrantUI qrRewardGrantUI = this.f90873e;
        if (QrRewardGrantUI.L6(qrRewardGrantUI, (int) Math.round(x8.F(qrRewardGrantUI.f90798m.getText(), 0.0d) * 100.0d))) {
            QrRewardGrantUI.O6(qrRewardGrantUI);
        }
    }
}
