package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.BanAction;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import tw4.d5;

/* loaded from: classes9.dex */
public abstract class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static d5 f130780a;

    /* renamed from: b, reason: collision with root package name */
    public static final e4 f130781b = new e4(new s0(), false);

    public static void a() {
        d5 d5Var = f130780a;
        if (d5Var != null && d5Var.isShowing()) {
            f130780a.dismiss();
        }
        f130780a = null;
    }

    public static ChatroomData b(fu2.a aVar) {
        ChatroomData chatroomData;
        ChatroomData chatroomData2;
        if (aVar == null) {
            return null;
        }
        com.tencent.mm.protobuf.f fVar = aVar.f233637b;
        if (!(fVar instanceof MyChatroomInfo)) {
            if (!(fVar instanceof ChatroomRecInfo) || (chatroomData = ((ChatroomRecInfo) fVar).chatroom_data) == null) {
                return null;
            }
            return chatroomData;
        }
        ChatroomRecInfo chatroomRecInfo = ((MyChatroomInfo) fVar).chatroom_info;
        if (chatroomRecInfo == null || (chatroomData2 = chatroomRecInfo.chatroom_data) == null) {
            return null;
        }
        return chatroomData2;
    }

    public static int c(Context context, int i16, ChatroomData chatroomData, Lbs lbs, View view, List list, long j16, long j17) {
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
        int i17 = ut2.c.f375634a;
        if (i17 == 1 || i17 == 3) {
            ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ba();
            return 0;
        }
        if (!x8.L0(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BanAction banAction = (BanAction) it.next();
                if (banAction.type == 1) {
                    d(context, banAction.desc);
                    return 0;
                }
            }
        }
        if (chatroomData == null || x8.K0(chatroomData.chatroom_name)) {
            return 0;
        }
        ActivityOptions activityOptionsMakeScaleUpAnimation = view != null ? ActivityOptions.makeScaleUpAnimation(view, view.getWidth() / 2, view.getHeight() / 2, 0, 0) : null;
        Bundle bundle = new Bundle();
        bundle.putString("chat_room_title", chatroomData.room_name);
        cu2.e eVar = new cu2.e(chatroomData.chatroom_name, chatroomData.chatroom_icon, j16, j17, false, bundle);
        if (i16 == 1) {
            bu2.y.h(context, chatroomData.apply_jump_info);
            return 2;
        }
        if (i16 == 2) {
            eVar.f206143c = true;
            ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
            bu2.n.f18076b = true;
            GameChatRoomUI.S6(context, eVar, lbs, activityOptionsMakeScaleUpAnimation, false);
            return 1;
        }
        if (i16 == 3) {
            ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
            bu2.n.f18076b = true;
            GameChatRoomUI.S6(context, eVar, lbs, activityOptionsMakeScaleUpAnimation, false);
            return 1;
        }
        if (i16 != 4) {
            return 0;
        }
        if (chatroomData.is_private || !chatroomData.can_onlooker) {
            bu2.y.h(context, chatroomData.apply_jump_info);
            return 2;
        }
        ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
        bu2.n.f18076b = true;
        GameChatRoomUI.S6(context, eVar, lbs, activityOptionsMakeScaleUpAnimation, false);
        return 1;
    }

    public static void d(Context context, String str) {
        a();
        f130780a = com.tencent.mm.ui.widget.dialog.v3.a((Activity) context, 1, R.raw.tipsbar_icon_warning, context.getResources().getColor(R.color.a9e), str, 0, null, null, null);
        f130781b.c(5000L, 0L);
    }
}
