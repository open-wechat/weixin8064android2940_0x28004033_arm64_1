package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.g64;

/* loaded from: classes4.dex */
public class iw implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUI f159532d;

    public iw(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f159532d = snsWsFoldDetailUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$8");
        if (menuItem.getItemId() == 1) {
            SnsWsFoldDetailUI snsWsFoldDetailUI = this.f159532d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "set unfold, username:%s", snsWsFoldDetailUI.f157906p);
            g64 g64Var = new g64();
            g64Var.f399657d = snsWsFoldDetailUI.f157906p;
            g64Var.f399658e = 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(x61.a1.CTRL_INDEX, g64Var));
            e8 e8VarCb = com.tencent.mm.plugin.sns.model.l4.cb();
            String str = snsWsFoldDetailUI.f157906p;
            e8VarCb.getClass();
            SnsMethodCalculate.markStartTimeMs("setUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            e8VarCb.f158468m.add(str);
            SnsMethodCalculate.markEndTimeMs("setUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            snsWsFoldDetailUI.K6();
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            tw4.u7.h(snsWsFoldDetailUI.getContext(), snsWsFoldDetailUI.getString(R.string.f49034ji5));
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("comfirmUnfoldButton", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            l0Var.f155114a0.f57816m = 1L;
            SnsMethodCalculate.markEndTimeMs("comfirmUnfoldButton", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$8");
    }
}
