package p23;

import q23.h1;

/* loaded from: classes8.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f323916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(a1 a1Var) {
        super(0);
        this.f323916d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = this.f323916d.f323783f;
        if (h1Var != null) {
            return new m23.c(h1Var.f332557e);
        }
        kotlin.jvm.internal.o.o("server");
        throw null;
    }
}
