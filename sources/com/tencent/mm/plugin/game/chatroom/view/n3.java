package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;

/* loaded from: classes9.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomUserData f130836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomData f130837e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Lbs f130838f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f130839g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JoinChatRoomConfirmView f130840h;

    public n3(JoinChatRoomConfirmView joinChatRoomConfirmView, ChatroomUserData chatroomUserData, ChatroomData chatroomData, Lbs lbs, JumpInfo jumpInfo) {
        this.f130840h = joinChatRoomConfirmView;
        this.f130836d = chatroomUserData;
        this.f130837e = chatroomData;
        this.f130838f = lbs;
        this.f130839g = jumpInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r19) throws org.json.JSONException {
        /*
            r18 = this;
            r6 = r18
            java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/view/JoinChatRoomConfirmView$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r19
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r18
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.game.report.f r7 = com.tencent.mm.game.report.g.f64197a
            r8 = 1
            r10 = 13
            r12 = 0
            com.tencent.mm.plugin.game.chatroom.view.JoinChatRoomConfirmView r0 = r6.f130840h
            long r14 = r0.f130586f
            long r1 = r0.f130585e
            r16 = r1
            r7.m(r8, r10, r12, r14, r16)
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r1 = r6.f130836d
            boolean r2 = r1.is_authorized
            if (r2 == 0) goto L53
            eu2.o r1 = new eu2.o
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData r2 = r6.f130837e
            java.lang.String r8 = r2.chatroom_name
            com.tencent.mm.plugin.game.autogen.chatroom.Lbs r9 = r6.f130838f
            r10 = 1
            long r11 = r0.f130586f
            long r13 = r0.f130585e
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r13)
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            r0.g(r1)
            goto L9a
        L53:
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r2 = r1.create_account_jump_info
            if (r2 == 0) goto L9a
            r2 = 11
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r3 = r6.f130839g
            if (r3 == 0) goto L92
            java.lang.String r4 = r3.jump_url
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L92
            java.lang.String r3 = r3.preload_id
            if (r3 != 0) goto L6b
            java.lang.String r3 = ""
        L6b:
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r4 = r1.create_account_jump_info
            java.lang.String r4 = r4.preload_id
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L92
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "source_id"
            r7 = 1311(0x51f, double:6.477E-321)
            r3.put(r4, r7)     // Catch: org.json.JSONException -> L82
        L82:
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = java.net.URLEncoder.encode(r3)
            android.content.Context r0 = r0.f130584d
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r1.create_account_jump_info
            bu2.y.i(r0, r1, r2, r3)
            goto L9a
        L92:
            android.content.Context r0 = r0.f130584d
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r1.create_account_jump_info
            r3 = 0
            bu2.y.i(r0, r1, r2, r3)
        L9a:
            java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/view/JoinChatRoomConfirmView$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r0, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.n3.onClick(android.view.View):void");
    }
}
