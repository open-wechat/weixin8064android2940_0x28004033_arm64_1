package nt0;

/* loaded from: classes4.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h1 f314242a = new h1();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r10 instanceof nt0.e1
            if (r0 == 0) goto L13
            r0 = r10
            nt0.e1 r0 = (nt0.e1) r0
            int r1 = r0.f314194f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f314194f = r1
            goto L18
        L13:
            nt0.e1 r0 = new nt0.e1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f314192d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f314194f
            java.lang.String r3 = "MicroMsg.CgiCheckLoginAsPad"
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L33
            if (r2 != r5) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbe
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "doCgi deviceBrand:"
            r10.<init>(r2)
            r10.append(r8)
            java.lang.String r2 = ", deviceModel:"
            r10.append(r2)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            byte[] r10 = com.tencent.mm.sdk.platformtools.x8.r0()
            wq4.iy r2 = new wq4.iy
            r2.<init>()
            r2.f401969d = r8
            r2.f401970e = r9
            wq4.nh5 r8 = new wq4.nh5
            r8.<init>()
            r8.d(r10)
            r2.f401971f = r8
            com.tencent.mm.modelbase.l r8 = new com.tencent.mm.modelbase.l
            r8.<init>()
            r9 = 9931(0x26cb, float:1.3916E-41)
            r8.f66577d = r9
            java.lang.String r9 = "/cgi-bin/micromsg-bin/checkloginaspad"
            r8.f66576c = r9
            r8.f66574a = r2
            wq4.jy r9 = new wq4.jy
            r9.<init>()
            r8.f66575b = r9
            com.tencent.mm.modelbase.o r8 = r8.a()
            com.tencent.mm.modelbase.i r9 = new com.tencent.mm.modelbase.i
            r9.<init>()
            r9.k(r8)
            com.tencent.mm.modelbase.o r8 = r9.f66557f
            com.tencent.mm.modelbase.m r2 = r8.f66620a
            com.tencent.mm.protobuf.f r2 = r2.f66594a
            boolean r6 = r2 instanceof wq4.iy
            if (r6 == 0) goto L95
            wq4.iy r2 = (wq4.iy) r2
            goto L96
        L95:
            r2 = r4
        L96:
            if (r2 != 0) goto L99
            goto La3
        L99:
            tq4.og r8 = r8.getReqObj()
            wq4.jd r8 = tq4.qg.a(r8)
            r2.BaseRequest = r8
        La3:
            com.tencent.mm.modelbase.o r8 = r9.f66557f
            r8.f66624e = r5
            tq4.bi r2 = tq4.bi.d()
            r8.setRsaInfo(r2)
            com.tencent.mm.modelbase.o r8 = r9.f66557f
            com.tencent.mm.modelbase.m r8 = r8.f66620a
            r8.setPassKey(r10)
            r0.f314194f = r5
            java.lang.Object r10 = ch0.h.b(r9, r0)
            if (r10 != r1) goto Lbe
            return r1
        Lbe:
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            boolean r8 = r10.b()
            if (r8 == 0) goto Lde
            com.tencent.mm.protobuf.f r8 = r10.f66523d
            wq4.jy r8 = (wq4.jy) r8
            boolean r8 = r8.f402743d
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "doCgi callback loginAsPad:"
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r4)
            goto Ldf
        Lde:
            r8 = 0
        Ldf:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.h1.a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
