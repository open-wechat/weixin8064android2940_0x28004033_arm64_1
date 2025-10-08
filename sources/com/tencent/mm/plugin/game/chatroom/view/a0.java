package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f130614d;

    public a0(b0 b0Var, ChatRoomListCard chatRoomListCard) {
        this.f130614d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ChatroomRecInfo chatroomRecInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomListCard$RoomCardVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        b0 b0Var = this.f130614d;
        long j16 = b0Var.f130631h + 1;
        ChatRoomListCard chatRoomListCard = b0Var.f130633m;
        fVar.p(j16, 2L, 0L, chatRoomListCard.f130492a2, chatRoomListCard.Z1);
        MyChatroomInfo myChatroomInfo = b0Var.f130632i;
        if (myChatroomInfo != null && (chatroomRecInfo = myChatroomInfo.chatroom_info) != null && chatroomRecInfo.chatroom_data != null) {
            bu2.n.f18076b = false;
            Bundle bundle = new Bundle();
            bundle.putString("chat_room_title", b0Var.f130632i.chatroom_info.chatroom_data.room_name);
            ChatroomData chatroomData = b0Var.f130632i.chatroom_info.chatroom_data;
            cu2.e eVar = new cu2.e(chatroomData.chatroom_name, chatroomData.chatroom_icon, 9999L, 0L, false, bundle);
            cu2.f fVar2 = (cu2.f) bv4.n0.c(cu2.f.class);
            Context context = chatRoomListCard.Y1;
            ((bu2.j0) fVar2).getClass();
            bu2.n.f18076b = false;
            GameChatRoomUI.S6(context, eVar, null, null, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomListCard$RoomCardVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
