package com.tencent.mm.plugin.profile.ui.tab;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class z implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f145482a;

    public z(v vVar) {
        this.f145482a = vVar;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        v vVar = this.f145482a;
        map.put("wx_username", vVar.f145378q);
        map.put("live_enter_status", 1);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        map.put("finder_context_id", fx1.b.c());
        map.put("share_username", "");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        map.put("finder_tab_context_id", fx1.b.d());
        map.put("session_buffer", "");
        map.put("finder_feed_export_id", ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).h(vVar.f145378q));
        return map;
    }
}
