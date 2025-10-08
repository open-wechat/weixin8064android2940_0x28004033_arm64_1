package com.tencent.mm.ui;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class b9 implements tq1.a {
    public b9(LiveBizSessionTipsBar liveBizSessionTipsBar) {
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("live_enter_status", 1);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        map.put("finder_context_id", fx1.b.c());
        map.put("share_username", "");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        map.put("finder_tab_context_id", fx1.b.d());
        map.put("session_buffer", "");
        return map;
    }
}
