package com.tencent.mm.ui.chatting.viewitems;

import java.util.HashMap;

/* loaded from: classes7.dex */
public final class xp implements y45.o1 {
    public xp(bp bpVar) {
    }

    public void a(Exception exc, String str, String str2) {
        if (tq4.lf.f366627h) {
            return;
        }
        HashMap map = new HashMap(2);
        map.put("Content", str);
        map.put("Exception", exc.toString());
        map.put("Stack", exc.getStackTrace());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.i("NeatTextView", str2, map);
    }
}
