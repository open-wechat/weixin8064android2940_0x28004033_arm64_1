package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/widget/CheckBoxTextLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class CheckBoxTextLayout extends RelativeLayout {
    public CheckBoxTextLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        View childAt = getChildAt(0);
        o.e(childAt, "null cannot be cast to non-null type android.view.View");
        View childAt2 = getChildAt(1);
        o.e(childAt2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt2;
        TextPaint paint = textView.getPaint();
        o.f(paint, "getPaint(...)");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        o.f(fontMetrics, "getFontMetrics(...)");
        int iAbs = ((int) ((Math.abs(fontMetrics.ascent - fontMetrics.descent) - childAt.getMeasuredHeight()) / 2)) + ((int) (fontMetrics.ascent - fontMetrics.top));
        if (iAbs > 0) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2.topMargin != iAbs) {
                layoutParams2.topMargin = iAbs;
                childAt.setLayoutParams(layoutParams2);
            }
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            if (layoutParams4.topMargin != 0) {
                layoutParams4.topMargin = 0;
                textView.setLayoutParams(layoutParams4);
            }
        } else {
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
            int i18 = -iAbs;
            if (layoutParams6.topMargin != i18) {
                layoutParams6.topMargin = i18;
                textView.setLayoutParams(layoutParams6);
            }
            ViewGroup.LayoutParams layoutParams7 = childAt.getLayoutParams();
            o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
            if (layoutParams8.topMargin != 0) {
                layoutParams8.topMargin = 0;
                childAt.setLayoutParams(layoutParams8);
            }
        }
        super.onMeasure(i16, i17);
    }

    public CheckBoxTextLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
