package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomTag;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomTag f130615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f130616e;

    public a1(e1 e1Var, ChatroomTag chatroomTag) {
        this.f130616e = e1Var;
        this.f130615d = chatroomTag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bu2.y.h(this.f130616e.f130892d, this.f130615d.tag_jump_info);
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RecommendChatRoomVH$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
