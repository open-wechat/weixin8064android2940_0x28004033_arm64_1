package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ContentBlock;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class h0 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ GameRoomStaggeredListFragment f132832e;

    /* renamed from: f */
    public final /* synthetic */ ContentBlock f132833f;

    /* renamed from: g */
    public final /* synthetic */ View f132834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(GameRoomStaggeredListFragment gameRoomStaggeredListFragment, ContentBlock contentBlock, View view) {
        super(1, null);
        this.f132832e = gameRoomStaggeredListFragment;
        this.f132833f = contentBlock;
        this.f132834g = view;
    }

    @Override // p53.a
    public void a(View widget) {
        kotlin.jvm.internal.o.g(widget, "widget");
        bu2.y.h(this.f132832e.requireContext(), this.f132833f.jump_info);
        View view = this.f132834g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameRoomStaggeredListFragment$handleGamePermission$2", "onClickImp", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/ui/chat_tab/GameRoomStaggeredListFragment$handleGamePermission$2", "onClickImp", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
