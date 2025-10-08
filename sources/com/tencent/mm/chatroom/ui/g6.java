package com.tencent.mm.chatroom.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class g6 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ RoomClearHistoryPreference f61255a;

    public g6(RoomClearHistoryPreference roomClearHistoryPreference) {
        this.f61255a = roomClearHistoryPreference;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "view_clk")) {
            map.put("exit_group_or_del_contact_with_clear_history_or_not", Integer.valueOf(this.f61255a.K ? 2 : 1));
        }
        return map;
    }
}
