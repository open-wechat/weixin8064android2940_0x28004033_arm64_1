package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gs implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158655d;

    public gs(SnsTimeLineUI snsTimeLineUI) {
        this.f158655d = snsTimeLineUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$68");
        SnsTimeLineUI snsTimeLineUI = this.f158655d;
        SnsTimeLineUI.k7(snsTimeLineUI).a(10);
        SnsTimeLineUI.l7(snsTimeLineUI, SnsTimeLineUI.k7(snsTimeLineUI));
        if (SnsTimeLineUI.m7(snsTimeLineUI) != 0) {
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.O(1, snsTimeLineUI.getString(R.string.btf), 10, SnsTimeLineUI.n7(snsTimeLineUI), SnsTimeLineUI.m7(snsTimeLineUI), SnsTimeLineUI.o7());
            SnsMethodCalculate.markStartTimeMs("access$6102", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.f157699o2 = 0L;
            SnsMethodCalculate.markEndTimeMs("access$6102", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.A7(0);
        SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$68");
    }
}
