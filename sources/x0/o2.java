package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class o2 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(x0.f3 r7, float r8, v0.o r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof x0.l2
            if (r0 == 0) goto L13
            r0 = r10
            x0.l2 r0 = (x0.l2) r0
            int r1 = r0.f418852f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418852f = r1
            goto L18
        L13:
            x0.l2 r0 = new x0.l2
            r0.<init>(r10)
        L18:
            r4 = r0
            java.lang.Object r10 = r4.f418851e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f418852f
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r7 = r4.f418850d
            kotlin.jvm.internal.e0 r7 = (kotlin.jvm.internal.e0) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L55
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.e0 r10 = new kotlin.jvm.internal.e0
            r10.<init>()
            r3 = 0
            x0.n2 r5 = new x0.n2
            r1 = 0
            r5.<init>(r8, r9, r10, r1)
            r8 = 1
            r6 = 0
            r4.f418850d = r10
            r4.f418852f = r2
            r1 = r7
            r2 = r3
            r3 = r5
            r5 = r8
            java.lang.Object r7 = x0.e3.a(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L54
            return r0
        L54:
            r7 = r10
        L55:
            float r7 = r7.f292774d
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.o2.a(x0.f3, float, v0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b(f3 f3Var, float f16, v0.o oVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            oVar = v0.p.c(0.0f, 0.0f, null, 7, null);
        }
        return a(f3Var, f16, oVar, continuation);
    }
}
