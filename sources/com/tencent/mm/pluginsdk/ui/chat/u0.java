package com.tencent.mm.pluginsdk.ui.chat;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class u0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180260d;

    public u0(ChatFooter chatFooter) {
        this.f180260d = chatFooter;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ChatFooter chatFooter = this.f180260d;
        j4 j4Var = chatFooter.D2;
        if (j4Var != null) {
            ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) j4Var.a().f315255c.a(hx4.c0.class))).s0(54);
        }
        chatFooter.setToSendTextColor(true);
        v4 v4Var = chatFooter.Q;
        if (v4Var != null) {
            v4Var.i(view, motionEvent);
        }
        chatFooter.getClass();
        chatFooter.postDelayed(new p3(chatFooter, false), 10);
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$19", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
