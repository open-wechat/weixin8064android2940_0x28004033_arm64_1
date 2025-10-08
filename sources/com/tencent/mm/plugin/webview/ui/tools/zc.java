package com.tencent.mm.plugin.webview.ui.tools;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class zc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f177541a;

    public zc(ed edVar, String str) {
        this.f177541a = str;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("live_enter_status", 1);
        ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
        map.put("finder_context_id", fx1.b.c());
        map.put("share_username", "");
        ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
        map.put("finder_tab_context_id", fx1.b.d());
        map.put("session_buffer", "");
        map.put("finder_feed_export_id", this.f177541a);
        return map;
    }
}
