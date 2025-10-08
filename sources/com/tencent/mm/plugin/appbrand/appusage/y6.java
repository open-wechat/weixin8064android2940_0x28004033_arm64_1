package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f72251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(a7 a7Var) {
        super(0);
        this.f72251d = a7Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f72251d.f71982g.getAndSet(false) && !this.f72251d.f71980e) {
            a7 a7Var = this.f72251d;
            if (a7Var.f71981f) {
                a7Var.f71981f = false;
                ah0.v.N(a7Var.f71979d, new z6(a7Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
