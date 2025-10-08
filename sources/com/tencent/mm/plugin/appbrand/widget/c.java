package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c extends q {

    /* renamed from: n, reason: collision with root package name */
    public Integer f85805n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f85806o;

    /* renamed from: p, reason: collision with root package name */
    public Float f85807p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f85808q;

    /* renamed from: r, reason: collision with root package name */
    public WxaWindowLayoutParams f85809r;

    public c(Context context) {
        super(context);
        this.f85809r = new WxaWindowLayoutParams(-1, -1);
        m2.j("Luggage.WXA.AppBrandCenterInsideRuntimeFrameLayout", "AppBrandCenterInsideRuntimeFrameLayout: create", null);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        b(view);
    }

    public final void b(View view) {
        if (this.f85807p != null && Math.abs(view.getScaleX() - this.f85807p.floatValue()) >= 0.01f) {
            view.setScaleX(this.f85807p.floatValue());
            view.setScaleY(this.f85807p.floatValue());
        }
    }

    public ViewGroup.LayoutParams getWxaLayoutParams() {
        return this.f85809r;
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i16, int i17, int i18, int i19) {
        Integer num;
        if (this.f85806o != null && (num = this.f85805n) != null) {
            if (num.intValue() > 0) {
                i16 = View.MeasureSpec.makeMeasureSpec(this.f85805n.intValue(), 1073741824);
            }
            if (this.f85806o.intValue() > 0) {
                i18 = View.MeasureSpec.makeMeasureSpec(this.f85806o.intValue(), 1073741824);
            }
        }
        super.measureChildWithMargins(view, i16, i17, i18, i19);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.q, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int iIntValue;
        int iIntValue2;
        int i26;
        int i27;
        int i28;
        int i29;
        Integer num = this.f85805n;
        if (num == null && this.f85806o == null) {
            super.onLayout(z16, i16, i17, i18, i19);
            return;
        }
        if (num == null || this.f85806o == null) {
            iIntValue = 0;
            iIntValue2 = 0;
        } else {
            iIntValue2 = ((i18 - i16) / 2) - (num.intValue() / 2);
            iIntValue = ((i19 - i17) / 2) - (this.f85806o.intValue() / 2);
        }
        Integer num2 = this.f85808q;
        int iIntValue3 = num2 == null ? 17 : num2.intValue();
        int childCount = getChildCount();
        for (int i36 = 0; i36 < childCount; i36++) {
            View childAt = getChildAt(i36);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (iIntValue3 == 17) {
                    int i37 = i16 + iIntValue2;
                    int i38 = i17 + iIntValue;
                    i26 = measuredWidth + i37;
                    i27 = measuredHeight + i38;
                    i28 = i38;
                    i29 = i37;
                } else if (iIntValue3 != 80) {
                    i26 = i16 + measuredWidth;
                    m2.s("Luggage.WXA.AppBrandCenterInsideRuntimeFrameLayout", "onLayout: unhandled gravity[%d], good luck~", Integer.valueOf(iIntValue3));
                    i29 = i16;
                    i27 = i17 + measuredHeight;
                    i28 = i17;
                } else {
                    i26 = i16 + measuredWidth;
                    i28 = i19 - measuredHeight;
                    i29 = i16;
                    i27 = i19;
                }
                childAt.layout(i29, i28, i26, i27);
            }
        }
    }

    public void setWxaLayoutParams(WxaWindowLayoutParams wxaWindowLayoutParams) {
        this.f85809r = wxaWindowLayoutParams;
        this.f85805n = Integer.valueOf(((FrameLayout.LayoutParams) wxaWindowLayoutParams).width);
        this.f85806o = Integer.valueOf(((FrameLayout.LayoutParams) wxaWindowLayoutParams).height);
        this.f85807p = Float.valueOf(wxaWindowLayoutParams.f82474a);
        this.f85808q = Integer.valueOf(((FrameLayout.LayoutParams) wxaWindowLayoutParams).gravity);
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            b(getChildAt(i16));
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        super.addView(view, i16);
        b(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, int i17) {
        super.addView(view, i16, i17);
        b(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        b(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i16, layoutParams);
        b(view);
    }
}
