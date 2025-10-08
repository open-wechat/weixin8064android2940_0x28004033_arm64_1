package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.p61;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderInteractionLabelGroupView;", "Landroid/widget/LinearLayout;", "", "e", "Z", "getShrinkable", "()Z", "setShrinkable", "(Z)V", "shrinkable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderInteractionLabelGroupView extends LinearLayout {

    /* renamed from: d */
    public final ArrayList f123375d;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean shrinkable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderInteractionLabelGroupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a(List interactionLabels) {
        String string;
        kotlin.jvm.internal.o.g(interactionLabels, "interactionLabels");
        ArrayList arrayList = this.f123375d;
        while (interactionLabels.size() != arrayList.size()) {
            if (arrayList.size() > interactionLabels.size()) {
                View view = (TextView) ph5.h0.D(arrayList);
                if (view == null) {
                    break;
                } else {
                    removeView(view);
                }
            } else {
                TextView textView = new TextView(getContext());
                textView.setTextAppearance(R.style.xv);
                textView.setSingleLine(true);
                addView(textView);
                arrayList.add(textView);
            }
        }
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            TextView textView2 = (TextView) next;
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMarginStart(i16 == 0 ? 0 : getContext().getResources().getDimensionPixelSize(R.dimen.bl));
                textView2.setLayoutParams(layoutParams2);
            }
            p61 p61Var = (p61) ph5.n0.Y(interactionLabels, i16);
            if (p61Var == null || (string = p61Var.getString(0)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderInteractionLabelGroupView", "can not get valid label with index:" + i16, null);
            } else {
                bv4.m mVarC = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                SpannableString spannableStringU5 = pp2.w5.u5((pp2.w5) mVarC, string, (int) textView2.getTextSize(), false, null, 0, null, 60, null);
                textView2.setText(spannableStringU5);
                textView2.setVisibility(0);
                Object[] spans = spannableStringU5.getSpans(0, spannableStringU5.length(), Object.class);
                kotlin.jvm.internal.o.f(spans, "getSpans(...)");
                Object obj = spans.length == 0 ? null : spans[spans.length - 1];
                textView2.setEllipsize(obj != null && (obj instanceof ImageSpan) ? TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.END);
            }
            i16 = i17;
        }
        requestLayout();
    }

    public final boolean getShrinkable() {
        return this.shrinkable;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMeasureText;
        ArrayList<TextView> arrayList = this.f123375d;
        Iterator it = arrayList.iterator();
        while (true) {
            iMeasureText = 0;
            if (!it.hasNext()) {
                break;
            }
            TextView textView = (TextView) it.next();
            textView.setVisibility(0);
            if (this.shrinkable) {
                iMeasureText = (int) textView.getPaint().measureText(textView.getText().toString());
            }
            textView.setMinWidth(iMeasureText);
        }
        super.onMeasure(i16, i17);
        for (TextView textView2 : arrayList) {
            int iMeasureText2 = (int) textView2.getPaint().measureText(j42.q0.e(textView2.getText().toString(), 2));
            textView2.getMeasuredWidth();
            if (textView2.getMeasuredWidth() < iMeasureText2) {
                textView2.setVisibility(8);
                iMeasureText = 1;
            }
        }
        if (iMeasureText != 0) {
            super.onMeasure(i16, i17);
        }
    }

    public final void setShrinkable(boolean z16) {
        this.shrinkable = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderInteractionLabelGroupView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123375d = new ArrayList();
        this.shrinkable = true;
        setOrientation(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225567e, 0, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.shrinkable = typedArrayObtainStyledAttributes.getBoolean(0, true);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
