package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class w implements p3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86445a;

    public w(p0 p0Var) {
        this.f86445a = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p3
    public boolean a(String str) {
        p0 p0Var = this.f86445a;
        if (p0Var.f86341q == null) {
            return true;
        }
        if ("[DELETE_EMOTION]".equalsIgnoreCase(str)) {
            p0Var.f86341q.m();
            return true;
        }
        p0Var.f86341q.i(str);
        return true;
    }
}
