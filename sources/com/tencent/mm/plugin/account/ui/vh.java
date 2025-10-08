package com.tencent.mm.plugin.account.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class vh implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69904d;

    public vh(SimpleLoginUI simpleLoginUI) {
        this.f69904d = simpleLoginUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/SimpleLoginUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SimpleLoginUI simpleLoginUI = this.f69904d;
        simpleLoginUI.f69355i.setFocusableInTouchMode(true);
        simpleLoginUI.f69354h.setFocusableInTouchMode(false);
        boolean zOnTouch = simpleLoginUI.f69355i.getDefaultOnTouchListener().onTouch(view, motionEvent);
        ie0.a.i(zOnTouch, this, "com/tencent/mm/plugin/account/ui/SimpleLoginUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }
}
