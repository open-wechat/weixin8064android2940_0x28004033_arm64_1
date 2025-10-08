package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mq implements s35.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159949d;

    public mq(SnsTimeLineUI snsTimeLineUI) {
        this.f159949d = snsTimeLineUI;
    }

    @Override // s35.k
    public void h6(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$29");
        Boolean bool = SnsTimeLineUI.f157678r2;
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        View view = this.f159949d.W1;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        view.setPadding(0, i16, 0, 0);
        SnsMethodCalculate.markEndTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$29");
    }
}
