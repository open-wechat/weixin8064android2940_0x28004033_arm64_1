package com.tencent.mm.ui.conversation;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e8 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f194762d;

    public e8(NewBizConversationUI newBizConversationUI) {
        this.f194762d = newBizConversationUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/NewBizConversationUI$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            NewBizConversationUI newBizConversationUI = this.f194762d;
            newBizConversationUI.f194462r = rawX;
            newBizConversationUI.f194463s = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/NewBizConversationUI$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
