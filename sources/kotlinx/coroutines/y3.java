package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class y3 {
    public static final Object a(w3 w3Var, di5.p pVar) throws Throwable {
        Object d0Var;
        Object objU;
        w3Var.N(new t1(j1.d(w3Var.f293146f.getContext()).k(w3Var.f293344g, w3Var, w3Var.f292787e)));
        try {
            kotlin.jvm.internal.m0.e(pVar, 2);
            d0Var = pVar.invoke(w3Var, w3Var);
        } catch (Throwable th6) {
            d0Var = new d0(th6, false, 2, null);
        }
        uh5.a aVar = uh5.a.f373049d;
        if (d0Var == aVar || (objU = w3Var.U(d0Var)) == c3.f292812b) {
            return aVar;
        }
        if (objU instanceof d0) {
            Throwable th7 = ((d0) objU).f292820a;
            if (((th7 instanceof v3) && ((v3) th7).f293338d == w3Var) ? false : true) {
                throw th7;
            }
            if (d0Var instanceof d0) {
                throw ((d0) d0Var).f292820a;
            }
        } else {
            d0Var = c3.a(objU);
        }
        return d0Var;
    }

    public static final Object b(long j16, di5.p pVar, Continuation continuation) throws Throwable {
        if (j16 <= 0) {
            throw new v3("Timed out immediately", null);
        }
        Object objA = a(new w3(j16, continuation), pVar);
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(long r7, di5.p r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.x3
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.x3 r0 = (kotlinx.coroutines.x3) r0
            int r1 = r0.f293354g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293354g = r1
            goto L18
        L13:
            kotlinx.coroutines.x3 r0 = new kotlinx.coroutines.x3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f293353f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293354g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.f293352e
            kotlin.jvm.internal.h0 r7 = (kotlin.jvm.internal.h0) r7
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: kotlinx.coroutines.v3 -> L2c
            goto L59
        L2c:
            r8 = move-exception
            goto L5d
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L40
            return r3
        L40:
            kotlin.jvm.internal.h0 r10 = new kotlin.jvm.internal.h0
            r10.<init>()
            r0.f293351d = r9     // Catch: kotlinx.coroutines.v3 -> L5a
            r0.f293352e = r10     // Catch: kotlinx.coroutines.v3 -> L5a
            r0.f293354g = r4     // Catch: kotlinx.coroutines.v3 -> L5a
            kotlinx.coroutines.w3 r2 = new kotlinx.coroutines.w3     // Catch: kotlinx.coroutines.v3 -> L5a
            r2.<init>(r7, r0)     // Catch: kotlinx.coroutines.v3 -> L5a
            r10.f292782d = r2     // Catch: kotlinx.coroutines.v3 -> L5a
            java.lang.Object r10 = a(r2, r9)     // Catch: kotlinx.coroutines.v3 -> L5a
            if (r10 != r1) goto L59
            return r1
        L59:
            return r10
        L5a:
            r7 = move-exception
            r8 = r7
            r7 = r10
        L5d:
            kotlinx.coroutines.q2 r9 = r8.f293338d
            java.lang.Object r7 = r7.f292782d
            if (r9 != r7) goto L64
            return r3
        L64:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.y3.c(long, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
