package com.tencent.mm.ui.contact;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194148d;

    public p4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194148d = mMBaseSelectContactUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/MMBaseSelectContactUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMBaseSelectContactUI mMBaseSelectContactUI = this.f194148d;
        mMBaseSelectContactUI.j7();
        mMBaseSelectContactUI.P6();
        mMBaseSelectContactUI.O6();
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/MMBaseSelectContactUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
