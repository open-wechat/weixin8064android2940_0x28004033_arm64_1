package wj5;

import kk5.z0;
import kk5.z2;
import ti5.j2;
import ti5.m2;
import ti5.o0;
import ti5.w0;

/* loaded from: classes14.dex */
public abstract class m {

    /* renamed from: a */
    public static final /* synthetic */ int f392529a = 0;

    static {
        sj5.b.l(new sj5.c("kotlin.jvm.JvmInline"));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(ti5.b r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            boolean r0 = r4 instanceof ti5.p1
            r1 = 0
            if (r0 == 0) goto L4c
            ti5.p1 r4 = (ti5.p1) r4
            wi5.d1 r4 = (wi5.d1) r4
            ti5.o1 r4 = r4.s0()
            java.lang.String r0 = "getCorrespondingProperty(...)"
            kotlin.jvm.internal.o.f(r4, r0)
            ti5.r1 r0 = r4.a0()
            r2 = 1
            if (r0 != 0) goto L48
            ti5.m r0 = r4.e()
            boolean r3 = r0 instanceof ti5.g
            if (r3 == 0) goto L29
            ti5.g r0 = (ti5.g) r0
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L43
            ti5.j2 r0 = r0.b0()
            if (r0 == 0) goto L43
            sj5.g r4 = r4.getName()
            java.lang.String r3 = "getName(...)"
            kotlin.jvm.internal.o.f(r4, r3)
            boolean r4 = r0.a(r4)
            if (r4 != r2) goto L43
            r4 = r2
            goto L44
        L43:
            r4 = r1
        L44:
            if (r4 == 0) goto L48
            r4 = r2
            goto L49
        L48:
            r4 = r1
        L49:
            if (r4 == 0) goto L4c
            r1 = r2
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.m.a(ti5.b):boolean");
    }

    public static final boolean b(ti5.m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<this>");
        return (mVar instanceof ti5.g) && (((ti5.g) mVar).b0() instanceof o0);
    }

    public static final boolean c(ti5.m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<this>");
        return (mVar instanceof ti5.g) && (((ti5.g) mVar).b0() instanceof w0);
    }

    public static final boolean d(m2 m2Var) {
        kotlin.jvm.internal.o.g(m2Var, "<this>");
        if (m2Var.a0() == null) {
            ti5.m mVarE = m2Var.e();
            sj5.g gVar = null;
            ti5.g gVar2 = mVarE instanceof ti5.g ? (ti5.g) mVarE : null;
            if (gVar2 != null) {
                int i16 = ak5.f.f4105a;
                j2 j2VarB0 = gVar2.b0();
                o0 o0Var = j2VarB0 instanceof o0 ? (o0) j2VarB0 : null;
                if (o0Var != null) {
                    gVar = o0Var.f364899a;
                }
            }
            if (kotlin.jvm.internal.o.b(gVar, m2Var.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e(ti5.m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<this>");
        return b(mVar) || c(mVar);
    }

    public static final boolean f(kk5.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ti5.j jVarI = o0Var.w0().i();
        if (jVarI != null) {
            return e(jVarI);
        }
        return false;
    }

    public static final boolean g(kk5.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ti5.j jVarI = o0Var.w0().i();
        if (jVarI != null) {
            return c(jVarI) && !z2.f(o0Var);
        }
        return false;
    }

    public static final kk5.o0 h(kk5.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ti5.j jVarI = o0Var.w0().i();
        ti5.g gVar = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
        if (gVar == null) {
            return null;
        }
        int i16 = ak5.f.f4105a;
        j2 j2VarB0 = gVar.b0();
        o0 o0Var2 = j2VarB0 instanceof o0 ? (o0) j2VarB0 : null;
        if (o0Var2 != null) {
            return (z0) o0Var2.f364900b;
        }
        return null;
    }
}
