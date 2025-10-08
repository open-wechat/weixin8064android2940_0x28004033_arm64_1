package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.LinkedList;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175497e;

    public z1(y0 y0Var, gj4.y2 y2Var) {
        this.f175497e = y0Var;
        this.f175496d = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String currentUrl;
        String currentUrl2;
        gj4.y2 y2Var = this.f175496d;
        boolean zEquals = y2Var.f247564i.equals("login");
        y0 y0Var = this.f175497e;
        if (zEquals) {
            b8 b8Var = y0.L1;
            y0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doLogin!", null);
            LinkedList linkedList = new LinkedList();
            try {
                currentUrl2 = y0Var.f175455x.getCurrentUrl();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
                currentUrl2 = null;
            }
            String strC = y0Var.f175459z.c(currentUrl2);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str = strC == null ? "" : strC;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId is null!", null);
                y0Var.j5(y2Var, "doLogin:fail", null);
                ((y1) b8Var).a();
                return;
            } else {
                com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                c40.e eVar = (c40.e) bv4.n0.c(c40.e.class);
                d2 d2Var = new d2(y0Var, y2Var, b8Var, str);
                ((b40.e) eVar).getClass();
                s1VarD.g(new kf0.c(str, linkedList, 0, "", "", 0, -1, d2Var));
                return;
            }
        }
        if (y2Var.f247564i.equals(com.tencent.mm.plugin.appbrand.jsapi.auth.o1.NAME)) {
            b8 b8Var2 = y0.L1;
            y0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOauthAuthorize!", null);
            String str2 = (String) y2Var.f247333a.get("scope");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "scope is null!", null);
                y0Var.j5(y2Var, "authorize:fail", null);
                ((y1) b8Var2).a();
                return;
            }
            try {
                currentUrl = y0Var.f175455x.getCurrentUrl();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "exception in get currentUrl %s", e17.getMessage());
                currentUrl = null;
            }
            String strC2 = y0Var.f175459z.c(currentUrl);
            String str3 = strC2 == null ? "" : strC2;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId is null!", null);
                y0Var.j5(y2Var, "authorize:fail", null);
                ((y1) b8Var2).a();
                return;
            }
            LinkedList linkedList2 = new LinkedList();
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    linkedList2.add(jSONArray.optString(i16));
                }
                com.tencent.mm.modelbase.s1 s1VarD2 = rg0.j1.d();
                c40.e eVar2 = (c40.e) bv4.n0.c(c40.e.class);
                h2 h2Var = new h2(y0Var, y2Var, b8Var2, str3);
                ((b40.e) eVar2).getClass();
                s1VarD2.g(new kf0.a(str3, null, linkedList2, 0, -1, false, h2Var));
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "Exception %s", e18.getMessage());
                y0Var.j5(y2Var, "authorize:fail", null);
            }
        }
    }
}
