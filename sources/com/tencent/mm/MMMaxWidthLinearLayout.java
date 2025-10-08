package com.tencent.mm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import is4.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/MMMaxWidthLinearLayout;", "Landroid/widget/LinearLayout;", "", "maxWeightDp", "Loh5/f0;", "setMaxWidthDp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MMMaxWidthLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public float f34557d;

    public MMMaxWidthLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        float f16 = this.f34557d;
        if (f16 < 0.0f) {
            super.onMeasure(i16, i17);
            return;
        }
        int i18 = (int) f16;
        if (View.MeasureSpec.getMode(i16) == 0) {
            i16 = View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE);
        } else if (View.MeasureSpec.getSize(i16) > i18) {
            i16 = View.MeasureSpec.getMode(i16) == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(i18, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
    }

    public final void setMaxWidthDp(float f16) {
        this.f34557d = (f16 > (-1.0f) ? 1 : (f16 == (-1.0f) ? 0 : -1)) == 0 ? -1.0f : a.a(getContext(), f16);
        invalidate();
    }

    public MMMaxWidthLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f34557d = -1.0f;
    }
}
