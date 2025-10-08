package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class m implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardMainUI f90900d;

    public m(QrRewardMainUI qrRewardMainUI) {
        this.f90900d = qrRewardMainUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        QrRewardMainUI qrRewardMainUI = this.f90900d;
        String string = qrRewardMainUI.getString(R.string.f48554hp4);
        int i16 = QrRewardMainUI.K;
        g4Var.p(1, string, qrRewardMainUI.M6() ? qrRewardMainUI.getString(R.string.hp_) : "", 0);
        g4Var.p(2, qrRewardMainUI.getString(R.string.hp5), qrRewardMainUI.M6() ? "" : qrRewardMainUI.getString(R.string.hp_), 0);
    }
}
