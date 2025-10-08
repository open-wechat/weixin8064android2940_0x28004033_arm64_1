package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsPostDescPreloadTextView f161075d;

    public a3(SnsPostDescPreloadTextView snsPostDescPreloadTextView) {
        this.f161075d = snsPostDescPreloadTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView$CheckForLongPress");
        int i16 = SnsPostDescPreloadTextView.f161046r;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        this.f161075d.f161049h = true;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView$CheckForLongPress");
    }
}
