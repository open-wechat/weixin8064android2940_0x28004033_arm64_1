package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class z extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z f176537d = new z();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(obj instanceof String ? (String) obj : null, 0);
        String str = (String) msg.f247333a.get("itemShowTypes");
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            je.e.b(new JSONArray(str), new y(arrayList));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCreateWebViewForFastLoad", "createWebViewForFastLoad openScene: %d, itemShowTypeList: %s", Integer.valueOf(iD1), arrayList);
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).x(iD1, arrayList);
        env.f247399d.c(msg.f247558c, "createWebViewForFastLoad:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 341;
    }

    @Override // gj4.q2
    public String c() {
        return "createWebViewForFastLoad";
    }
}
