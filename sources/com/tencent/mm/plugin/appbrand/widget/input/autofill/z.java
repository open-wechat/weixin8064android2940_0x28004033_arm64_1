package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class z implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ AutoFillListPopupWindowBase f86099d;

    public z(AutoFillListPopupWindowBase autoFillListPopupWindowBase, t tVar) {
        this.f86099d = autoFillListPopupWindowBase;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        PopupWindow popupWindow;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupTouchInterceptor", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        AutoFillListPopupWindowBase autoFillListPopupWindowBase = this.f86099d;
        if (action == 0 && (popupWindow = autoFillListPopupWindowBase.f86026b) != null && popupWindow.isShowing() && x16 >= 0 && x16 < autoFillListPopupWindowBase.f86026b.getWidth() && y16 >= 0 && y16 < autoFillListPopupWindowBase.f86026b.getHeight()) {
            autoFillListPopupWindowBase.f86042r.postDelayed(autoFillListPopupWindowBase.f86038n, 250L);
        } else if (action == 1) {
            autoFillListPopupWindowBase.f86042r.removeCallbacks(autoFillListPopupWindowBase.f86038n);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/input/autofill/AutoFillListPopupWindowBase$PopupTouchInterceptor", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
