package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class f0 extends r1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f86184d;

    public f0(p0 p0Var) {
        this.f86184d = p0Var;
    }

    @Override // a45.e
    public void z0(String str) {
        p0 p0Var = this.f86184d;
        d4 d4Var = p0Var.f86341q;
        if (d4Var != null) {
            try {
                p0Var.f86349y.a(d4Var.getEditableText(), false);
            } catch (Exception unused) {
            }
        }
    }
}
