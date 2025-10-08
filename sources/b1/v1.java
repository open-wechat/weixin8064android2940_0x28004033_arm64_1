package b1;

/* loaded from: classes12.dex */
public final class v1 {

    /* renamed from: a */
    public final q f10837a;

    /* renamed from: b */
    public final androidx.compose.foundation.lazy.layout.r f10838b;

    /* renamed from: c */
    public final int f10839c;

    /* renamed from: d */
    public final j2 f10840d;

    public v1(q itemProvider, androidx.compose.foundation.lazy.layout.r measureScope, int i16, j2 measuredItemFactory) {
        kotlin.jvm.internal.o.g(itemProvider, "itemProvider");
        kotlin.jvm.internal.o.g(measureScope, "measureScope");
        kotlin.jvm.internal.o.g(measuredItemFactory, "measuredItemFactory");
        this.f10837a = itemProvider;
        this.f10838b = measureScope;
        this.f10839c = i16;
        this.f10840d = measuredItemFactory;
    }

    public final u1 a(int i16, int i17, long j16) {
        int i18;
        Object objC = ((s) this.f10837a).c(i16);
        o2.m1[] m1VarArrB = ((androidx.compose.foundation.lazy.layout.s) this.f10838b).b(i16, j16);
        if (i3.c.f(j16)) {
            i18 = i3.c.j(j16);
        } else {
            if (!i3.c.e(j16)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            i18 = i3.c.i(j16);
        }
        int i19 = i18;
        h0 h0Var = (h0) this.f10840d;
        h0Var.getClass();
        return new u1(i16, objC, h0Var.f10692d, i19, i17, h0Var.f10693e, ((androidx.compose.foundation.lazy.layout.s) h0Var.f10689a).getLayoutDirection(), h0Var.f10694f, h0Var.f10695g, m1VarArrB, h0Var.f10696h, i3.n.a(h0Var.f10690b, h0Var.f10691c), null);
    }
}
