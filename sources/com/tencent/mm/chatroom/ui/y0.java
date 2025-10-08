package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class y0 implements View.OnClickListener {
    public y0(ChatroomInfoUI chatroomInfoUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ChatroomInfoUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ChatroomInfoUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
