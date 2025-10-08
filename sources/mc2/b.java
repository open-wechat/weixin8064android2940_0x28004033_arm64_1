package mc2;

import jq1.f;

/* loaded from: classes2.dex */
public final class b extends f {
    public b(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        super(sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof mc2.a
            if (r0 == 0) goto L13
            r0 = r5
            mc2.a r0 = (mc2.a) r0
            int r1 = r0.f303839g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f303839g = r1
            goto L18
        L13:
            mc2.a r0 = new mc2.a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f303837e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f303839g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f303836d
            mc2.b r0 = (mc2.b) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L49
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.e1 r5 = r4.f282110d
            if (r5 == 0) goto L3d
            r5.a()
        L3d:
            r0.f303836d = r4
            r0.f303839g = r3
            java.lang.Object r5 = jq1.f.f(r4, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            r0 = r4
        L49:
            com.tencent.mm.modelbase.f r5 = (com.tencent.mm.modelbase.f) r5
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestCache: errType = "
            r0.<init>(r1)
            r1 = 0
            if (r5 == 0) goto L60
            int r2 = r5.f66520a
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L61
        L60:
            r3 = r1
        L61:
            r0.append(r3)
            java.lang.String r2 = ", errCode="
            r0.append(r2)
            if (r5 == 0) goto L73
            int r2 = r5.f66521b
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L74
        L73:
            r3 = r1
        L74:
            r0.append(r3)
            java.lang.String r2 = ", cache="
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "LivePersonalCenterCache"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: mc2.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
