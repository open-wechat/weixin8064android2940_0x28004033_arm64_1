package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class u2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130900d;

    public u2(GameChatListView gameChatListView) {
        this.f130900d = gameChatListView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "click new msg tag, cache list size:%d", Integer.valueOf(this.f130900d.f130577y2.size()));
        View view2 = this.f130900d.f130567o2;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f130900d.f130567o2.getTag() != null) {
            String str = this.f130900d.f130567o2.getTag() instanceof String ? (String) this.f130900d.f130567o2.getTag() : "";
            this.f130900d.f130567o2.setTag(null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            t2 t2Var = new t2(this, str);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(t2Var, 200L, false);
        } else {
            GameChatListView gameChatListView = this.f130900d;
            if (!(gameChatListView.f130558f2 == 0)) {
                ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
                chatRoomLocateInfoEvent.f51385g.f212546a = 0;
                chatRoomLocateInfoEvent.e();
                com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                GameChatListView gameChatListView2 = this.f130900d;
                fVar.g(14L, 2L, gameChatListView2.f130554b2, gameChatListView2.f130553a2, 0L, "", 0L, gameChatListView2.f130558f2);
            } else if (gameChatListView.f130577y2.size() > 0) {
                GameChatListView gameChatListView3 = this.f130900d;
                gameChatListView3.m1(gameChatListView3.f130577y2, 7, null);
            } else {
                GameChatListView gameChatListView4 = this.f130900d;
                int itemCount = gameChatListView4.Y1.getItemCount() - 1;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(itemCount));
                Collections.reverse(arrayList3);
                ie0.a.d(gameChatListView4, arrayList3.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
                gameChatListView4.Z0(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(gameChatListView4, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
