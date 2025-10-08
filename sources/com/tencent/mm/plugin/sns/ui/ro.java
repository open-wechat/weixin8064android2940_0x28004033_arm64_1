package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ro implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f160474d;

    public ro(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f160474d = snsStrangerCommentDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$8");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f160474d;
        int bottom = SnsStrangerCommentDetailUI.K6(snsStrangerCommentDetailUI).getBottom();
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        snsStrangerCommentDetailUI.f157650u = bottom;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$8");
    }
}
