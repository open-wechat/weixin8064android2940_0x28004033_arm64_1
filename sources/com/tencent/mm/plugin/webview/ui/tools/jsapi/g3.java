package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class g3 implements ts1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175017b;

    public g3(y0 y0Var, gj4.y2 y2Var) {
        this.f175017b = y0Var;
        this.f175016a = y2Var;
    }

    @Override // ts1.c
    public void a() {
        StringBuilder sb6 = new StringBuilder();
        gj4.y2 y2Var = this.f175016a;
        sb6.append(y2Var.f247564i);
        sb6.append(":ok");
        this.f175017b.j5(y2Var, sb6.toString(), null);
    }
}
