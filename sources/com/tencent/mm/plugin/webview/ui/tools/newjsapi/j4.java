package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class j4 implements bw.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176144a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176145b;

    public j4(gj4.j jVar, gj4.y2 y2Var) {
        this.f176144a = jVar;
        this.f176145b = y2Var;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        gj4.j jVar = this.f176144a;
        gj4.y2 y2Var = this.f176145b;
        if (zBooleanValue) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
    }
}
