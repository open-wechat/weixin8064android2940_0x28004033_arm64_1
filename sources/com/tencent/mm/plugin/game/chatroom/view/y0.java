package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomRecInfo f130950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Lbs f130951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f130952f;

    public y0(e1 e1Var, ChatroomRecInfo chatroomRecInfo, Lbs lbs) {
        this.f130952f = e1Var;
        this.f130950d = chatroomRecInfo;
        this.f130951e = lbs;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ChatroomData chatroomData;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatroomRecInfo chatroomRecInfo = this.f130950d;
        if (chatroomRecInfo != null && (chatroomData = chatroomRecInfo.chatroom_data) != null) {
            e1 e1Var = this.f130952f;
            j1.c(e1Var.f130892d, 1, chatroomData, this.f130951e, e1Var.f130674g, e1Var.f130688x, 0L, e1Var.f130687w ? 1102L : 1002L);
            e1.i(e1Var, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
