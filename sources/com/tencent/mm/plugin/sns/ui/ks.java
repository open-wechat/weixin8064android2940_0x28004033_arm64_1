package com.tencent.mm.plugin.sns.ui;

import android.widget.AbsoluteLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ks implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159674d;

    public ks(SnsTimeLineUI snsTimeLineUI) {
        this.f159674d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$72");
        SnsTimeLineUI snsTimeLineUI = this.f159674d;
        SnsTimeLineUI.e7(snsTimeLineUI).f157757d.setSelection(0);
        ss ssVarP6 = SnsTimeLineUI.P6(snsTimeLineUI);
        ssVarP6.getClass();
        SnsMethodCalculate.markStartTimeMs("forceInit", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        if (ssVarP6.f160616t) {
            if (SnsTimeLineUI.f157682v2.booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "force init %s %s %s", Boolean.valueOf(ssVarP6.f160616t), Float.valueOf(ssVarP6.f160619w), Integer.valueOf(ssVarP6.f160617u));
            }
            SnsTimeLineUI snsTimeLineUI2 = ssVarP6.A;
            AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) SnsTimeLineUI.V6(snsTimeLineUI2).getLayoutParams();
            layoutParams.y = ssVarP6.f160617u;
            SnsTimeLineUI.V6(snsTimeLineUI2).setLayoutParams(layoutParams);
            ssVarP6.f160605f = ssVarP6.f160618v;
            ssVarP6.f160609m = ssVarP6.f160619w;
        }
        SnsMethodCalculate.markEndTimeMs("forceInit", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$RefreshAnim");
        SnsTimeLineUI.P6(snsTimeLineUI).c();
        hz3.e eVar = hz3.e.f265863a;
        SnsMethodCalculate.markStartTimeMs("userRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        hz3.e.f265873k = true;
        SnsMethodCalculate.markEndTimeMs("userRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.f157702p2 = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsTimeLineUI.U6(snsTimeLineUI).a(((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType(), SnsTimeLineUI.R6(snsTimeLineUI), SnsTimeLineUI.S6(snsTimeLineUI), SnsTimeLineUI.T6(snsTimeLineUI), SnsTimeLineUI.Y6(snsTimeLineUI));
        com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
        SnsMethodCalculate.markStartTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        Runnable runnable = snsTimeLineUI.f157687d2;
        SnsMethodCalculate.markEndTimeMs("access$7000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        q3VarSd.removeCallbacks(runnable);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_UPDATE_SNS_TIMELINE_SCENE_INT, 2);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$72");
    }
}
