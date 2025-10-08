package j1;

/* loaded from: classes12.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f275676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1.a f275678f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(k3 k3Var, int i16, k1.a aVar) {
        super(1);
        this.f275676d = k3Var;
        this.f275677e = i16;
        this.f275678f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k1.b bVar;
        k1.b bVar2;
        f1 composition = (f1) obj;
        kotlin.jvm.internal.o.g(composition, "composition");
        k3 k3Var = this.f275676d;
        int i16 = k3Var.f275698e;
        int i17 = this.f275677e;
        if (i16 == i17) {
            k1.a aVar = k3Var.f275699f;
            k1.a aVar2 = this.f275678f;
            if (kotlin.jvm.internal.o.b(aVar2, aVar) && (composition instanceof j1)) {
                int i18 = aVar2.f285520a;
                int i19 = 0;
                for (int i26 = 0; i26 < i18; i26++) {
                    Object obj2 = aVar2.f285521b[i26];
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                    }
                    int i27 = aVar2.f285522c[i26];
                    boolean z16 = i27 != i17;
                    if (z16) {
                        ((j1) composition).f275662m.c(obj2, k3Var);
                        x1 x1Var = obj2 instanceof x1 ? (x1) obj2 : null;
                        if (x1Var != null && (bVar = k3Var.f275700g) != null) {
                            int iA = bVar.a(x1Var);
                            if (iA >= 0) {
                                int i28 = bVar.f285525c;
                                Object[] objArr = bVar.f285523a;
                                Object[] objArr2 = bVar.f285524b;
                                int i29 = iA + 1;
                                ph5.v.k(objArr, objArr, iA, i29, i28);
                                ph5.v.k(objArr2, objArr2, iA, i29, i28);
                                int i36 = i28 - 1;
                                bVar2 = null;
                                objArr[i36] = null;
                                objArr2[i36] = null;
                                bVar.f285525c = i36;
                            } else {
                                bVar2 = null;
                            }
                            if (bVar.f285525c == 0) {
                                k3Var.f275700g = bVar2;
                            }
                        }
                    }
                    if (!z16) {
                        if (i19 != i26) {
                            aVar2.f285521b[i19] = obj2;
                            aVar2.f285522c[i19] = i27;
                        }
                        i19++;
                    }
                }
                int i37 = aVar2.f285520a;
                for (int i38 = i19; i38 < i37; i38++) {
                    aVar2.f285521b[i38] = null;
                }
                aVar2.f285520a = i19;
                if (i19 == 0) {
                    k3Var.f275699f = null;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
