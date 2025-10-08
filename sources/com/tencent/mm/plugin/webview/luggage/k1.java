package com.tencent.mm.plugin.webview.luggage;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f172514d;

    public k1(e0 e0Var) {
        this.f172514d = e0Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageMMWebPage$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        e0 e0Var = this.f172514d;
        if (e0Var.f172159v.isShown()) {
            e0Var.f172159v.a();
        }
        if (motionEvent.getAction() == 0) {
            e0Var.f172162x0 = (int) motionEvent.getRawX();
            e0Var.f172164y0 = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/luggage/LuggageMMWebPage$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
