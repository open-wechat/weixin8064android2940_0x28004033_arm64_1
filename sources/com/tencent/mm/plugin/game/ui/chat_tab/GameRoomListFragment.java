package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/ui/chat_tab/GameRoomListFragment;", "Lcom/tencent/mm/plugin/game/ui/chat_tab/AbsGameRoomFragment;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameRoomListFragment extends AbsGameRoomFragment {

    /* renamed from: d */
    public final String f132704d;

    /* renamed from: e */
    public final boolean f132705e;

    /* renamed from: f */
    public xu2.c f132706f;

    /* renamed from: g */
    public final oh5.g f132707g = oh5.h.a(new f0(this));

    public GameRoomListFragment(String str, boolean z16) {
        this.f132704d = str;
        this.f132705e = z16;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.bhi, viewGroup, false);
        ChatRoomListView chatRoomListView = (ChatRoomListView) q5.b.a(viewInflate, R.id.gp1);
        if (chatRoomListView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.gp1)));
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.f132706f = new xu2.c(frameLayout, chatRoomListView);
        kotlin.jvm.internal.o.f(frameLayout, "getRoot(...)");
        return frameLayout;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f132706f = null;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((ChatTabTopArea) ((oh5.n) this.f132707g).getValue()).f132674d.j1();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r7, r0)
            super.onViewCreated(r7, r8)
            xu2.c r7 = r6.f132706f
            kotlin.jvm.internal.o.d(r7)
            oh5.g r8 = r6.f132707g
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            com.tencent.mm.plugin.game.ui.chat_tab.ChatTabTopArea r8 = (com.tencent.mm.plugin.game.ui.chat_tab.ChatTabTopArea) r8
            com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView r7 = r7.f427683b
            r7.addHeaderView(r8)
            xu2.c r7 = r6.f132706f
            kotlin.jvm.internal.o.d(r7)
            com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView r7 = r7.f427683b
            r7.getClass()
            com.tencent.mm.autogen.events.GamePBCacheEvent r8 = new com.tencent.mm.autogen.events.GamePBCacheEvent
            r8.<init>()
            dl.ve r0 = r8.f51714g
            r1 = 1
            r0.f214351a = r1
            java.lang.String r2 = "cache_chatroom_recommend"
            r0.f214352b = r2
            r8.e()
            byte[] r8 = r0.f214353c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.M0(r8)
            r2 = 0
            r3 = 0
            java.lang.String r4 = "MicroMsg.ChatRoomListView"
            if (r0 != 0) goto L5d
            com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomResponse r0 = new com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomResponse     // Catch: java.io.IOException -> L4e
            r0.<init>()     // Catch: java.io.IOException -> L4e
            r0.parseFrom(r8)     // Catch: java.io.IOException -> L4f
            r8 = r1
            goto L50
        L4e:
            r0 = r2
        L4f:
            r8 = r3
        L50:
            if (r0 == 0) goto L5d
            if (r8 == 0) goto L5d
            java.lang.String r8 = "recommend chatroom, user cache"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r2)
            r7.j1(r0, r1)
        L5d:
            com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom r8 = mu2.b.f307120f
            if (r8 == 0) goto L69
            java.lang.String r0 = "use prefetch my chatroom data"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            r3 = r1
            goto L97
        L69:
            com.tencent.mm.autogen.events.GamePBCacheEvent r8 = new com.tencent.mm.autogen.events.GamePBCacheEvent
            r8.<init>()
            dl.ve r0 = r8.f51714g
            r0.f214351a = r1
            java.lang.String r5 = "cache_my_chatroom"
            r0.f214352b = r5
            r8.e()
            byte[] r8 = r0.f214353c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.M0(r8)
            if (r0 != 0) goto L8f
            com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom r0 = new com.tencent.mm.plugin.game.autogen.chatroom.LocalMyChatRoom     // Catch: java.io.IOException -> L8c
            r0.<init>()     // Catch: java.io.IOException -> L8c
            r0.parseFrom(r8)     // Catch: java.io.IOException -> L8d
            r8 = r0
            r3 = r1
            goto L91
        L8c:
            r0 = r2
        L8d:
            r8 = r0
            goto L91
        L8f:
            r3 = r1
            r8 = r2
        L91:
            java.lang.String r0 = "local my chatroom, user cache"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
        L97:
            if (r8 == 0) goto Laa
            java.util.LinkedList<com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo> r0 = r8.my_chatroom_info_list
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r0 != 0) goto Laa
            if (r3 == 0) goto Laa
            com.tencent.mm.plugin.game.chatroom.view.j0 r7 = r7.Z1
            java.util.LinkedList<com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo> r8 = r8.my_chatroom_info_list
            r7.x(r8)
        Laa:
            mu2.b r7 = mu2.b.f307118d
            ku2.d r8 = mu2.b.f307119e
            r8.f294161o = r1
            java.lang.String r8 = r6.f132704d
            r7.a(r8)
            eu2.i r7 = new eu2.i
            r7.<init>(r2)
            com.tencent.mm.modelbase.s1 r8 = rg0.j1.d()
            r8.g(r7)
            boolean r7 = r6.f132705e
            if (r7 == 0) goto Lcf
            xu2.c r7 = r6.f132706f
            kotlin.jvm.internal.o.d(r7)
            com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView r7 = r7.f427683b
            r7.k1()
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.chat_tab.GameRoomListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
