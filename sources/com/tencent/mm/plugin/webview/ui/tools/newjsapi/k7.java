package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Map;

/* loaded from: classes.dex */
public final class k7 implements vt2.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176174b;

    public k7(gj4.j jVar, gj4.y2 y2Var) {
        this.f176173a = jVar;
        this.f176174b = y2Var;
    }

    @Override // vt2.h1
    public void a(Map map) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail fail", null);
        gj4.g gVar = this.f176173a.f247399d;
        gj4.y2 y2Var = this.f176174b;
        String str = y2Var.f247558c;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(y2Var.f247564i);
        sb6.append(": fail ");
        sb6.append(map != null ? map.get("error") : null);
        gVar.c(str, sb6.toString(), null);
    }

    @Override // vt2.h1
    public void b(Map map) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail success", null);
        gj4.g gVar = this.f176173a.f247399d;
        gj4.y2 y2Var = this.f176174b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ": success", null);
    }
}
