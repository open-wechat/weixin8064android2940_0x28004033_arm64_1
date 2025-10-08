package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f130935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f130936e;

    public x0(e1 e1Var, View view) {
        this.f130936e = e1Var;
        this.f130935d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ChatroomRecInfo chatroomRecInfo;
        ChatroomData chatroomData;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f130935d;
        if ((view2.getTag() instanceof ChatroomRecInfo) && (chatroomRecInfo = (ChatroomRecInfo) view2.getTag()) != null && (chatroomData = chatroomRecInfo.chatroom_data) != null) {
            e1 e1Var = this.f130936e;
            int iC = j1.c(e1Var.f130892d, 4, chatroomData, e1Var.f130682r, e1Var.f130674g, e1Var.f130688x, 0L, e1Var.f130687w ? 1102L : 1002L);
            e1.i(e1Var, (iC == 1 || iC != 2) ? 3 : 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
