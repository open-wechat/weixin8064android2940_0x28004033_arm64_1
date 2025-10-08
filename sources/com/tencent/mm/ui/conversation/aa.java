package com.tencent.mm.ui.conversation;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class aa implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f194539d;

    public aa(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f194539d = openImKefuServiceConversationFmUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initData$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            int rawX = (int) event.getRawX();
            OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f194539d;
            openImKefuServiceConversationFmUI.f194487o = rawX;
            openImKefuServiceConversationFmUI.f194488p = (int) event.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initData$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
