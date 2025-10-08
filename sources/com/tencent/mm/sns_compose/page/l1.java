package com.tencent.mm.sns_compose.page;

import z4.b4;
import z4.c4;

/* loaded from: classes4.dex */
public final class l1 extends b4 {
    @Override // z4.b4
    public Object a(c4 state) {
        kotlin.jvm.internal.o.g(state, "state");
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // z4.b4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(z4.x3 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.tencent.mm.sns_compose.page.k1
            if (r0 == 0) goto L13
            r0 = r10
            com.tencent.mm.sns_compose.page.k1 r0 = (com.tencent.mm.sns_compose.page.k1) r0
            int r1 = r0.f183034g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f183034g = r1
            goto L18
        L13:
            com.tencent.mm.sns_compose.page.k1 r0 = new com.tencent.mm.sns_compose.page.k1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f183032e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f183034g
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            long r0 = r0.f183031d
            kotlin.ResultKt.throwOnFailure(r10)
            goto L55
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r9 = r9.a()
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L41
            long r9 = r9.longValue()
            goto L43
        L41:
            r9 = -1
        L43:
            hu4.b r2 = hu4.b.f265249a
            r0.f183031d = r9
            r0.f183034g = r3
            r3 = 40
            java.lang.Object r0 = r2.k(r9, r3, r0)
            if (r0 != r1) goto L52
            return r1
        L52:
            r6 = r9
            r10 = r0
            r0 = r6
        L55:
            iu4.k r10 = (iu4.k) r10
            boolean r9 = r10 instanceof iu4.j
            java.lang.String r2 = "DemoDataSource"
            r3 = 0
            if (r9 == 0) goto L99
            iu4.j r10 = (iu4.j) r10
            java.lang.Object r9 = r10.f272569a
            iu4.h r9 = (iu4.h) r9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r4 = "ok curKey: "
            r10.<init>(r4)
            r10.append(r0)
            java.lang.String r0 = ", nextKey: "
            r10.append(r0)
            long r0 = r9.f272567c
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r3)
            java.util.List r10 = r9.f272565a
            boolean r0 = r9.f272566b
            if (r0 == 0) goto L93
            z4.z3 r0 = new z4.z3
            java.lang.Long r1 = new java.lang.Long
            long r4 = r9.f272567c
            r1.<init>(r4)
            r0.<init>(r10, r3, r1)
            goto La5
        L93:
            z4.z3 r0 = new z4.z3
            r0.<init>(r10, r3, r3)
            goto La5
        L99:
            java.lang.String r9 = "error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r3)
            z4.z3 r0 = new z4.z3
            ph5.p0 r9 = ph5.p0.f327427d
            r0.<init>(r9, r3, r3)
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sns_compose.page.l1.b(z4.x3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
