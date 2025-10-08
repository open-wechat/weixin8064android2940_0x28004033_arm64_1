package com.tencent.mm.chatroom.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class b0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61109a;

    public b0(ChatroomInfoUI chatroomInfoUI) {
        this.f61109a = chatroomInfoUI;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("exit_group_or_del_contact_with_clear_history_or_not", Integer.valueOf(this.f61109a.f60766h ? 1 : 2));
        return map;
    }
}
