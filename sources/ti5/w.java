package ti5;

/* loaded from: classes14.dex */
public final class w extends r {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "what";
        } else if (i16 != 2) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "from";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
        if (i16 == 1 || i16 == 2) {
            objArr[2] = "isVisible";
        } else {
            objArr[2] = "hasContainingSourceFile";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ti5.m, ti5.q] */
    /* JADX WARN: Type inference failed for: r5v2, types: [ti5.m] */
    /* JADX WARN: Type inference failed for: r5v3, types: [ti5.m] */
    /* JADX WARN: Type inference failed for: r5v5, types: [ti5.m] */
    @Override // ti5.g0
    public boolean a(ek5.g gVar, q qVar, m mVar, boolean z16) {
        if (qVar == 0) {
            b(1);
            throw null;
        }
        if (mVar == null) {
            b(2);
            throw null;
        }
        if (wj5.i.u(qVar)) {
            if (mVar == null) {
                b(0);
                throw null;
            }
            if (wj5.i.f(mVar) != z1.f364937a) {
                return f0.d(qVar, mVar);
            }
        }
        if (qVar instanceof l) {
            k kVarE = ((l) qVar).e();
            if (z16 && wj5.i.r(kVarE) && wj5.i.u(kVarE) && (mVar instanceof l) && wj5.i.u(mVar.e()) && f0.d(qVar, mVar)) {
                return true;
            }
        }
        while (qVar != 0) {
            qVar = qVar.e();
            if (((qVar instanceof g) && !wj5.i.m(qVar)) || (qVar instanceof d1)) {
                break;
            }
        }
        if (qVar == 0) {
            return false;
        }
        while (mVar != null) {
            if (qVar == mVar) {
                return true;
            }
            if (mVar instanceof d1) {
                return (qVar instanceof d1) && ((wi5.z0) qVar).f392461h.equals(((wi5.z0) ((d1) mVar)).f392461h) && wj5.i.d(mVar).equals(wj5.i.d(qVar));
            }
            mVar = mVar.e();
        }
        return false;
    }
}
