package f1;

/* loaded from: classes12.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(c5 c5Var) {
        super(1);
        this.f225437d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l lVar;
        oh5.f0 f0Var;
        int i16 = ((c3.k) obj).f19303a;
        g2 g2Var = this.f225437d.f224985m;
        g2Var.getClass();
        if (i16 == 7) {
            lVar = g2Var.a().f225079a;
        } else {
            if (i16 == 2) {
                lVar = g2Var.a().f225080b;
            } else {
                if (i16 == 6) {
                    lVar = g2Var.a().f225081c;
                } else {
                    if (i16 == 5) {
                        lVar = g2Var.a().f225082d;
                    } else {
                        if (i16 == 3) {
                            lVar = g2Var.a().f225083e;
                        } else {
                            if (i16 == 4) {
                                lVar = g2Var.a().f225084f;
                            } else {
                                if (!((i16 == 1) || i16 == 0)) {
                                    throw new IllegalStateException("invalid ImeAction".toString());
                                }
                                lVar = null;
                            }
                        }
                    }
                }
            }
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (lVar != null) {
            lVar.invoke(g2Var);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            if (i16 == 6) {
                y1.k kVar = g2Var.f225039b;
                if (kVar == null) {
                    kotlin.jvm.internal.o.o("focusManager");
                    throw null;
                }
                ((y1.m) kVar).b(1);
            } else {
                if (i16 == 5) {
                    y1.k kVar2 = g2Var.f225039b;
                    if (kVar2 == null) {
                        kotlin.jvm.internal.o.o("focusManager");
                        throw null;
                    }
                    ((y1.m) kVar2).b(2);
                }
            }
        }
        return f0Var2;
    }
}
