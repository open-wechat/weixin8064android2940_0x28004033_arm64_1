package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m6 f79887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(m6 m6Var) {
        super(0);
        this.f79887d = m6Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m6 m6Var = this.f79887d;
        sb6.append(m6Var.h().toString());
        sb6.append("|ver:");
        sb6.append(m6Var.f79904h);
        return sb6.toString();
    }
}
