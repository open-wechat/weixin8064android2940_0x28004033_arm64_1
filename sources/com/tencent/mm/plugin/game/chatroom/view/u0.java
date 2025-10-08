package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f130898d;

    public u0(v0 v0Var) {
        this.f130898d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ChatroomRecInfo chatroomRecInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$MyChatRoomVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0 v0Var = this.f130898d;
        MyChatroomInfo myChatroomInfo = v0Var.f130911o;
        if (myChatroomInfo != null && (chatroomRecInfo = myChatroomInfo.chatroom_info) != null && chatroomRecInfo.chatroom_data != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("reportStr", v0Var.f130911o.chatroom_info.chatroom_data.report_str);
            } catch (Exception unused) {
            }
            int iC = j1.c(v0Var.f130892d, 3, v0Var.f130911o.chatroom_info.chatroom_data, v0Var.f130913q, v0Var.f130905f, null, 0L, 1001L);
            ChatroomData chatroomData = v0Var.f130912p;
            String str = chatroomData == null ? "" : chatroomData.appid;
            String str2 = chatroomData != null ? chatroomData.chatroom_name : "";
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            if (iC == 1) {
                fVar.k(1001L, v0Var.f130914r, 6L, 0L, v0Var.f130915s, v0Var.f130916t, str, str2, jSONObject.toString());
            } else if (iC == 2) {
                fVar.k(1001L, v0Var.f130914r, 7L, 0L, v0Var.f130915s, v0Var.f130916t, str, str2, jSONObject.toString());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$MyChatRoomVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
