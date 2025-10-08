package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class k9 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ gj4.j f176176a;

    /* renamed from: b */
    public final /* synthetic */ gj4.y2 f176177b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f176178c;

    /* renamed from: d */
    public final /* synthetic */ String f176179d;

    /* renamed from: e */
    public final /* synthetic */ String f176180e;

    /* renamed from: f */
    public final /* synthetic */ String f176181f;

    /* renamed from: g */
    public final /* synthetic */ String f176182g;

    /* renamed from: h */
    public final /* synthetic */ boolean f176183h;

    public k9(gj4.j jVar, gj4.y2 y2Var, di5.l lVar, String str, String str2, String str3, String str4, boolean z16) {
        this.f176176a = jVar;
        this.f176177b = y2Var;
        this.f176178c = lVar;
        this.f176179d = str;
        this.f176180e = str2;
        this.f176181f = str3;
        this.f176182g = str4;
        this.f176183h = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.ui.widget.dialog.c4 c4Var = o9.f176292e;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        o9.f176292e = null;
        boolean zB = fVar.b();
        gj4.j jVar = this.f176176a;
        gj4.y2 y2Var = this.f176177b;
        if (zB) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "CheckTextStateReq success", null);
            e64.c0 c0Var = ((e64.d) fVar.f66523d).f219056d;
            o9 o9Var = o9.f176291d;
            String str = c0Var.f219047e;
            String str2 = c0Var.f219049g;
            String str3 = c0Var.f219050h;
            LinkedList jumps = c0Var.f219052m;
            kotlin.jvm.internal.o.f(jumps, "jumps");
            if (o9Var.g(str, str2, str3, jumps)) {
                s44.c1 c1Var = new s44.c1();
                c1Var.b(this.f176179d);
                s44.d1 d1Var = c1Var.f351811a;
                d1Var.f218980d.f219018g.f219268i = this.f176180e;
                c1Var.g(c0Var.f219049g);
                c1Var.f(c0Var.f219047e);
                c1Var.d(c0Var.f219048f);
                c1Var.h(((e64.d) fVar.f66523d).f219057e);
                c1Var.e(c0Var.f219050h);
                d1Var.f218981e = this.f176181f;
                c1Var.a(this.f176182g);
                c1Var.c(c0Var.f219052m);
                d1Var.f218995v = this.f176183h;
                this.f176178c.invoke(d1Var);
            } else {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail_invalid_arguments", null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "fail_invalid_arguments", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "error info:" + fVar, null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail_liteapp_check", null);
        }
        return oh5.f0.f319900a;
    }
}
