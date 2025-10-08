package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u2 implements ox.y1 {

    /* renamed from: a */
    public final /* synthetic */ gj4.j f176421a;

    /* renamed from: b */
    public final /* synthetic */ gj4.y2 f176422b;

    public u2(gj4.j jVar, gj4.y2 y2Var) {
        this.f176421a = jVar;
        this.f176422b = y2Var;
    }

    @Override // ox.y1
    public void a() {
        gj4.g gVar = this.f176421a.f247399d;
        gj4.y2 y2Var = this.f176422b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
    }

    @Override // ox.y1
    public void b(ox.m1 event) {
        kotlin.jvm.internal.o.g(event, "event");
    }

    @Override // ox.y1
    public void c(JSONObject jSONObject) {
        gj4.g gVar = this.f176421a.f247399d;
        gj4.y2 y2Var = this.f176422b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", v2.f176443d.e(jSONObject));
    }

    @Override // ox.y1
    public void d(JSONObject jSONObject) {
        gj4.g gVar = this.f176421a.f247399d;
        gj4.y2 y2Var = this.f176422b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", v2.f176443d.e(jSONObject));
    }

    @Override // ox.y1
    public void onCancel() {
        gj4.g gVar = this.f176421a.f247399d;
        gj4.y2 y2Var = this.f176422b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
    }
}
