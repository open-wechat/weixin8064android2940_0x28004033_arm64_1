package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import com.tencent.mm.sdk.platformtools.q3;
import is4.a;
import ke1.g;
import ke1.g0;
import ke1.h;
import ke1.v;

/* loaded from: classes12.dex */
public final class AppBrandMultiOptionsPicker extends FrameLayout implements f {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f86535d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f86536e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f86537f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f86538g;

    /* renamed from: h, reason: collision with root package name */
    public v f86539h;

    /* renamed from: i, reason: collision with root package name */
    public final g0 f86540i;

    public AppBrandMultiOptionsPicker(Context context) throws Resources.NotFoundException {
        super(context);
        this.f86540i = new ke1.f(this);
        Drawable drawable = context.getResources().getDrawable(R.drawable.f37609cv);
        this.f86535d = drawable;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f86536e = linearLayout;
        linearLayout.setPadding(a.b(context, 2), 0, a.b(context, 2), 0);
        linearLayout.setOrientation(0);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1, 17));
        linearLayout.setDividerDrawable(drawable);
        linearLayout.setShowDividers(2);
    }

    private int getPickersCount() {
        LinearLayout linearLayout = this.f86536e;
        if (linearLayout == null) {
            return 0;
        }
        return linearLayout.getChildCount();
    }

    public void a(h[] hVarArr) {
        int length;
        if (hVarArr == null || hVarArr.length <= 0) {
            return;
        }
        int pickersCount = getPickersCount();
        setLayoutFrozen(true);
        int length2 = hVarArr.length;
        g0 g0Var = this.f86540i;
        LinearLayout linearLayout = this.f86536e;
        if (pickersCount < length2) {
            int length3 = hVarArr.length - pickersCount;
            if (length3 > 0) {
                while (length3 > 0) {
                    g gVar = new g(this, getContext());
                    gVar.setOnValueChangedListener(g0Var);
                    gVar.setEllipsizeType("end");
                    gVar.setDividerHeight(a.b(getContext(), 1));
                    gVar.setTag(R.id.f39911ym, Integer.valueOf(linearLayout.getChildCount()));
                    linearLayout.addView(gVar, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    length3--;
                }
            }
        } else if (pickersCount > hVarArr.length && (length = pickersCount - hVarArr.length) > 0) {
            int pickersCount2 = getPickersCount() - 1;
            for (length = pickersCount - hVarArr.length; length > 0; length--) {
                linearLayout.removeViewAt(pickersCount2);
                pickersCount2--;
            }
        }
        for (int i16 = 0; i16 < hVarArr.length; i16++) {
            AppBrandOptionsPickerV2 appBrandOptionsPickerV2B = b(i16);
            h hVar = hVarArr[i16];
            appBrandOptionsPickerV2B.setOptionsArray(hVar.f288797a);
            appBrandOptionsPickerV2B.setValue(hVar.f288798b);
            appBrandOptionsPickerV2B.setOnValueChangedListener(g0Var);
        }
        linearLayout.setWeightSum(getPickersCount());
        setLayoutFrozen(false);
    }

    public final AppBrandOptionsPickerV2 b(int i16) {
        LinearLayout linearLayout;
        if (i16 >= 0 && (linearLayout = this.f86536e) != null) {
            return (AppBrandOptionsPickerV2) linearLayout.getChildAt(i16);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() {
        int pickersCount = getPickersCount();
        if (pickersCount <= 0) {
            return new int[0];
        }
        int[] iArr = new int[pickersCount];
        for (int i16 = 0; i16 < pickersCount; i16++) {
            iArr[i16] = b(i16).getValue();
        }
        return iArr;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onAttach(v vVar) {
        this.f86539h = vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
        this.f86539h = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
        int pickersCount = getPickersCount();
        for (int i16 = 0; i16 < pickersCount; i16++) {
            AppBrandOptionsPickerV2 appBrandOptionsPickerV2B = b(i16);
            if (appBrandOptionsPickerV2B != null) {
                appBrandOptionsPickerV2B.q();
                q3 q3Var = appBrandOptionsPickerV2B.f86586v1;
                if (q3Var != null) {
                    q3Var.sendMessageDelayed(appBrandOptionsPickerV2B.g(1, 0, 0, null), 0L);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f86537f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
        this.f86539h = vVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f86537f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f86537f) {
            this.f86538g = true;
        } else {
            super.requestLayout();
        }
    }

    public void setLayoutFrozen(boolean z16) {
        if (this.f86537f != z16) {
            this.f86537f = z16;
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            } else if (this.f86538g) {
                requestLayout();
            }
        }
    }
}
