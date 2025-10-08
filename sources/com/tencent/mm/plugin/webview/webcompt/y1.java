package com.tencent.mm.plugin.webview.webcompt;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import qo4.i2;

/* loaded from: classes6.dex */
public final class y1 {

    /* renamed from: a */
    public final gj4.m f177761a;

    /* renamed from: b */
    public final oh5.g f177762b;

    /* renamed from: c */
    public boolean f177763c;

    /* renamed from: d */
    public String f177764d;

    /* renamed from: e */
    public final HashMap f177765e;

    public y1(gj4.m jsapi) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        this.f177761a = jsapi;
        this.f177762b = oh5.h.a(new x1(this));
        this.f177763c = true;
        this.f177764d = "";
        this.f177765e = new HashMap();
        oh5.h.a(new w1(this));
    }

    public final void a() {
        this.f177764d = "";
        this.f177763c = true;
        this.f177765e.clear();
        f1 f1VarC = c();
        synchronized (f1VarC) {
            e eVarH = f1.f177608e.h();
            eVarH.f177595a.clear();
            eVarH.f177596b.clear();
            if (f1VarC.f177624c) {
                f1VarC.k().a(f1VarC.f177623b);
            }
        }
    }

    public final void b(String appId, String url, LinkedList webCompts) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(webCompts, "webCompts");
        if (webCompts.isEmpty()) {
            h0 h0Var = f1.f177608e;
            m2.s("MicroMsg.WebComponent", "webCompt is null", null);
            return;
        }
        i2 i2Var = new i2();
        if (this.f177765e.isEmpty() && (!webCompts.isEmpty())) {
            c().f177623b.a(b.f177564q);
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        if (this.f177763c) {
            c0Var.f292771d = true;
        } else if (kotlin.jvm.internal.o.b(this.f177764d, appId)) {
            c().f177623b.a(b.f177565r);
        } else {
            a();
            f1 f1VarC = c();
            if (f1VarC.f177624c) {
                ah0.v.V(new z0(f1VarC, "window.WeixinOpenTags && window.WeixinOpenTags.onClean()", x0.f177757d));
                f1VarC.f177623b.a(b.f177563p);
            }
            c().f177623b.f177722a.clear();
        }
        this.f177764d = appId;
        this.f177763c = false;
        if (!webCompts.isEmpty()) {
            h0 h0Var2 = f1.f177608e;
            ah0.v.K("MicroMsg.WebComponent", true, new t1(webCompts, this, i2Var, appId, url, c0Var));
        }
    }

    public final f1 c() {
        return (f1) ((oh5.n) this.f177762b).getValue();
    }

    @JavascriptInterface
    public final void sendMessage(String webCompt, String message) {
        kotlin.jvm.internal.o.g(webCompt, "webCompt");
        kotlin.jvm.internal.o.g(message, "message");
        f1 f1VarC = c();
        f1VarC.getClass();
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarF = f1VarC.f(webCompt);
        if (rVarF != null) {
            f1VarC.h(rVarF, "WeixinWebCompt.onMessage(" + message + ')');
        }
        f1VarC.f177623b.a(b.H);
    }
}
