package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class g4 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175019e;

    public g4(y0 y0Var, gj4.y2 y2Var) {
        this.f175019e = y0Var;
        this.f175018d = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        gj4.y2 y2Var = this.f175018d;
        sb6.append(y2Var.f247564i);
        sb6.append(":cancel");
        this.f175019e.j5(y2Var, sb6.toString(), null);
        return null;
    }
}
