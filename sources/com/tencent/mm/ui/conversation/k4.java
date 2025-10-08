package com.tencent.mm.ui.conversation;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class k4 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Point f194898d;

    public k4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI, Point point) {
        this.f194898d = point;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            Point point = this.f194898d;
            point.x = rawX;
            point.y = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/conversation/EnterpriseConversationUI$EnterpriseConversationFmUI$12", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
