package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class no implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oo f160037d;

    public no(oo ooVar) {
        this.f160037d = ooVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$5$1");
        oo ooVar = this.f160037d;
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = ooVar.f160146d;
        int i16 = SnsStrangerCommentDetailUI.f157636z;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        wo woVar = snsStrangerCommentDetailUI.f157647r;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        woVar.f();
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI2 = ooVar.f160146d;
        boolean z16 = snsStrangerCommentDetailUI2.f157651v;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
            snsStrangerCommentDetailUI2.f157651v = false;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
            snsStrangerCommentDetailUI2.getClass();
            SnsMethodCalculate.markStartTimeMs("scrollToLast", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
            com.tencent.mm.plugin.sns.model.l4.sd().postDelayed(new po(snsStrangerCommentDetailUI2), 10L);
            SnsMethodCalculate.markEndTimeMs("scrollToLast", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$5$1");
    }
}
