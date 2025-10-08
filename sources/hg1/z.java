package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f261454a = new z();

    public static /* synthetic */ Object b(z zVar, int i16, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.protobuf.f fVar2, di5.p pVar, Continuation continuation, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            pVar = null;
        }
        return zVar.a(i16, str, fVar, fVar2, pVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r5, java.lang.String r6, com.tencent.mm.protobuf.f r7, com.tencent.mm.protobuf.f r8, di5.p r9, kotlin.coroutines.Continuation r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof hg1.k
            if (r0 == 0) goto L13
            r0 = r10
            hg1.k r0 = (hg1.k) r0
            int r1 = r0.f261381h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261381h = r1
            goto L18
        L13:
            hg1.k r0 = new hg1.k
            r0.<init>(r4, r10)
        L18:
            java.lang.Object r10 = r0.f261379f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f261381h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r5 = r0.f261377d
            java.lang.Object r6 = r0.f261378e
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L63
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.modelbase.l r10 = new com.tencent.mm.modelbase.l
            r10.<init>()
            r10.f66577d = r5
            r10.f66576c = r6
            r10.f66574a = r7
            r10.f66575b = r8
            com.tencent.mm.modelbase.o r7 = r10.a()
            com.tencent.mm.modelbase.i r8 = new com.tencent.mm.modelbase.i
            r8.<init>()
            r8.k(r7)
            if (r9 == 0) goto L56
            r9.invoke(r7, r8)
        L56:
            r0.f261378e = r6
            r0.f261377d = r5
            r0.f261381h = r3
            java.lang.Object r10 = ch0.h.b(r8, r0)
            if (r10 != r1) goto L63
            return r1
        L63:
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "funcId="
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r5 = ", uri="
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = ", errType="
            r7.append(r5)
            int r5 = r10.f66520a
            r7.append(r5)
            java.lang.String r5 = ", errCode="
            r7.append(r5)
            int r5 = r10.f66521b
            r7.append(r5)
            java.lang.String r5 = ", errMsg="
            r7.append(r5)
            java.lang.String r5 = r10.f66522c
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6 = 0
            java.lang.String r7 = "MM.Backup.BackupCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r6)
            hg1.j r5 = new hg1.j
            com.tencent.mm.protobuf.f r6 = r10.f66523d
            int r7 = r10.f66520a
            int r8 = r10.f66521b
            java.lang.String r9 = r10.f66522c
            if (r9 != 0) goto Lad
            java.lang.String r9 = ""
        Lad:
            r5.<init>(r6, r7, r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hg1.z.a(int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.protobuf.f, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(gf5.l1 r9, byte[] r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof hg1.l
            if (r0 == 0) goto L13
            r0 = r11
            hg1.l r0 = (hg1.l) r0
            int r1 = r0.f261390f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261390f = r1
            goto L18
        L13:
            hg1.l r0 = new hg1.l
            r0.<init>(r8, r11)
        L18:
            r7 = r0
            java.lang.Object r11 = r7.f261388d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f261390f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4d
        L28:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L30:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r3 = "/cgi-bin/micromsg-bin/bakchatcreateqrcodeoffline"
            gf5.n1 r5 = new gf5.n1
            r5.<init>()
            hg1.n r6 = new hg1.n
            r6.<init>(r10)
            r7.f261390f = r2
            r1 = r8
            r2 = r11
            r4 = r9
            java.lang.Object r11 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto L4d
            return r0
        L4d:
            hg1.j r11 = (hg1.j) r11
            hg1.j r9 = new hg1.j
            com.tencent.mm.protobuf.f r10 = r11.f261369a
            int r0 = r11.f261370b
            int r1 = r11.f261371c
            java.lang.String r11 = r11.f261372d
            r9.<init>(r10, r0, r1, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: hg1.z.c(gf5.l1, byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.util.LinkedList r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof hg1.q
            if (r0 == 0) goto L13
            r0 = r14
            hg1.q r0 = (hg1.q) r0
            int r1 = r0.f261414f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261414f = r1
            goto L18
        L13:
            hg1.q r0 = new hg1.q
            r0.<init>(r11, r14)
        L18:
            r7 = r0
            java.lang.Object r14 = r7.f261412d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f261414f
            r10 = 3
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r14)
            goto L88
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = 704(0x2c0, float:9.87E-43)
            java.lang.String r3 = "/cgi-bin/micromsg-bin/bakchatcreateqrcode"
            gf5.m1 r4 = new gf5.m1
            r4.<init>()
            int r1 = r12.size()
            r4.f242143d = r1
            boolean[] r1 = r4.f242150n
            r5 = 2
            r1[r5] = r2
            r4.f242144e = r12
            r1[r10] = r2
            java.lang.String r12 = vn.w0.m()
            r4.f242145f = r12
            r12 = 4
            r1[r12] = r2
            rg0.m r12 = rg0.j1.b()
            java.lang.String r12 = r12.k()
            r4.f242146g = r12
            r12 = 5
            r1[r12] = r2
            r8 = 0
            r4.f242148i = r8
            r12 = 7
            r1[r12] = r2
            r4.f242149m = r13
            r12 = 8
            r1[r12] = r2
            r4.f242147h = r5
            r12 = 6
            r1[r12] = r2
            gf5.o1 r5 = new gf5.o1
            r5.<init>()
            r6 = 0
            r8 = 16
            r9 = 0
            r7.f261414f = r2
            r1 = r11
            r2 = r14
            java.lang.Object r14 = b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r14 != r0) goto L88
            return r0
        L88:
            hg1.j r14 = (hg1.j) r14
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "[getBackupQrcodeOnline] qrcodeUrl:"
            r12.<init>(r13)
            com.tencent.mm.protobuf.f r13 = r14.f261369a
            gf5.o1 r13 = (gf5.o1) r13
            r0 = 0
            if (r13 == 0) goto La4
            boolean[] r1 = r13.f242874p
            boolean r1 = r1[r10]
            if (r1 == 0) goto La1
            java.lang.String r13 = r13.f242867f
            goto La5
        La1:
            java.lang.String r13 = ""
            goto La5
        La4:
            r13 = r0
        La5:
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "MM.Backup.BackupCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r0)
            hg1.j r12 = new hg1.j
            com.tencent.mm.protobuf.f r13 = r14.f261369a
            int r0 = r14.f261370b
            int r1 = r14.f261371c
            java.lang.String r14 = r14.f261372d
            r12.<init>(r13, r0, r1, r14)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: hg1.z.d(java.util.LinkedList, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof hg1.t
            if (r0 == 0) goto L13
            r0 = r12
            hg1.t r0 = (hg1.t) r0
            int r1 = r0.f261437f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261437f = r1
            goto L18
        L13:
            hg1.t r0 = new hg1.t
            r0.<init>(r10, r12)
        L18:
            r7 = r0
            java.lang.Object r12 = r7.f261435d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f261437f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r12)
            goto L57
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L30:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = 595(0x253, float:8.34E-43)
            java.lang.String r3 = "/cgi-bin/micromsg-bin/getconnectinfo"
            gf5.cu r4 = new gf5.cu
            r4.<init>()
            r4.f239066d = r11
            r11 = 2
            boolean[] r1 = r4.f239067e
            r1[r11] = r2
            gf5.du r5 = new gf5.du
            r5.<init>()
            r6 = 0
            r8 = 16
            r9 = 0
            r7.f261437f = r2
            r1 = r10
            r2 = r12
            java.lang.Object r12 = b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L57
            return r0
        L57:
            hg1.j r12 = (hg1.j) r12
            com.tencent.mm.protobuf.f r11 = r12.f261369a
            gf5.du r11 = (gf5.du) r11
            if (r11 == 0) goto Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "id:"
            r0.<init>(r1)
            java.lang.String r1 = r11.c()
            r0.append(r1)
            java.lang.String r1 = "  hello:"
            r0.append(r1)
            java.lang.String r1 = r11.b()
            r0.append(r1)
            java.lang.String r1 = ", ok:"
            r0.append(r1)
            java.lang.String r1 = r11.e()
            r0.append(r1)
            java.lang.String r1 = ", PCName:"
            r0.append(r1)
            java.lang.String r1 = r11.g()
            r0.append(r1)
            java.lang.String r1 = ", PCAcctName:"
            r0.append(r1)
            java.lang.String r1 = r11.f()
            r0.append(r1)
            java.lang.String r1 = ", scene:"
            r0.append(r1)
            int r11 = r11.f239410r
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MM.Backup.BackupCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r0)
        Lb1:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: hg1.z.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof hg1.w
            if (r0 == 0) goto L13
            r0 = r12
            hg1.w r0 = (hg1.w) r0
            int r1 = r0.f261448g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261448g = r1
            goto L18
        L13:
            hg1.w r0 = new hg1.w
            r0.<init>(r10, r12)
        L18:
            r7 = r0
            java.lang.Object r12 = r7.f261446e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f261448g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r11 = r7.f261445d
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5d
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = 13107(0x3333, float:1.8367E-41)
            java.lang.String r3 = "/cgi-bin/micromsg-bin/migratemsgdecryptkey"
            gf5.b40 r4 = new gf5.b40
            r4.<init>()
            r4.f238479e = r11
            r1 = 2
            boolean[] r5 = r4.f238480f
            r5[r1] = r2
            gf5.c40 r5 = new gf5.c40
            r5.<init>()
            r6 = 0
            r8 = 16
            r9 = 0
            r7.f261445d = r11
            r7.f261448g = r2
            r1 = r10
            r2 = r12
            java.lang.Object r12 = b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L5d
            return r0
        L5d:
            hg1.j r12 = (hg1.j) r12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[getMigrateMsgDecryptKey] qrcodeUrl:"
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MM.Backup.BackupCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r0)
            hg1.j r11 = new hg1.j
            com.tencent.mm.protobuf.f r0 = r12.f261369a
            int r1 = r12.f261370b
            int r2 = r12.f261371c
            java.lang.String r12 = r12.f261372d
            r11.<init>(r0, r1, r2, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: hg1.z.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
