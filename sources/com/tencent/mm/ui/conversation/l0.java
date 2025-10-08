package com.tencent.mm.ui.conversation;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI f194918d;

    public l0(ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI) {
        this.f194918d = convBoxServiceConversationFmUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = this.f194918d;
            convBoxServiceConversationFmUI.hideVKB();
            convBoxServiceConversationFmUI.x_down = (int) motionEvent.getRawX();
            convBoxServiceConversationFmUI.y_down = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
