package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ke1.i;
import ke1.j;
import ke1.v;
import xy0.e;

/* loaded from: classes14.dex */
public final class AppBrandMultiOptionsPickerV2 extends LinearLayout implements f {

    /* renamed from: d */
    public final List f86541d;

    /* renamed from: e */
    public boolean f86542e;

    /* renamed from: f */
    public boolean f86543f;

    /* renamed from: g */
    public v f86544g;

    public AppBrandMultiOptionsPickerV2(Context context) {
        super(context);
        setOrientation(0);
        this.f86541d = new ArrayList();
    }

    private int getPickersCount() {
        return getChildCount();
    }

    public void a(j[] jVarArr) throws Resources.NotFoundException {
        int length;
        if (jVarArr == null || jVarArr.length <= 0) {
            return;
        }
        int pickersCount = getPickersCount();
        setLayoutFrozen(true);
        if (pickersCount < jVarArr.length) {
            int length2 = jVarArr.length - pickersCount;
            if (length2 > 0) {
                for (int i16 = 0; i16 < length2; i16++) {
                    int i17 = jVarArr[i16].f288802b;
                    AppBrandOptionsPickerV3 appBrandOptionsPickerV3 = new AppBrandOptionsPickerV3(getContext());
                    appBrandOptionsPickerV3.f86553h = i17;
                    appBrandOptionsPickerV3.b();
                    float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.pc);
                    e eVar = appBrandOptionsPickerV3.f86550e;
                    eVar.f428315p.f428324b.setDividerHeight(dimensionPixelSize);
                    getContext().getResources().getDimensionPixelSize(R.dimen.a7c);
                    eVar.f428315p.getClass();
                    ((ArrayList) this.f86541d).add(appBrandOptionsPickerV3);
                    addView(appBrandOptionsPickerV3.getView(), new LinearLayout.LayoutParams(-1, -2, 1.0f));
                }
                b();
            }
        } else if (pickersCount > jVarArr.length && (length = pickersCount - jVarArr.length) > 0) {
            int pickersCount2 = getPickersCount() - 1;
            for (length = pickersCount - jVarArr.length; length > 0; length--) {
                removeViewAt(pickersCount2);
                pickersCount2--;
            }
            b();
        }
        for (int i18 = 0; i18 < jVarArr.length; i18++) {
            AppBrandOptionsPickerV3 appBrandOptionsPickerV3C = c(i18);
            j jVar = jVarArr[i18];
            String[] strArr = jVar.f288801a;
            appBrandOptionsPickerV3C.f86549d = strArr;
            appBrandOptionsPickerV3C.f86550e.f(Arrays.asList(strArr));
            appBrandOptionsPickerV3C.f86553h = jVar.f288802b;
            i iVar = new i(this, i18);
            e eVar2 = appBrandOptionsPickerV3C.f86550e;
            eVar2.f428309g.f387157d = iVar;
            eVar2.f428315p.f428326d = iVar;
        }
        setWeightSum(getPickersCount());
        setLayoutFrozen(false);
    }

    public final void b() {
        List list = this.f86541d;
        if (((ArrayList) list).size() == 1) {
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(0)).getView().setPadding(0, getContext().getResources().getDimensionPixelSize(R.dimen.cn), 0, getContext().getResources().getDimensionPixelSize(R.dimen.cn));
            return;
        }
        if (((ArrayList) list).size() == 2) {
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(0)).getView().setPadding(0, getContext().getResources().getDimensionPixelSize(R.dimen.cn), getContext().getResources().getDimensionPixelSize(R.dimen.cn), getContext().getResources().getDimensionPixelSize(R.dimen.cn));
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(1)).getView().setPadding(getContext().getResources().getDimensionPixelSize(R.dimen.cn), getContext().getResources().getDimensionPixelSize(R.dimen.cn), 0, getContext().getResources().getDimensionPixelSize(R.dimen.cn));
        } else if (((ArrayList) list).size() == 3) {
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(0)).getView().setPadding(0, getContext().getResources().getDimensionPixelSize(R.dimen.cn), getContext().getResources().getDimensionPixelSize(R.dimen.bl), getContext().getResources().getDimensionPixelSize(R.dimen.cn));
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(1)).getView().setPadding(getContext().getResources().getDimensionPixelSize(R.dimen.bl), getContext().getResources().getDimensionPixelSize(R.dimen.cn), getContext().getResources().getDimensionPixelSize(R.dimen.bl), getContext().getResources().getDimensionPixelSize(R.dimen.cn));
            ((AppBrandOptionsPickerV3) ((ArrayList) list).get(2)).getView().setPadding(getContext().getResources().getDimensionPixelSize(R.dimen.bl), getContext().getResources().getDimensionPixelSize(R.dimen.cn), 0, getContext().getResources().getDimensionPixelSize(R.dimen.cn));
        }
    }

    public final AppBrandOptionsPickerV3 c(int i16) {
        if (i16 < 0) {
            return null;
        }
        return (AppBrandOptionsPickerV3) ((ArrayList) this.f86541d).get(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() {
        int pickersCount = getPickersCount();
        if (pickersCount <= 0) {
            return new int[0];
        }
        int[] iArr = new int[pickersCount];
        for (int i16 = 0; i16 < pickersCount; i16++) {
            AppBrandOptionsPickerV3 appBrandOptionsPickerV3C = c(i16);
            appBrandOptionsPickerV3C.f86550e.e();
            iArr[i16] = appBrandOptionsPickerV3C.f86552g;
        }
        return iArr;
    }

    public void d(int i16, j jVar) {
        if (i16 >= 0 && i16 < getPickersCount() && jVar != null) {
            setLayoutFrozen(true);
            AppBrandOptionsPickerV3 appBrandOptionsPickerV3C = c(i16);
            String[] strArr = jVar.f288801a;
            appBrandOptionsPickerV3C.f86549d = strArr;
            appBrandOptionsPickerV3C.f86550e.f(Arrays.asList(strArr));
            if (!x8.N0(strArr)) {
                c(i16).f86550e.d().setCurrentItem(jVar.f288802b);
            }
            setLayoutFrozen(false);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onAttach(v vVar) {
        this.f86544g = vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
        this.f86544g = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f86542e) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
        this.f86544g = vVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f86542e) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f86542e) {
            this.f86543f = true;
        } else {
            super.requestLayout();
        }
    }

    public void setLayoutFrozen(boolean z16) {
        if (this.f86542e != z16) {
            this.f86542e = z16;
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            } else if (this.f86543f) {
                requestLayout();
            }
        }
    }
}
