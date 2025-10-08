package com.tencent.mm.plugin.sns.ui;

import android.view.ViewGroup;
import android.view.animation.Animation;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fk implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ hk f158574a;

    public fk(hk hkVar) {
        this.f158574a = hkVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
        hk hkVar = this.f158574a;
        bk bkVar = hkVar.f158709m;
        ViewGroup viewGroup = hkVar.f158707h;
        com.tencent.mm.plugin.sns.storage.q1 q1Var = hkVar.f158703d;
        int i16 = bk.f158155y;
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        bkVar.F(viewGroup, q1Var);
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4$1");
    }
}
