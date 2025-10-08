package k2;

import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a */
    public di5.a f285723a = new b(this);

    /* renamed from: b */
    public x0 f285724b;

    /* renamed from: c */
    public a f285725c;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r8, long r10, kotlin.coroutines.Continuation r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof k2.c
            if (r0 == 0) goto L13
            r0 = r12
            k2.c r0 = (k2.c) r0
            int r1 = r0.f285719f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f285719f = r1
            goto L18
        L13:
            k2.c r0 = new k2.c
            r0.<init>(r7, r12)
        L18:
            r6 = r0
            java.lang.Object r12 = r6.f285717d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f285719f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r12)
            goto L42
        L28:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            kotlin.ResultKt.throwOnFailure(r12)
            k2.a r1 = r7.f285725c
            if (r1 == 0) goto L47
            r6.f285719f = r2
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.a(r2, r4, r6)
            if (r12 != r0) goto L42
            return r0
        L42:
            i3.w r12 = (i3.w) r12
            long r8 = r12.f266522a
            goto L4b
        L47:
            int r8 = i3.w.f266521c
            long r8 = i3.w.f266520b
        L4b:
            i3.w r10 = new i3.w
            r10.<init>(r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.e.a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long b(long j16, long j17, int i16) {
        a aVar = this.f285725c;
        if (aVar != null) {
            return aVar.b(j16, j17, i16);
        }
        int i17 = z1.e.f441010e;
        return z1.e.f441007b;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof k2.d
            if (r0 == 0) goto L13
            r0 = r7
            k2.d r0 = (k2.d) r0
            int r1 = r0.f285722f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f285722f = r1
            goto L18
        L13:
            k2.d r0 = new k2.d
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f285720d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f285722f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            k2.a r7 = r4.f285725c
            if (r7 == 0) goto L44
            r0.f285722f = r3
            java.lang.Object r7 = r7.c(r5, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            i3.w r7 = (i3.w) r7
            long r5 = r7.f266522a
            goto L48
        L44:
            int r5 = i3.w.f266521c
            long r5 = i3.w.f266520b
        L48:
            i3.w r7 = new i3.w
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.e.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final x0 d() {
        x0 x0Var = (x0) this.f285723a.invoke();
        if (x0Var != null) {
            return x0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
