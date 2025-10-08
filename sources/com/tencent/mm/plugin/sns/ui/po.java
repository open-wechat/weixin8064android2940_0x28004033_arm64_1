package com.tencent.mm.plugin.sns.ui;

import android.widget.ListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class po implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStrangerCommentDetailUI f160241d;

    public po(SnsStrangerCommentDetailUI snsStrangerCommentDetailUI) {
        this.f160241d = snsStrangerCommentDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$6");
        SnsStrangerCommentDetailUI snsStrangerCommentDetailUI = this.f160241d;
        ListView listViewK6 = SnsStrangerCommentDetailUI.K6(snsStrangerCommentDetailUI);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        wo woVar = snsStrangerCommentDetailUI.f157647r;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI");
        listViewK6.setSelection(woVar.getCount() - 1);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsStrangerCommentDetailUI$6");
    }
}
