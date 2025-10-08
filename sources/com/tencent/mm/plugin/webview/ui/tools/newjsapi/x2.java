package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class x2 implements tb0.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176507b;

    public x2(gj4.j jVar, gj4.y2 y2Var) {
        this.f176506a = jVar;
        this.f176507b = y2Var;
    }

    @Override // tb0.r0
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleHaoKanAction", "dismiss is null", null);
        HashMap map = new HashMap();
        map.put("result", 0);
        map.put("dialogShowed", 1);
        gj4.g gVar = this.f176506a.f247399d;
        gj4.y2 y2Var = this.f176507b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).aa(2L, 1L, 1L);
    }

    @Override // tb0.r0
    public void b() {
        HashMap map = new HashMap();
        map.put("result", 1);
        map.put("dialogShowed", 1);
        gj4.g gVar = this.f176506a.f247399d;
        gj4.y2 y2Var = this.f176507b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).aa(1L, 1L, 1L);
    }
}
