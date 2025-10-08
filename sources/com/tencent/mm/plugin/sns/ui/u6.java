package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f160687d;

    public u6(i6 i6Var) {
        this.f160687d = i6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewSightWidget$9");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "showProgress", null);
        i6 i6Var = this.f160687d;
        MMActivity mMActivity = i6Var.f159994d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), i6Var.f159994d.getString(R.string.jeu), false, false, new t6(this));
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        i6Var.f158751a0 = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewSightWidget$9");
    }
}
