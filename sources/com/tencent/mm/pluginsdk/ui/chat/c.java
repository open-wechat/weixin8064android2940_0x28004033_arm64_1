package com.tencent.mm.pluginsdk.ui.chat;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class c implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ boolean f179912a;

    /* renamed from: b */
    public final /* synthetic */ String f179913b;

    public c(e eVar, boolean z16, String str) {
        this.f179912a = z16;
        this.f179913b = str;
    }

    @Override // tq1.a
    public Map b(String str) {
        ((ux.d1) ((ox.x1) bv4.n0.c(ox.x1.class))).getClass();
        String talkerUsername = this.f179913b;
        kotlin.jvm.internal.o.g(talkerUsername, "talkerUsername");
        nx.d dVar = nx.d.f314925a;
        com.tencent.wechat.aff.ecs.c cVar = com.tencent.wechat.aff.ecs.c.f202694b;
        kotlin.jvm.internal.o.f(cVar, "getInstance(...)");
        cVar.c(this.f179912a ? 1 : 0, talkerUsername, ux.c1.f376528a);
        HashMap map = new HashMap();
        if (ym5.l.c(str, "view_exp")) {
            ((ux.s0) ((ox.s1) bv4.n0.c(ox.s1.class))).getClass();
            map.put("chat_session_id", wx.g.f417809a.a());
        }
        if (ym5.l.c(str, "view_clk")) {
            ((ux.s0) ((ox.s1) bv4.n0.c(ox.s1.class))).getClass();
            map.put("chat_session_id", wx.g.f417809a.a());
        }
        return map;
    }
}
