package ti5;

/* loaded from: classes14.dex */
public abstract class s {
    public static final j a(m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<this>");
        m mVarE = mVar.e();
        if (mVarE == null || (mVar instanceof d1)) {
            return null;
        }
        if (!(mVarE.e() instanceof d1)) {
            return a(mVarE);
        }
        if (mVarE instanceof j) {
            return (j) mVarE;
        }
        return null;
    }

    public static final g b(v0 v0Var, sj5.c fqName, bj5.a lookupLocation) {
        j jVarA;
        dk5.s sVarA;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(lookupLocation, "lookupLocation");
        if (fqName.d()) {
            return null;
        }
        sj5.c cVarE = fqName.e();
        kotlin.jvm.internal.o.f(cVarE, "parent(...)");
        dk5.s sVar = ((wi5.o0) v0Var.T(cVarE)).f392394m;
        sj5.g gVarF = fqName.f();
        kotlin.jvm.internal.o.f(gVarF, "shortName(...)");
        j jVarA2 = ((dk5.a) sVar).a(gVarF, lookupLocation);
        g gVar = jVarA2 instanceof g ? (g) jVarA2 : null;
        if (gVar != null) {
            return gVar;
        }
        sj5.c cVarE2 = fqName.e();
        kotlin.jvm.internal.o.f(cVarE2, "parent(...)");
        g gVarB = b(v0Var, cVarE2, lookupLocation);
        if (gVarB == null || (sVarA = gVarB.A()) == null) {
            jVarA = null;
        } else {
            sj5.g gVarF2 = fqName.f();
            kotlin.jvm.internal.o.f(gVarF2, "shortName(...)");
            jVarA = sVarA.a(gVarF2, lookupLocation);
        }
        if (jVarA instanceof g) {
            return (g) jVarA;
        }
        return null;
    }
}
