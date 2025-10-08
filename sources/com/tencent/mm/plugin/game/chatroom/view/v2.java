package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130918d;

    public v2(GameChatListView gameChatListView) {
        this.f130918d = gameChatListView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatListView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameChatListView gameChatListView = this.f130918d;
        View view2 = gameChatListView.f130570r2;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (gameChatListView.f130570r2.getTag() instanceof Long) {
            long jLongValue = ((Long) gameChatListView.f130570r2.getTag()).longValue();
            com.tencent.mm.game.report.g.f64197a.g(2L, 2L, gameChatListView.f130554b2, gameChatListView.f130553a2, jLongValue, "", 0L, gameChatListView.f130558f2);
            gameChatListView.p1(jLongValue, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
