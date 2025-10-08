package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import di5.l;
import kotlin.Metadata;
import sz3.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTextView;", "Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveTouchableTextView;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setCustomText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveTextView extends ImproveTouchableTextView {

    /* renamed from: h */
    public int f159268h;

    /* renamed from: i */
    public int f159269i;

    /* renamed from: m */
    public int f159270m;

    /* renamed from: n */
    public int f159271n;

    public ImproveTextView(Context context) {
        super(context, null, 0, 6, null);
        setOnTouchListener(new w0(getContext()));
    }

    public final void a(CharSequence charSequence, l lVar) {
        SpannableStringBuilder spannableStringBuilder;
        SnsMethodCalculate.markStartTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        if (charSequence == null || charSequence.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
            return;
        }
        int textSize = (int) getTextSize();
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
            spannableStringBuilder.setSpan(new a(textSize), 0, spannableStringBuilder.length(), 33);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.setSpan(new a(textSize), 0, charSequence.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        if (lVar != null) {
            lVar.invoke(spannableStringBuilder);
        }
        setText(spannableStringBuilder);
        SnsMethodCalculate.markEndTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
    }

    public final void setCustomText(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        a(charSequence, null);
        SnsMethodCalculate.markEndTimeMs("setCustomText", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        this.f159270m = i17;
        this.f159271n = i19;
        SnsMethodCalculate.markStartTimeMs("updateFixPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        super.setPadding(i16, this.f159270m - this.f159268h, i18, this.f159271n - this.f159269i);
        SnsMethodCalculate.markEndTimeMs("updateFixPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i16, float f16) {
        SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        super.setTextSize(i16, f16);
        if (my3.a.f307780a.a()) {
            SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int iAbs = Math.abs(fontMetricsInt.top);
        int iAbs2 = Math.abs(fontMetricsInt.ascent);
        int iAbs3 = Math.abs(fontMetricsInt.bottom);
        int iAbs4 = Math.abs(fontMetricsInt.descent);
        if (iAbs > iAbs2) {
            this.f159268h = iAbs - iAbs2;
        }
        if (iAbs3 > iAbs4) {
            this.f159269i = iAbs3 - iAbs4;
        }
        fontMetricsInt.toString();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        SnsMethodCalculate.markStartTimeMs("updateFixPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        super.setPadding(paddingLeft, this.f159270m - this.f159268h, paddingRight, this.f159271n - this.f159269i);
        SnsMethodCalculate.markEndTimeMs("updateFixPadding", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
        SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView");
    }

    public ImproveTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        setOnTouchListener(new w0(getContext()));
    }

    public ImproveTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setOnTouchListener(new w0(getContext()));
    }
}
