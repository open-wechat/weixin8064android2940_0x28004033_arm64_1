package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes9.dex */
public class h0 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a */
    public final List f130734a;

    /* renamed from: b */
    public final List f130735b;

    public h0(ChatRoomListView chatRoomListView, List list, List list2) {
        this.f130734a = list;
        this.f130735b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return false;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        fu2.a aVar = (fu2.a) this.f130734a.get(i16);
        fu2.a aVar2 = (fu2.a) this.f130735b.get(i17);
        ChatroomData chatroomDataB = j1.b(aVar);
        ChatroomData chatroomDataB2 = j1.b(aVar2);
        if (chatroomDataB == null || chatroomDataB2 == null) {
            return false;
        }
        String str = chatroomDataB.chatroom_name;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.equals(chatroomDataB2.chatroom_name);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f130735b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f130734a.size();
    }
}
