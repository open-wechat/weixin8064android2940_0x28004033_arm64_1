package lj5;

import ti5.v1;

/* loaded from: classes14.dex */
public abstract class w0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(ti5.n0 r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
        /*
            r6 = r5 & 1
            r0 = 1
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.o.g(r2, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r4 == 0) goto L31
            boolean r4 = r2 instanceof ti5.l
            if (r4 == 0) goto L1e
            java.lang.String r4 = "<init>"
            goto L2e
        L1e:
            r4 = r2
            wi5.v r4 = (wi5.v) r4
            sj5.g r4 = r4.getName()
            java.lang.String r4 = r4.h()
            java.lang.String r6 = "asString(...)"
            kotlin.jvm.internal.o.f(r4, r6)
        L2e:
            r5.append(r4)
        L31:
            java.lang.String r4 = "("
            r5.append(r4)
            ti5.r1 r4 = r2.a0()
            java.lang.String r6 = "getType(...)"
            if (r4 == 0) goto L4e
            wi5.g r4 = (wi5.g) r4
            kk5.o0 r4 = r4.getType()
            kotlin.jvm.internal.o.f(r4, r6)
            lj5.f0 r4 = c(r4)
            r5.append(r4)
        L4e:
            java.util.List r4 = r2.V()
            java.util.Iterator r4 = r4.iterator()
        L56:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r4.next()
            ti5.l2 r1 = (ti5.l2) r1
            wi5.t1 r1 = (wi5.t1) r1
            kk5.o0 r1 = r1.getType()
            kotlin.jvm.internal.o.f(r1, r6)
            lj5.f0 r1 = c(r1)
            r5.append(r1)
            goto L56
        L73:
            java.lang.String r4 = ")"
            r5.append(r4)
            if (r3 == 0) goto Lb9
            boolean r3 = r2 instanceof ti5.l
            if (r3 == 0) goto L7f
            goto La3
        L7f:
            kk5.o0 r3 = r2.getReturnType()
            kotlin.jvm.internal.o.d(r3)
            sj5.g r4 = qi5.o.f337498e
            sj5.e r4 = qi5.w.f337534e
            boolean r3 = qi5.o.E(r3, r4)
            if (r3 == 0) goto La2
            kk5.o0 r3 = r2.getReturnType()
            kotlin.jvm.internal.o.d(r3)
            boolean r3 = kk5.z2.f(r3)
            if (r3 != 0) goto La2
            boolean r3 = r2 instanceof ti5.p1
            if (r3 != 0) goto La2
            goto La3
        La2:
            r0 = 0
        La3:
            if (r0 == 0) goto Lab
            java.lang.String r2 = "V"
            r5.append(r2)
            goto Lb9
        Lab:
            kk5.o0 r2 = r2.getReturnType()
            kotlin.jvm.internal.o.d(r2)
            lj5.f0 r2 = c(r2)
            r5.append(r2)
        Lb9:
            java.lang.String r2 = r5.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.w0.a(ti5.n0, boolean, boolean, int, java.lang.Object):java.lang.String");
    }

    public static final String b(ti5.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        a1 a1Var = a1.f298408a;
        if (wj5.i.p(bVar)) {
            return null;
        }
        ti5.m mVarE = bVar.e();
        ti5.g gVar = mVarE instanceof ti5.g ? (ti5.g) mVarE : null;
        if (gVar == null || gVar.getName().f356878e) {
            return null;
        }
        ti5.b bVarA = bVar.a();
        v1 v1Var = bVarA instanceof v1 ? (v1) bVarA : null;
        if (v1Var == null) {
            return null;
        }
        return v0.a(a1Var, gVar, a(v1Var, false, false, 3, null));
    }

    public static final f0 c(kk5.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        h0 h0Var = h0.f298444a;
        d1 d1Var = d1.f298421k;
        c1 c1Var = c1.f298417a;
        int i16 = tk5.l.f365336a;
        return (f0) u.b(o0Var, h0Var, d1Var, c1Var, null, tk5.k.f365335d);
    }
}
