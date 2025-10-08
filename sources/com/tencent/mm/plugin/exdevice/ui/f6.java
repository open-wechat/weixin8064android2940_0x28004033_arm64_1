package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class f6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m6 f93912d;

    public f6(m6 m6Var) {
        this.f93912d = m6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m6 m6Var = this.f93912d;
        ExdeviceRankInfoUI exdeviceRankInfoUI = m6Var.f94025a;
        int i16 = ExdeviceRankInfoUI.W;
        exdeviceRankInfoUI.S6();
        if (!x8.K0(m6Var.f94025a.H)) {
            m6Var.f94025a.addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new e6(this));
        }
        ExdeviceRankInfoUI exdeviceRankInfoUI2 = m6Var.f94025a;
        ExdeviceRankChampionInfoView exdeviceRankChampionInfoView = exdeviceRankInfoUI2.f93793i;
        if (exdeviceRankChampionInfoView != null) {
            exdeviceRankChampionInfoView.a(exdeviceRankInfoUI2.A);
        }
        ExdeviceRankInfoUI exdeviceRankInfoUI3 = m6Var.f94025a;
        ExdeviceRankInfoUI.L6(exdeviceRankInfoUI3, exdeviceRankInfoUI3.S);
    }
}
