package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatRoomSelectView f130812d;

    public l3(GameChatRoomSelectView gameChatRoomSelectView) {
        this.f130812d = gameChatRoomSelectView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatRoomSelectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m3 m3Var = this.f130812d.f130583e;
        if (m3Var != null) {
            ((com.tencent.mm.plugin.game.chatroom.channel.c) m3Var).f130339a.f130329s.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatRoomSelectView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
