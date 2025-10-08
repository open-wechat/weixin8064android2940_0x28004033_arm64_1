package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class x implements n3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86449a;

    public x(p0 p0Var) {
        this.f86449a = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.n3
    public void a(boolean z16) {
        p0 p0Var = this.f86449a;
        if (z16) {
            p0Var.f86337m = o0.CONFIRM_BAR_CLICKED;
        }
        p0.j(p0Var);
        p0Var.f86337m = null;
    }
}
