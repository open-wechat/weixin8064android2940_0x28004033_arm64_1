package com.tencent.mm.chatroom.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class o implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61425a;

    public o(ChatroomInfoUI chatroomInfoUI) {
        this.f61425a = chatroomInfoUI;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("exit_group_or_del_contact_with_clear_history_or_not", Integer.valueOf(this.f61425a.f60766h ? 1 : 2));
        return map;
    }
}
