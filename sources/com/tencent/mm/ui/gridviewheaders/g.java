package com.tencent.mm.ui.gridviewheaders;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public class g extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f195583d;

    /* renamed from: e, reason: collision with root package name */
    public int f195584e;

    /* renamed from: f, reason: collision with root package name */
    public int f195585f;

    /* renamed from: g, reason: collision with root package name */
    public View[] f195586g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f195587h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Context context) {
        super(context);
        this.f195587h = hVar;
    }

    @Override // android.view.View
    public Object getTag() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return null;
        }
        return childAt.getTag();
    }

    public View getView() {
        return getChildAt(0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int i18 = this.f195584e;
        if (i18 == 1 || this.f195587h.f195595m == null) {
            return;
        }
        int i19 = this.f195585f % i18;
        if (i19 == 0 && !this.f195583d) {
            this.f195583d = true;
            for (View view : this.f195586g) {
                view.measure(i16, i17);
            }
            this.f195583d = false;
        }
        int measuredHeight = getMeasuredHeight();
        int iMax = measuredHeight;
        for (View view2 : this.f195586g) {
            if (view2 != null) {
                iMax = Math.max(iMax, view2.getMeasuredHeight());
            }
        }
        if (iMax == measuredHeight) {
            return;
        }
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
    }

    public void setNumColumns(int i16) {
        this.f195584e = i16;
    }

    public void setPosition(int i16) {
        this.f195585f = i16;
    }

    public void setRowSiblings(View[] viewArr) {
        this.f195586g = viewArr;
    }

    @Override // android.view.View
    public void setTag(int i16, Object obj) {
        getChildAt(0).setTag(i16, obj);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        getChildAt(0).setTag(obj);
    }

    @Override // android.view.View
    public Object getTag(int i16) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return null;
        }
        return childAt.getTag(i16);
    }
}
