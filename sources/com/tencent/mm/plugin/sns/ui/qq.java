package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160389d;

    public qq(SnsTimeLineUI snsTimeLineUI) {
        this.f160389d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$32");
        SnsTimeLineUI snsTimeLineUI = this.f160389d;
        snsTimeLineUI.setMMNormalView();
        Boolean bool = SnsTimeLineUI.f157678r2;
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.w7();
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.p7();
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.setMMTitle(snsTimeLineUI.getString(R.string.jg9));
        SnsMethodCalculate.markStartTimeMs("access$2702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.X1 = 0L;
        SnsMethodCalculate.markEndTimeMs("access$2702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        int firstVisiblePosition = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition();
        SnsMethodCalculate.markStartTimeMs("access$2802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.Z1 = firstVisiblePosition;
        SnsMethodCalculate.markEndTimeMs("access$2802", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$32");
    }
}
