package com.tencent.mm.ui.bizchat;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186379d;

    public o(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186379d = bizChatConversationFmUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186379d;
            bizChatConversationFmUI.f186318s = rawX;
            bizChatConversationFmUI.f186319t = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/bizchat/BizChatConversationUI$BizChatConversationFmUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
