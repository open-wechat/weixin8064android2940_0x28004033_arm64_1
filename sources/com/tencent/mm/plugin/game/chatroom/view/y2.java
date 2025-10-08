package com.tencent.mm.plugin.game.chatroom.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y2 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f130954d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f130955e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GameChatListView f130956f;

    public y2(GameChatListView gameChatListView) {
        this.f130956f = gameChatListView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        long j16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatListView$9", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            GameChatListView gameChatListView = this.f130956f;
            if (gameChatListView.f130573u2 != null) {
                if (gameChatListView.f130575w2 && this.f130955e == gameChatListView.Y1.getItemCount() - 1) {
                    j3 j3Var = gameChatListView.f130573u2;
                    i3 i3Var = gameChatListView.Y1;
                    GameChatListView gameChatListView2 = ((r2) j3Var).f130872a;
                    gameChatListView2.f130575w2 = false;
                    if (i3Var.f130760e.size() > 0) {
                        j16 = ((ChatroomMsgPack) i3Var.f130760e.get(r4.size() - 1)).seq;
                    } else {
                        j16 = 0;
                    }
                    long j17 = j16;
                    com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatListView", "onBottomLoadMore, bottomSeq:%d", Long.valueOf(j17));
                    rg0.j1.d().g(new eu2.e(gameChatListView2.f130557e2, j17, 0L, 2, 0L, gameChatListView2.f130558f2));
                }
                boolean z16 = gameChatListView.f130558f2 == 1;
                if (gameChatListView.f130574v2) {
                    if (this.f130954d < (z16 ? 1 : 50)) {
                        ((r2) gameChatListView.f130573u2).a(gameChatListView.Y1);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$9", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatListView$9", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f130954d = linearLayoutManager.w();
        this.f130955e = linearLayoutManager.y();
        int childCount = linearLayoutManager.getChildCount();
        int itemCount = linearLayoutManager.getItemCount();
        int i18 = childCount + this.f130954d;
        GameChatListView gameChatListView = this.f130956f;
        if (i18 >= itemCount) {
            gameChatListView.f130564l2 = true;
            gameChatListView.Y1.x(1, false, true);
        } else {
            gameChatListView.f130564l2 = false;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView$9", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
