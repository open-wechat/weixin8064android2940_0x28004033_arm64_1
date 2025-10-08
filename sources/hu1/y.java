package hu1;

import vj.m7;

/* loaded from: classes9.dex */
public final class y extends m7 implements s {

    /* renamed from: g */
    public final String f265236g;

    public y(String productId) {
        kotlin.jvm.internal.o.g(productId, "productId");
        this.f265236g = productId;
    }

    @Override // hu1.s
    public boolean a() {
        return false;
    }

    @Override // hu1.s
    public p b() {
        return new z();
    }

    @Override // hu1.s
    public boolean isValid() {
        return this.f265236g.length() > 0;
    }
}
