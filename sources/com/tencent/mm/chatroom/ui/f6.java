package com.tencent.mm.chatroom.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class f6 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ RoomButtonPreference f61238a;

    public f6(RoomButtonPreference roomButtonPreference) {
        this.f61238a = roomButtonPreference;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "view_clk")) {
            map.put("exit_group_or_del_contact_with_clear_history_or_not", Integer.valueOf(this.f61238a.V ? 2 : 1));
        }
        return map;
    }
}
