package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public class z2 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f130964a;

    /* renamed from: b, reason: collision with root package name */
    public final List f130965b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f130966c;

    public z2(GameChatListView gameChatListView, List list, List list2, List list3) {
        HashSet hashSet = new HashSet();
        this.f130966c = hashSet;
        this.f130964a = list;
        this.f130965b = list2;
        if (list3 != null) {
            hashSet.addAll(list3);
        }
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        ChatroomMsgPack chatroomMsgPack = (ChatroomMsgPack) this.f130964a.get(i16);
        ChatroomMsgPack chatroomMsgPack2 = (ChatroomMsgPack) this.f130965b.get(i17);
        MsgOptions msgOptions = chatroomMsgPack.msg_options;
        if (!((msgOptions == null || msgOptions.cli_local_data == null) ? false : true)) {
            MsgOptions msgOptions2 = chatroomMsgPack2.msg_options;
            if (!((msgOptions2 == null || msgOptions2.cli_local_data == null) ? false : true)) {
                Set set = this.f130966c;
                if (!((HashSet) set).contains(Long.valueOf(chatroomMsgPack.seq))) {
                    if (!((HashSet) set).contains(Long.valueOf(chatroomMsgPack2.seq))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return ((ChatroomMsgPack) this.f130964a.get(i16)).seq == ((ChatroomMsgPack) this.f130965b.get(i17)).seq;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f130965b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f130964a.size();
    }
}
