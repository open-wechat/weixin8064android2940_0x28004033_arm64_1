package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomPanelController f130813d;

    public m0(ChatRoomPanelController chatRoomPanelController) {
        this.f130813d = chatRoomPanelController;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomPanelController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatRoomPanelController chatRoomPanelController = this.f130813d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = chatRoomPanelController.f130512f;
        if (o3Var != null) {
            o3Var.z();
        }
        chatRoomPanelController.f130512f = null;
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomPanelController$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
