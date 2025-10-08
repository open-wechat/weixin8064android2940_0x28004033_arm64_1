package eo0;

/* loaded from: classes12.dex */
public final class r implements ko0.f {

    /* renamed from: a, reason: collision with root package name */
    public final String f222426a;

    /* renamed from: b, reason: collision with root package name */
    public final l f222427b;

    /* renamed from: c, reason: collision with root package name */
    public final k f222428c;

    public r(String finderUserName, l subtitleCallback) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(subtitleCallback, "subtitleCallback");
        this.f222426a = finderUserName;
        this.f222427b = subtitleCallback;
        this.f222428c = new k(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(ko0.c r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof eo0.q
            if (r0 == 0) goto L13
            r0 = r8
            eo0.q r0 = (eo0.q) r0
            int r1 = r0.f222425g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f222425g = r1
            goto L18
        L13:
            eo0.q r0 = new eo0.q
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f222423e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f222425g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f222422d
            ko0.c r7 = (ko0.c) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "submitTask: groupID "
            r8.<init>(r2)
            java.lang.String r2 = r7.f291757a
            r8.append(r2)
            java.lang.String r2 = " taskID "
            r8.append(r2)
            java.lang.String r2 = r7.f291758b
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r2 = 0
            java.lang.String r4 = "VideoSubtitleCgiTaskExecutor"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r2)
            ko0.r r8 = r7.f291759c
            ko0.a r8 = (ko0.a) r8
            r0.f222422d = r7
            r0.f222425g = r3
            java.lang.Object r8 = r6.d(r8, r0)
            if (r8 != r1) goto L65
            return r1
        L65:
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r8 = (com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo) r8
            ko0.b r0 = new ko0.b
            ko0.r r1 = r7.f291759c
            r2 = r1
            ko0.a r2 = (ko0.a) r2
            long r4 = r2.f291750b
            ko0.a r1 = (ko0.a) r1
            float r1 = r1.f291751c
            r0.<init>(r8, r4, r1)
            ko0.e r1 = new ko0.e
            if (r8 != 0) goto L7c
            goto L7d
        L7c:
            r3 = 0
        L7d:
            r1.<init>(r7, r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.r.a(ko0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ko0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(java.lang.String r12, ko0.e r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof eo0.n
            if (r0 == 0) goto L13
            r0 = r14
            eo0.n r0 = (eo0.n) r0
            int r1 = r0.f222410h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f222410h = r1
            goto L18
        L13:
            eo0.n r0 = new eo0.n
            r0.<init>(r11, r14)
        L18:
            r8 = r0
            java.lang.Object r14 = r8.f222408f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f222410h
            r9 = 0
            r10 = 1
            if (r1 == 0) goto L39
            if (r1 != r10) goto L31
            java.lang.Object r12 = r8.f222407e
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r8.f222406d
            eo0.r r13 = (eo0.r) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L88
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            ko0.s r14 = r13.f291763b
            ko0.b r14 = (ko0.b) r14
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r1 = r14.f291754a
            if (r1 != 0) goto L54
            java.lang.String r13 = "VideoSubtitleCgiTaskExecutor"
            java.lang.String r14 = "queryGroupResult: responseInfo  == null"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r13, r14, r0)
            eo0.k r13 = r11.f222428c
            r13.a(r12, r0)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L54:
            java.nio.ByteBuffer r1 = r1.f29986d
            r1.rewind()
            int r2 = r1.remaining()
            byte[] r3 = new byte[r2]
            r1.get(r3)
            com.tencent.mm.protobuf.g r4 = new com.tencent.mm.protobuf.g
            r4.<init>(r3, r9, r2)
            ko0.c r13 = r13.f291762a
            ko0.r r13 = r13.f291759c
            ko0.a r13 = (ko0.a) r13
            java.lang.String r2 = r13.f291749a
            com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo r13 = r14.f291754a
            int r13 = r13.f29985c
            long r5 = r14.f291755b
            float r7 = r14.f291756c
            r8.f222406d = r11
            r8.f222407e = r12
            r8.f222410h = r10
            r1 = r11
            r3 = r4
            r4 = r13
            java.lang.Object r14 = r1.e(r2, r3, r4, r5, r7, r8)
            if (r14 != r0) goto L87
            return r0
        L87:
            r13 = r11
        L88:
            wq4.o34 r14 = (wq4.o34) r14
            eo0.k r13 = r13.f222428c
            r13.a(r12, r14)
            if (r14 == 0) goto L92
            r9 = r10
        L92:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r9)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.r.b(java.lang.String, ko0.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b4  */
    /* JADX WARN: Type inference failed for: r5v10, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r28, com.tencent.mm.protobuf.g r29, long r30, float r32, kotlin.coroutines.Continuation r33) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.r.c(java.lang.String, com.tencent.mm.protobuf.g, long, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ko0.f
    public void cancel() {
        this.f222428c.onCancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(ko0.a r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.r.d(ko0.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r9, com.tencent.mm.protobuf.g r10, int r11, long r12, float r14, kotlin.coroutines.Continuation r15) {
        /*
            r8 = this;
            boolean r0 = r15 instanceof eo0.p
            if (r0 == 0) goto L13
            r0 = r15
            eo0.p r0 = (eo0.p) r0
            int r1 = r0.f222421n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f222421n = r1
            goto L18
        L13:
            eo0.p r0 = new eo0.p
            r0.<init>(r8, r15)
        L18:
            r15 = r0
            java.lang.Object r0 = r15.f222419i
            uh5.a r1 = uh5.a.f373049d
            int r2 = r15.f222421n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r0)
            goto L76
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            float r14 = r15.f222418h
            long r12 = r15.f222417g
            java.lang.Object r9 = r15.f222416f
            r10 = r9
            com.tencent.mm.protobuf.g r10 = (com.tencent.mm.protobuf.g) r10
            java.lang.Object r9 = r15.f222415e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r11 = r15.f222414d
            eo0.r r11 = (eo0.r) r11
            kotlin.ResultKt.throwOnFailure(r0)
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
            goto L66
        L4c:
            kotlin.ResultKt.throwOnFailure(r0)
            long r5 = (long) r11
            r15.f222414d = r8
            r15.f222415e = r9
            r15.f222416f = r10
            r15.f222417g = r12
            r15.f222418h = r14
            r15.f222421n = r4
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r5, r15)
            if (r11 != r1) goto L63
            return r1
        L63:
            r11 = r10
            r10 = r9
            r9 = r8
        L66:
            r0 = 0
            r15.f222414d = r0
            r15.f222415e = r0
            r15.f222416f = r0
            r15.f222421n = r3
            java.lang.Object r0 = r9.c(r10, r11, r12, r14, r15)
            if (r0 != r1) goto L76
            return r1
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: eo0.r.e(java.lang.String, com.tencent.mm.protobuf.g, int, long, float, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
