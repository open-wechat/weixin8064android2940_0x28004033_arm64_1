package com.tencent.mm.ui.conversation;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g7 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f194815d;

    public g7(MainUI mainUI) {
        this.f194815d = mainUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/MainUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            MainUI mainUI = this.f194815d;
            mainUI.hideVKB();
            mainUI.B[0] = (int) motionEvent.getRawX();
            mainUI.B[1] = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/MainUI$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
