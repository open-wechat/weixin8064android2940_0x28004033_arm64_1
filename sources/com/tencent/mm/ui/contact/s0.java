package com.tencent.mm.ui.contact;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f194222d;

    public s0(ChatroomContactUI chatroomContactUI) {
        this.f194222d = chatroomContactUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        rw4.g gVar;
        rw4.g gVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ChatroomContactUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        ChatroomContactUI chatroomContactUI = this.f194222d;
        if (action == 0) {
            chatroomContactUI.hideVKB();
            chatroomContactUI.f193419r = (int) motionEvent.getRawX();
            chatroomContactUI.f193420s = (int) motionEvent.getRawY();
        }
        r0 r0Var = chatroomContactUI.f193415n;
        if (r0Var != null && (gVar2 = r0Var.f194201q) != null) {
            gVar2.c(motionEvent);
        }
        w45.u uVar = chatroomContactUI.f193416o;
        if (uVar != null && (gVar = uVar.f388962z) != null) {
            gVar.c(motionEvent);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/ChatroomContactUI$10", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
