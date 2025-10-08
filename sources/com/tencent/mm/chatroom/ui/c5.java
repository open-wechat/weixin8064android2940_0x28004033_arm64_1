package com.tencent.mm.chatroom.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ d5 f61166d;

    public c5(d5 d5Var) {
        this.f61166d = d5Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            Float fValueOf = Float.valueOf(event.getRawX());
            d5 d5Var = this.f61166d;
            d5Var.f61194f = fValueOf;
            d5Var.f61195g = Float.valueOf(event.getRawY());
        }
        ie0.a.i(false, this, "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
