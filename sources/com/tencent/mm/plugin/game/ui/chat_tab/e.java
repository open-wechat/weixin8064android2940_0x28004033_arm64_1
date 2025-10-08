package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public class e implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatRoomTabUI f132822a;

    public e(ChatRoomTabUI chatRoomTabUI) {
        this.f132822a = chatRoomTabUI;
    }

    @Override // com.tencent.mm.plugin.game.ui.chat_tab.r1
    public void a(int i16) {
        GameMsgNoticeFragment gameMsgNoticeFragment;
        ChatRoomTabUI chatRoomTabUI = this.f132822a;
        if (chatRoomTabUI.f132662p == null || (gameMsgNoticeFragment = chatRoomTabUI.f132663q) == null || !gameMsgNoticeFragment.isAdded() || !chatRoomTabUI.f132662p.isAdded()) {
            return;
        }
        GameRoomListFragment gameRoomListFragment = chatRoomTabUI.f132662p;
        xu2.c cVar = gameRoomListFragment.f132706f;
        kotlin.jvm.internal.o.d(cVar);
        ViewGroup.LayoutParams layoutParams = cVar.f427683b.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i16;
        }
        xu2.c cVar2 = gameRoomListFragment.f132706f;
        kotlin.jvm.internal.o.d(cVar2);
        cVar2.f427683b.setLayoutParams(layoutParams);
        GameMsgNoticeFragment gameMsgNoticeFragment2 = chatRoomTabUI.f132663q;
        xu2.a aVar = gameMsgNoticeFragment2.f132693e;
        kotlin.jvm.internal.o.d(aVar);
        ViewGroup.LayoutParams layoutParams2 = aVar.f427674c.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = i16;
        }
        xu2.a aVar2 = gameMsgNoticeFragment2.f132693e;
        kotlin.jvm.internal.o.d(aVar2);
        aVar2.f427674c.setLayoutParams(layoutParams2);
    }

    @Override // com.tencent.mm.plugin.game.ui.chat_tab.r1
    public void b(String str) {
    }
}
