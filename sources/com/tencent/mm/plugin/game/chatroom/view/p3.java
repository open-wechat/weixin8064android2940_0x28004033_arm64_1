package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomEnterInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;

/* loaded from: classes9.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomData f130854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomUserData f130855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JoinRoomExternalConfirmView f130856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChatroomEnterInfo f130857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Lbs f130858h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f130859i;

    public p3(ChatroomData chatroomData, ChatroomUserData chatroomUserData, JoinRoomExternalConfirmView joinRoomExternalConfirmView, ChatroomEnterInfo chatroomEnterInfo, Lbs lbs, JumpInfo jumpInfo) {
        this.f130854d = chatroomData;
        this.f130855e = chatroomUserData;
        this.f130856f = joinRoomExternalConfirmView;
        this.f130857g = chatroomEnterInfo;
        this.f130858h = lbs;
        this.f130859i = jumpInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r25) throws org.json.JSONException {
        /*
            r24 = this;
            r6 = r24
            java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/view/JoinRoomExternalConfirmView$attachData$1$2"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r25
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r24
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "android/view/View$OnClickListener"
            java.lang.String r3 = "com/tencent/mm/plugin/game/chatroom/view/JoinRoomExternalConfirmView$attachData$1$2"
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData r4 = r6.f130854d
            if (r4 == 0) goto Lc8
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r5 = r6.f130855e
            if (r5 != 0) goto L34
            goto Lc8
        L34:
            com.tencent.mm.game.report.f r7 = com.tencent.mm.game.report.g.f64197a
            r8 = 1
            com.tencent.mm.plugin.game.chatroom.view.JoinRoomExternalConfirmView r14 = r6.f130856f
            long r12 = r14.f130595e
            r15 = r12
            long r12 = r14.f130594d
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomEnterInfo r10 = r6.f130857g
            java.lang.String r10 = r10.report_str
            r19 = 0
            r18 = r10
            r10 = 13
            r21 = r12
            r12 = r19
            r23 = r14
            r14 = r15
            r16 = r21
            r7.n(r8, r10, r12, r14, r16, r18)
            boolean r7 = r5.is_authorized
            if (r7 == 0) goto L72
            eu2.o r5 = new eu2.o
            java.lang.String r9 = r4.chatroom_name
            com.tencent.mm.plugin.game.autogen.chatroom.Lbs r10 = r6.f130858h
            r11 = 1
            r4 = r23
            long r12 = r4.f130595e
            long r14 = r4.f130594d
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r14)
            com.tencent.mm.modelbase.s1 r4 = rg0.j1.d()
            r4.g(r5)
            goto Lc4
        L72:
            r4 = r23
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r5.create_account_jump_info
            if (r7 == 0) goto Lc4
            r7 = 11
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r8 = r6.f130859i
            if (r8 == 0) goto Lba
            java.lang.String r9 = r8.jump_url
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r9 != 0) goto Lba
            java.lang.String r8 = r8.preload_id
            if (r8 != 0) goto L8c
            java.lang.String r8 = ""
        L8c:
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r9 = r5.create_account_jump_info
            java.lang.String r9 = r9.preload_id
            boolean r8 = kotlin.jvm.internal.o.b(r8, r9)
            if (r8 == 0) goto Lba
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r9 = "source_id"
            r10 = 1311(0x51f, double:6.477E-321)
            r8.put(r9, r10)     // Catch: org.json.JSONException -> La3
        La3:
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = java.net.URLEncoder.encode(r8)
            java.lang.String r9 = "encode(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            android.content.Context r4 = r4.getContext()
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r5 = r5.create_account_jump_info
            bu2.y.i(r4, r5, r7, r8)
            goto Lc4
        Lba:
            android.content.Context r4 = r4.getContext()
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r5 = r5.create_account_jump_info
            r8 = 0
            bu2.y.i(r4, r5, r7, r8)
        Lc4:
            ie0.a.h(r6, r3, r2, r1, r0)
            return
        Lc8:
            ie0.a.h(r6, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.p3.onClick(android.view.View):void");
    }
}
