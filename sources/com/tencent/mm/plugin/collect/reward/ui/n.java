package com.tencent.mm.plugin.collect.reward.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes10.dex */
public class n implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90903d;

    public n(QrRewardMainUI qrRewardMainUI) {
        this.f90903d = qrRewardMainUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        QrRewardMainUI qrRewardMainUI = this.f90903d;
        if (itemId == 1) {
            qrRewardMainUI.B = "";
            qrRewardMainUI.O6();
            qrRewardMainUI.R6(true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 3);
            return;
        }
        if (itemId != 2) {
            m2.j("MicroMsg.QrRewardMainUI", "unknown menu: %s", Integer.valueOf(menuItem.getItemId()));
            int i17 = QrRewardMainUI.K;
            qrRewardMainUI.R6(true);
            return;
        }
        int i18 = QrRewardMainUI.K;
        qrRewardMainUI.R6(false);
        qrRewardMainUI.f90823q.setCursorVisible(true);
        qrRewardMainUI.f90823q.requestFocus();
        qrRewardMainUI.f90823q.requestFocusFromTouch();
        qrRewardMainUI.f90823q.postDelayed(new t(qrRewardMainUI), 200L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 1, 4);
    }
}
