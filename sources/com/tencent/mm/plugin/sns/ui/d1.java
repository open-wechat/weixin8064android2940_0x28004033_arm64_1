package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d1 implements y45.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f158338a;

    public d1(l1 l1Var) {
        this.f158338a = l1Var;
    }

    @Override // y45.e1
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onBack", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$5");
        l1 l1Var = this.f158338a;
        if (l1Var.f159697l.getVisibility() == 0) {
            l1Var.f159697l.setVisibility(8);
        } else {
            ((Activity) l1.a(l1Var)).finish();
        }
        SnsMethodCalculate.markEndTimeMs("onBack", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$5");
    }
}
