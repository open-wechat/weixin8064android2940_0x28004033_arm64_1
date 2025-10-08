package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/SnsCommentEditTipsWidget;", "Lcom/tencent/mm/plugin/sns/ui/widget/SnsEditTipsWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsCommentEditTipsWidget extends SnsEditTipsWidget {
    public SnsCommentEditTipsWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget
    public int c() {
        SnsMethodCalculate.markStartTimeMs("maxInputCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        int iL = ho.c.l();
        SnsMethodCalculate.markEndTimeMs("maxInputCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        return iL;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget
    public String d(int i16) {
        SnsMethodCalculate.markStartTimeMs("overCountTips", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        String strValueOf = String.valueOf(i16 * (-1));
        SnsMethodCalculate.markEndTimeMs("overCountTips", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        return strValueOf;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget
    public String e(int i16) {
        SnsMethodCalculate.markStartTimeMs("remainCountTips", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        String strValueOf = String.valueOf(i16);
        SnsMethodCalculate.markEndTimeMs("remainCountTips", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        return strValueOf;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget
    public int f() {
        SnsMethodCalculate.markStartTimeMs("startShowRemainCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        SnsMethodCalculate.markEndTimeMs("startShowRemainCount", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEditTipsWidget");
        return 200;
    }

    public SnsCommentEditTipsWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
