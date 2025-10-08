package com.tencent.mm.plugin.sns.ui;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextView;

/* loaded from: classes4.dex */
public class s1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CollapsibleTextView f160535d;

    public s1(CollapsibleTextView collapsibleTextView) {
        this.f160535d = collapsibleTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView$2");
        CollapsibleTextView collapsibleTextView = this.f160535d;
        SnsPostDescPreloadTextView snsPostDescPreloadTextView = collapsibleTextView.f156524f;
        if (snsPostDescPreloadTextView != null && (snsPostDescPreloadTextView.getTag() instanceof fm)) {
            String str = ((fm) collapsibleTextView.f156524f.getTag()).f158576a;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
            String str2 = collapsibleTextView.f156533r;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
            if (str.equals(str2)) {
                collapsibleTextView.f156524f.setMaxLines(6);
                collapsibleTextView.f156526h.setVisibility(0);
                TextView textView = collapsibleTextView.f156526h;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                String str3 = collapsibleTextView.f156528m;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView");
                textView.setText(str3);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView$2");
    }
}
