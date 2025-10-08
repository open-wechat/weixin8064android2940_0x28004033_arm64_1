package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0018J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/ReboundChildLinearLayout;", "Landroid/widget/LinearLayout;", "", "orientation", "Loh5/f0;", "setOrientation", "e", "I", "getReboundChildId", "()I", "setReboundChildId", "(I)V", "reboundChildId", "f", "getSubOrientation", "setSubOrientation", "subOrientation", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "finder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ReboundChildLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f123741d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int reboundChildId;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int subOrientation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReboundChildLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123741d = "Finder.ReboundChildLinearLayout";
        this.reboundChildId = -1;
        a(attrs, 0);
    }

    public final void a(AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, sc0.a.f354662b, i16, 0);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.reboundChildId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        com.tencent.mm.sdk.platformtools.m2.j(this.f123741d, "[initAttribute],reboundId:" + this.reboundChildId, null);
    }

    public final int getReboundChildId() {
        return this.reboundChildId;
    }

    public final int getSubOrientation() {
        return this.subOrientation;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.reboundChildId == -1) {
            return;
        }
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt != null && childAt.getId() == this.reboundChildId) {
                int i19 = this.subOrientation;
                String str = this.f123741d;
                if (i19 == 1) {
                    kotlin.jvm.internal.o.d(childAt);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    if (layoutParams2.height != 0 || layoutParams2.weight <= 0.0f) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "tryToReboundChildVertical " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",height:" + layoutParams2.height + ",weight:" + layoutParams2.weight + '!', null);
                        return;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e(str, "tryToReboundChildVertical " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",oldReboundChildMeasureHeight:" + measuredHeight + ",measuredHeight:" + getMeasuredHeight() + '!', null);
                        return;
                    }
                    layoutParams2.height = -2;
                    measureChildWithMargins(childAt, i16, 0, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824), 0);
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    layoutParams2.height = 0;
                    com.tencent.mm.sdk.platformtools.m2.j(str, "tryToReboundChildVertical " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",oldReboundChildMeasureHeight:" + measuredHeight + ",measuredHeight:" + getMeasuredHeight() + ",newReboundChildMeasureHeight:" + measuredHeight2 + '!', null);
                    if (measuredHeight2 <= 0 || measuredHeight2 <= measuredHeight) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                    return;
                }
                kotlin.jvm.internal.o.d(childAt);
                ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                if (layoutParams4.width != 0 || layoutParams4.weight <= 0.0f) {
                    com.tencent.mm.sdk.platformtools.m2.e(str, "tryToReboundChildHorizontal " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",width:" + layoutParams4.width + ",weight:" + layoutParams4.weight + '!', null);
                    return;
                }
                int measuredWidth = childAt.getMeasuredWidth();
                if (measuredWidth <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(str, "tryToReboundChildHorizontal " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",oldReboundChildMeasureWidth:" + measuredWidth + ",measuredWidth:" + getMeasuredWidth() + '!', null);
                    return;
                }
                layoutParams4.width = -2;
                measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), 0, i17, 0);
                int measuredWidth2 = childAt.getMeasuredWidth();
                layoutParams4.width = 0;
                com.tencent.mm.sdk.platformtools.m2.j(str, "tryToReboundChildHorizontal " + childAt.getContext().getResources().getResourceEntryName(childAt.getId()) + ",oldReboundChildMeasureWidth:" + measuredWidth + ",measuredWidth:" + getMeasuredWidth() + ",newReboundChildMeasureWidth:" + measuredWidth2 + '!', null);
                if (measuredWidth2 <= 0 || measuredWidth2 <= measuredWidth) {
                    return;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                return;
            }
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i16) {
        super.setOrientation(i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f123741d, "[setOrientation],orientation:" + i16, null);
        this.subOrientation = i16;
    }

    public final void setReboundChildId(int i16) {
        this.reboundChildId = i16;
    }

    public final void setSubOrientation(int i16) {
        this.subOrientation = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReboundChildLinearLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f123741d = "Finder.ReboundChildLinearLayout";
        this.reboundChildId = -1;
        a(attrs, i16);
    }
}
