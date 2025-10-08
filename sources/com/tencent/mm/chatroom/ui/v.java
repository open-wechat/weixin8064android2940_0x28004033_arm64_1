package com.tencent.mm.chatroom.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class v implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ w f61568a;

    public v(w wVar) {
        this.f61568a = wVar;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("exit_group_or_del_contact_with_clear_history_or_not", Integer.valueOf(this.f61568a.f61590a.f60766h ? 1 : 2));
        return map;
    }
}
