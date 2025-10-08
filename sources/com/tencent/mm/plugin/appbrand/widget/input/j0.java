package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class j0 implements de1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86244a;

    public j0(p0 p0Var) {
        this.f86244a = p0Var;
    }

    @Override // de1.c
    public void a() {
        p0 p0Var = this.f86244a;
        d4 d4Var = p0Var.f86341q;
        if (d4Var == null) {
            return;
        }
        d4Var.getEditableText();
        p0Var.f86349y.a(p0Var.f86341q.getEditableText(), false);
    }
}
