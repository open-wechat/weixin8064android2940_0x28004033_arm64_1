package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes4.dex */
public final class f extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f175960d = new f();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String strQ;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("url");
        String str = obj instanceof String ? (String) obj : null;
        boolean z16 = str == null || str.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAppJoinGroup.", "url is null", null);
            gVar.c(msg.f247558c, "joinGroup:fail", null);
            return true;
        }
        if (gVar instanceof gj4.m) {
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
            strQ = ((gj4.m) gVar).q(str);
        } else {
            strQ = null;
        }
        if (strQ == null || strQ.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAppJoinGroup.", "appId is null", null);
            gVar.c(msg.f247558c, "joinGroup:fail", null);
            return true;
        }
        Object obj2 = msg.f247333a.get("signature");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = msg.f247333a.get("groupId");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = msg.f247333a.get("nonceStr");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        r53.w2 w2Var = new r53.w2();
        w2Var.f342445d = strQ;
        w2Var.f342448g = str2;
        w2Var.f342446e = str3;
        w2Var.f342447f = str4;
        ((hm.s) ((r53.y2) bv4.n0.c(r53.y2.class))).fa(env.f247396a, w2Var);
        gVar.c(msg.f247558c, "joinGroup:success", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 377;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.s3.NAME;
    }
}
