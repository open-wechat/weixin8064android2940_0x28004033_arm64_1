package di3;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f211739a = new j();

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r13, int r14, long r15, wq4.hw2 r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: di3.j.a(java.lang.String, int, long, wq4.hw2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r16, int r17, int r18, hi3.m r19, boolean r20, java.lang.Long r21, com.tencent.mm.protobuf.g r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: di3.j.b(int, int, int, hi3.m, boolean, java.lang.Long, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(boolean r9, java.lang.String r10, com.tencent.mm.protobuf.g r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof di3.h
            if (r0 == 0) goto L13
            r0 = r12
            di3.h r0 = (di3.h) r0
            int r1 = r0.f211735f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f211735f = r1
            goto L18
        L13:
            di3.h r0 = new di3.h
            r0.<init>(r8, r12)
        L18:
            r5 = r0
            java.lang.Object r12 = r5.f211733d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f211735f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: ch0.j -> L28
            goto L89
        L28:
            r9 = move-exception
            goto L8c
        L2a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: ch0.j -> L28
            r1.<init>()     // Catch: ch0.j -> L28
            wq4.n01 r12 = new wq4.n01     // Catch: ch0.j -> L28
            r12.<init>()     // Catch: ch0.j -> L28
            if (r10 == 0) goto L45
            r3 = 2
            r12.set(r3, r10)     // Catch: ch0.j -> L28
        L45:
            r10 = 0
            if (r9 == 0) goto L4a
            r9 = r2
            goto L4b
        L4a:
            r9 = r10
        L4b:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)     // Catch: ch0.j -> L28
            r3 = 3
            r12.set(r3, r9)     // Catch: ch0.j -> L28
            if (r11 == 0) goto L59
            r9 = 4
            r12.set(r9, r11)     // Catch: ch0.j -> L28
        L59:
            com.tencent.mm.modelbase.l r9 = new com.tencent.mm.modelbase.l     // Catch: ch0.j -> L28
            r9.<init>()     // Catch: ch0.j -> L28
            r9.f66574a = r12     // Catch: ch0.j -> L28
            wq4.o01 r11 = new wq4.o01     // Catch: ch0.j -> L28
            r11.<init>()     // Catch: ch0.j -> L28
            r9.f66575b = r11     // Catch: ch0.j -> L28
            r11 = 21599(0x545f, float:3.0267E-41)
            r9.f66577d = r11     // Catch: ch0.j -> L28
            java.lang.String r11 = "/cgi-bin/micromsg-bin/findergetfavtemplatelist"
            r9.f66576c = r11     // Catch: ch0.j -> L28
            r9.f66578e = r10     // Catch: ch0.j -> L28
            r9.f66579f = r10     // Catch: ch0.j -> L28
            com.tencent.mm.modelbase.o r9 = r9.a()     // Catch: ch0.j -> L28
            r1.k(r9)     // Catch: ch0.j -> L28
            r9 = 10000(0x2710, double:4.9407E-320)
            r4 = 0
            r6 = 2
            r7 = 0
            r5.f211735f = r2     // Catch: ch0.j -> L28
            r2 = r9
            java.lang.Object r12 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: ch0.j -> L28
            if (r12 != r0) goto L89
            return r0
        L89:
            wq4.o01 r12 = (wq4.o01) r12     // Catch: ch0.j -> L28
            goto La0
        L8c:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "getFavTemplateListRep error >> "
            r10.<init>(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            java.lang.String r10 = "MicroMsg.ImproveCameraMassCgiHelper"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r10, r9, r12)
        La0:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: di3.j.c(boolean, java.lang.String, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof di3.i
            if (r0 == 0) goto L13
            r0 = r11
            di3.i r0 = (di3.i) r0
            int r1 = r0.f211738f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f211738f = r1
            goto L18
        L13:
            di3.i r0 = new di3.i
            r0.<init>(r9, r11)
        L18:
            r5 = r0
            java.lang.Object r11 = r5.f211736d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f211738f
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L7f
            goto L78
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L7f
            r1.<init>()     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.modelbase.l r11 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L7f
            r11.<init>()     // Catch: java.lang.Throwable -> L7f
            wq4.mf3 r3 = new wq4.mf3     // Catch: java.lang.Throwable -> L7f
            r3.<init>()     // Catch: java.lang.Throwable -> L7f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L7f
            r4 = 2
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L7f
            r11.f66574a = r3     // Catch: java.lang.Throwable -> L7f
            wq4.nf3 r10 = new wq4.nf3     // Catch: java.lang.Throwable -> L7f
            r10.<init>()     // Catch: java.lang.Throwable -> L7f
            r11.f66575b = r10     // Catch: java.lang.Throwable -> L7f
            r10 = 11538(0x2d12, float:1.6168E-41)
            r11.f66577d = r10     // Catch: java.lang.Throwable -> L7f
            java.lang.String r10 = "/cgi-bin/micromsg-bin/findertemplategetresource"
            r11.f66576c = r10     // Catch: java.lang.Throwable -> L7f
            r11.f66578e = r8     // Catch: java.lang.Throwable -> L7f
            r11.f66579f = r8     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.modelbase.o r10 = r11.a()     // Catch: java.lang.Throwable -> L7f
            r1.k(r10)     // Catch: java.lang.Throwable -> L7f
            r10 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f211738f = r2     // Catch: java.lang.Throwable -> L7f
            r2 = r10
            java.lang.Object r11 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7f
            if (r11 != r0) goto L78
            return r0
        L78:
            wq4.nf3 r11 = (wq4.nf3) r11     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r11)     // Catch: java.lang.Throwable -> L7f
            goto L8a
        L7f:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L8a:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 != 0) goto L91
            goto L9b
        L91:
            java.lang.String r10 = "getTemplateResource cgi error"
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.String r1 = "MicroMsg.ImproveCameraMassCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r11, r10, r0)
            r10 = 0
        L9b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: di3.j.d(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
