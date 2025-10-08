package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class i8 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f73926d;

    public i8(j8 j8Var) {
        this.f73926d = j8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!this.f73926d.f74061d) {
            try {
                j8 j8Var = this.f73926d;
                j8Var.f74060c = k6.W1(j8Var.f74062e, j8Var, j8Var.f74059b);
            } catch (NullPointerException e16) {
                if (!this.f73926d.f74062e.q0()) {
                    throw e16;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
