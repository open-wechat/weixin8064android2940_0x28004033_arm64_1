package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class h4 implements af4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175048a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175049b;

    public h4(y0 y0Var, gj4.y2 y2Var) {
        this.f175049b = y0Var;
        this.f175048a = y2Var;
    }

    @Override // af4.g
    public void a(af4.h hVar) {
        StringBuilder sb6 = new StringBuilder();
        gj4.y2 y2Var = this.f175048a;
        sb6.append(y2Var.f247564i);
        sb6.append(":ok");
        this.f175049b.j5(y2Var, sb6.toString(), null);
    }
}
