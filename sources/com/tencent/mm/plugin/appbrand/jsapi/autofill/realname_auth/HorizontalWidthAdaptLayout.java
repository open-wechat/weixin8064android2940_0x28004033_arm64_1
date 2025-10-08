package com.tencent.mm.plugin.appbrand.jsapi.autofill.realname_auth;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/autofill/realname_auth/HorizontalWidthAdaptLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LayoutParams", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class HorizontalWidthAdaptLayout extends ViewGroup {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/autofill/realname_auth/HorizontalWidthAdaptLayout$LayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    public static final class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalWidthAdaptLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    public final void a(ArrayList arrayList, int i16) {
        Iterator it = arrayList.iterator();
        int measuredWidth = 0;
        int i17 = 0;
        while (it.hasNext()) {
            View view = (View) it.next();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.autofill.realname_auth.HorizontalWidthAdaptLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            measuredWidth += view.getMeasuredWidth() + layoutParams2.getMarginStart() + layoutParams2.getMarginEnd();
            int measuredHeight = view.getMeasuredHeight();
            if (i17 < measuredHeight) {
                i17 = measuredHeight;
            }
        }
        int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
        int paddingStart = getPaddingStart();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            View view2 = (View) it5.next();
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            o.e(layoutParams3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.autofill.realname_auth.HorizontalWidthAdaptLayout.LayoutParams");
            LayoutParams layoutParams4 = (LayoutParams) layoutParams3;
            int measuredHeight2 = (i17 - view2.getMeasuredHeight()) / 2;
            int i18 = measuredWidth2 + paddingStart;
            view2.layout(((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + i18, ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + i16 + measuredHeight2, i18 + view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin, view2.getMeasuredHeight() + i16 + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + measuredHeight2);
            paddingStart += view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
        }
    }

    public final int b(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return i16;
            }
        } else if (i16 <= size) {
            return i16;
        }
        return size;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.autofill.realname_auth.HorizontalWidthAdaptLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (paddingStart + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin > getMeasuredWidth()) {
                a(arrayList, paddingTop);
                arrayList.clear();
                paddingTop += measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                paddingStart = getPaddingStart();
            }
            arrayList.add(childAt);
            paddingStart += measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        }
        a(arrayList, paddingTop);
        arrayList.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iB = b(0, i16);
        int childCount = getChildCount();
        int measuredHeight = 0;
        int measuredWidth = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i16, 0, i17, 0);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.autofill.realname_auth.HorizontalWidthAdaptLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                if (i18 == 0) {
                    measuredHeight = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
                if (childAt.getMeasuredWidth() + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin > iB) {
                    measuredHeight += childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    measuredWidth = 0;
                }
                measuredWidth += childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            }
        }
        setMeasuredDimension(b(0, i16), b(measuredHeight + getPaddingTop() + getPaddingBottom(), i17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalWidthAdaptLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
