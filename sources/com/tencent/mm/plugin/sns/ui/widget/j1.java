package com.tencent.mm.plugin.sns.ui.widget;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentCollapseLayout f161308d;

    public j1(SnsCommentCollapseLayout snsCommentCollapseLayout) {
        this.f161308d = snsCommentCollapseLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout$2");
        int i16 = SnsCommentCollapseLayout.f161011n;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsCommentCollapseLayout snsCommentCollapseLayout = this.f161308d;
        TextView textView = snsCommentCollapseLayout.f161014f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        textView.setVisibility(0);
        SnsComment2LinePreloadTextView snsComment2LinePreloadTextViewB = SnsCommentCollapseLayout.b(snsCommentCollapseLayout);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        snsComment2LinePreloadTextViewB.setLines(snsCommentCollapseLayout.f161018m);
        yg0.a config = SnsCommentCollapseLayout.b(snsCommentCollapseLayout).getConfig();
        int measuredWidth = snsCommentCollapseLayout.getMeasuredWidth();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        TextView textView2 = snsCommentCollapseLayout.f161014f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        int measuredWidth2 = measuredWidth - textView2.getMeasuredWidth();
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        int i17 = snsCommentCollapseLayout.f161017i;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        config.f436575h = measuredWidth2 - i17;
        SnsComment2LinePreloadTextView snsComment2LinePreloadTextViewB2 = SnsCommentCollapseLayout.b(snsCommentCollapseLayout);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        CharSequence charSequence = snsCommentCollapseLayout.f161016h;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        snsComment2LinePreloadTextViewB2.setText(charSequence);
        SnsCommentCollapseLayout.b(snsCommentCollapseLayout).setVisibility(0);
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        SnsCommentPreloadTextView snsCommentPreloadTextView = snsCommentCollapseLayout.f161013e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
        snsCommentPreloadTextView.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout$2");
    }
}
