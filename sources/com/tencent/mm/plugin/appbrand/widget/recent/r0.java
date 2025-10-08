package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.m7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class r0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandTaskContainer f86766d;

    public r0(AppBrandTaskContainer appBrandTaskContainer) {
        this.f86766d = appBrandTaskContainer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskContainer$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        float rawX = motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        AppBrandTaskContainer appBrandTaskContainer = this.f86766d;
        if (!appBrandTaskContainer.f86636m.contains((int) rawX, rawY)) {
            float rawX2 = motionEvent.getRawX();
            int rawY2 = (int) motionEvent.getRawY();
            if (!appBrandTaskContainer.f86637n.contains((int) rawX2, rawY2) && appBrandTaskContainer.getTaskViewListener() != null) {
                m7 m7Var = (m7) appBrandTaskContainer.getTaskViewListener();
                m7Var.getClass();
                m2.j("MicroMsg.AppBrandPageViewWC", "onClickClose", null);
                h7 h7Var = m7Var.f81778c;
                h7Var.L1 = 3;
                h7Var.K1 = false;
                h7Var.J1.a();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskContainer$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
