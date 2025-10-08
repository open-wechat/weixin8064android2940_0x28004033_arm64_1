package pa0;

/* loaded from: classes2.dex */
public final class i4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k74.c f325983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.q f325984b;

    public i4(k74.c cVar, di5.q qVar) {
        this.f325983a = cVar;
        this.f325984b = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "fetchListenItem callback errType: "
            r0.<init>(r1)
            int r1 = r10.f66520a
            r0.append(r1)
            java.lang.String r1 = ", errCode: "
            r0.append(r1)
            int r1 = r10.f66521b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.TingUtilService"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            int r0 = r10.f66520a
            java.lang.String r3 = ""
            di5.q r4 = r9.f325984b
            if (r0 != 0) goto Lb2
            int r0 = r10.f66521b
            if (r0 != 0) goto Lb2
            k74.c r0 = r9.f325983a
            r0.getClass()
            r5 = 0
            com.tencent.mm.modelbase.o r0 = r0.f66557f     // Catch: java.lang.Throwable -> L51
            com.tencent.mm.modelbase.n r0 = r0.f66621b     // Catch: java.lang.Throwable -> L51
            com.tencent.mm.protobuf.f r0 = r0.f66604a     // Catch: java.lang.Throwable -> L51
            boolean r6 = r0 instanceof vj.v9     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L41
            vj.v9 r0 = (vj.v9) r0     // Catch: java.lang.Throwable -> L51
            goto L42
        L41:
            r0 = r2
        L42:
            if (r0 == 0) goto L5b
            byte[] r0 = r0.f383318d     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L5b
            gf5.jz r6 = new gf5.jz     // Catch: java.lang.Throwable -> L51
            r6.<init>()     // Catch: java.lang.Throwable -> L51
            r6.parseFrom(r0)     // Catch: java.lang.Throwable -> L51
            goto L5c
        L51:
            r0 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = "MicroMsg.TingFetchListenItemCGI"
            java.lang.String r8 = "getResponse exception"
            com.tencent.mm.sdk.platformtools.m2.n(r7, r0, r8, r6)
        L5b:
            r6 = r2
        L5c:
            if (r6 == 0) goto L61
            java.util.LinkedList r0 = r6.f241465d
            goto L62
        L61:
            r0 = r2
        L62:
            if (r0 == 0) goto L6a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6b
        L6a:
            r5 = 1
        L6b:
            if (r5 != 0) goto Lad
            if (r6 == 0) goto L8b
            java.util.LinkedList r10 = r6.f241465d
            if (r10 == 0) goto L8b
            java.lang.Object r10 = ph5.n0.X(r10)
            gf5.iz r10 = (gf5.iz) r10
            if (r10 == 0) goto L8b
            boolean[] r0 = r10.f241137g
            r5 = 2
            boolean r0 = r0[r5]
            if (r0 == 0) goto L85
            gf5.fz r10 = r10.f241135e
            goto L8c
        L85:
            gf5.fz r10 = new gf5.fz
            r10.<init>()
            goto L8c
        L8b:
            r10 = r2
        L8c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "fetchListenItem callback resultListenItem.listenId: "
            r0.<init>(r5)
            if (r10 == 0) goto L9a
            java.lang.String r5 = r10.getListenId()
            goto L9b
        L9a:
            r5 = r2
        L9b:
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r4 == 0) goto Lbf
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.invoke(r0, r3, r10)
            goto Lbf
        Lad:
            java.lang.String r0 = "fetchListenItem failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
        Lb2:
            if (r4 == 0) goto Lbf
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r10 = r10.f66522c
            if (r10 != 0) goto Lbb
            goto Lbc
        Lbb:
            r3 = r10
        Lbc:
            r4.invoke(r0, r3, r2)
        Lbf:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: pa0.i4.call(java.lang.Object):java.lang.Object");
    }
}
