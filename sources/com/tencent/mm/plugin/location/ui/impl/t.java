package com.tencent.mm.plugin.location.ui.impl;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f136225d;

    public t(w wVar) {
        this.f136225d = wVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/MMBaseMapUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        w wVar = this.f136225d;
        if (action == 0) {
            wVar.f136241g = motionEvent.getX();
            wVar.f136242h = motionEvent.getY();
            ((w1) wVar).y(v1.COLLAPSED);
        } else if (action == 1 && (Math.abs(motionEvent.getX() - wVar.f136241g) > 10.0f || Math.abs(motionEvent.getY() - wVar.f136242h) > 10.0f)) {
            wVar.m();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/location/ui/impl/MMBaseMapUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
