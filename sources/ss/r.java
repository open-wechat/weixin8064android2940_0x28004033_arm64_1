package ss;

/* loaded from: classes7.dex */
public final class r extends h {
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        if (r11 == null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ss.h, qs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(qs.j r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.r.a(qs.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a7  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    @Override // ss.h, qs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(qs.j r27, kotlin.coroutines.Continuation r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.r.b(qs.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ss.h
    public String m() {
        return "MicroMsg.AppMsg.NestRecordSendApi";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(qs.j r23, xn4.w r24, xn4.w r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.r.r(qs.j, xn4.w, xn4.w, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(qs.j r19, xn4.w r20, int r21, kotlin.coroutines.Continuation r22) {
        /*
            r18 = this;
            r0 = r22
            boolean r1 = r0 instanceof ss.p
            if (r1 == 0) goto L17
            r1 = r0
            ss.p r1 = (ss.p) r1
            int r2 = r1.f358494n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f358494n = r2
            r12 = r18
            goto L1e
        L17:
            ss.p r1 = new ss.p
            r12 = r18
            r1.<init>(r12, r0)
        L1e:
            java.lang.Object r0 = r1.f358492i
            uh5.a r13 = uh5.a.f373049d
            int r2 = r1.f358494n
            r14 = 1
            if (r2 == 0) goto L49
            if (r2 != r14) goto L41
            java.lang.Object r2 = r1.f358491h
            kotlin.jvm.internal.f0 r2 = (kotlin.jvm.internal.f0) r2
            java.lang.Object r3 = r1.f358490g
            kotlin.jvm.internal.f0 r3 = (kotlin.jvm.internal.f0) r3
            java.lang.Object r4 = r1.f358489f
            kotlin.jvm.internal.f0 r4 = (kotlin.jvm.internal.f0) r4
            java.lang.Object r5 = r1.f358488e
            i73.q r5 = (i73.q) r5
            java.lang.Object r1 = r1.f358487d
            qs.j r1 = (qs.j) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L98
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            kotlin.ResultKt.throwOnFailure(r0)
            i73.q r0 = new i73.q
            r2 = 0
            r0.<init>(r2)
            kotlin.jvm.internal.f0 r15 = new kotlin.jvm.internal.f0
            r15.<init>()
            kotlin.jvm.internal.f0 r11 = new kotlin.jvm.internal.f0
            r11.<init>()
            kotlin.jvm.internal.f0 r10 = new kotlin.jvm.internal.f0
            r10.<init>()
            ss.q r9 = new ss.q
            r16 = 0
            r2 = r9
            r3 = r20
            r4 = r19
            r5 = r18
            r6 = r21
            r7 = r15
            r8 = r11
            r17 = r9
            r9 = r10
            r14 = r10
            r10 = r0
            r12 = r11
            r11 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r2 = r19
            r1.f358487d = r2
            r1.f358488e = r0
            r1.f358489f = r15
            r1.f358490g = r12
            r1.f358491h = r14
            r3 = 1
            r1.f358494n = r3
            r3 = r17
            java.lang.Object r1 = r3.invoke(r1)
            if (r1 != r13) goto L93
            return r13
        L93:
            r5 = r0
            r1 = r2
            r3 = r12
            r2 = r14
            r4 = r15
        L98:
            java.util.Map r0 = r1.f339438g
            int r4 = r4.f292775d
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
            java.lang.String r4 = "need_cdn_count"
            r0.put(r4, r6)
            java.util.Map r0 = r1.f339438g
            int r1 = r3.f292775d
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r1)
            java.lang.String r1 = "check_cdn_success"
            r0.put(r1, r3)
            int r1 = r2.f292775d
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            java.lang.String r1 = "up_cdn_success"
            r0.put(r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ss.r.s(qs.j, xn4.w, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
