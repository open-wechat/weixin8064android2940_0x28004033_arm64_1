package c1;

/* loaded from: classes12.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final k1.i f18991a = new k1.i(new l[16], 0);

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0095, code lost:
    
        if (r14 >= r2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        if (r6 != r1) goto L37;
     */
    /* JADX WARN: Path cross not found for [B:25:0x006e, B:34:0x0090], limit reached: 38 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(z1.g r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof c1.g
            if (r0 == 0) goto L13
            r0 = r15
            c1.g r0 = (c1.g) r0
            int r1 = r0.f18990m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18990m = r1
            goto L18
        L13:
            c1.g r0 = new c1.g
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f18988h
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f18990m
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            int r14 = r0.f18987g
            int r2 = r0.f18986f
            java.lang.Object r5 = r0.f18985e
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object r6 = r0.f18984d
            z1.g r6 = (z1.g) r6
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r6
            goto L94
        L36:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3e:
            kotlin.ResultKt.throwOnFailure(r15)
            k1.i r15 = r13.f18991a
            int r2 = r15.f285542f
            if (r2 <= 0) goto L97
            java.lang.Object[] r15 = r15.f285540d
            r5 = 0
            r12 = r15
            r15 = r14
            r14 = r5
            r5 = r12
        L4e:
            r6 = r5[r14]
            c1.l r6 = (c1.l) r6
            r0.f18984d = r15
            r0.f18985e = r5
            r0.f18986f = r2
            r0.f18987g = r14
            r0.f18990m = r4
            o2.z r7 = r6.f18981f
            if (r7 == 0) goto L6a
            r8 = r7
            q2.c1 r8 = (q2.c1) r8
            boolean r8 = r8.m0()
            if (r8 == 0) goto L6a
            goto L6b
        L6a:
            r7 = 0
        L6b:
            if (r7 != 0) goto L6e
            goto L90
        L6e:
            if (r15 != 0) goto L80
            r8 = r7
            q2.c1 r8 = (q2.c1) r8
            long r8 = r8.f316014f
            long r8 = i3.r.b(r8)
            long r10 = z1.e.f441007b
            z1.g r8 = z1.h.a(r10, r8)
            goto L81
        L80:
            r8 = r15
        L81:
            c1.e r9 = r6.f18980e
            if (r9 != 0) goto L87
            c1.e r9 = r6.f18979d
        L87:
            java.lang.Object r6 = r9.a(r8, r7, r0)
            uh5.a r7 = uh5.a.f373049d
            if (r6 != r7) goto L90
            goto L91
        L90:
            r6 = r3
        L91:
            if (r6 != r1) goto L94
            return r1
        L94:
            int r14 = r14 + r4
            if (r14 < r2) goto L4e
        L97:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.h.a(z1.g, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
