package kq;

/* loaded from: classes10.dex */
public final class s implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v f293536a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f293537b;

    public s(v vVar, di5.l lVar) {
        this.f293536a = vVar;
        this.f293537b = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r8) {
        /*
            r7 = this;
            com.tencent.mm.modelbase.f r8 = (com.tencent.mm.modelbase.f) r8
            int r0 = r8.f66520a
            int r1 = r8.f66521b
            com.tencent.mm.protobuf.f r8 = r8.f66523d
            wq4.yd r8 = (wq4.yd) r8
            kq.v r2 = r7.f293536a
            java.lang.String r3 = r2.f293540g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "requestNext: "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r5 = ", "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r5 = ", size:"
            r4.append(r5)
            r5 = 0
            if (r8 == 0) goto L35
            java.util.LinkedList r6 = r8.f415114g
            if (r6 == 0) goto L35
            int r6 = r6.size()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L36
        L35:
            r6 = r5
        L36:
            r4.append(r6)
            java.lang.String r6 = ", first:"
            r4.append(r6)
            if (r8 == 0) goto L4f
            java.util.LinkedList r6 = r8.f415114g
            if (r6 == 0) goto L4f
            java.lang.Object r6 = ph5.n0.X(r6)
            wq4.af0 r6 = (wq4.af0) r6
            if (r6 == 0) goto L4f
            java.lang.String r6 = r6.f394713d
            goto L50
        L4f:
            r6 = r5
        L50:
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
            di5.l r3 = r7.f293537b
            if (r0 != 0) goto Lc2
            if (r1 != 0) goto Lc2
            java.util.LinkedList r0 = r8.f415114g
            if (r0 == 0) goto Lc2
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lc2
            java.util.LinkedList r8 = r8.f415114g
            java.lang.Object r8 = r8.getFirst()
            wq4.af0 r8 = (wq4.af0) r8
            com.tencent.mm.storage.emotion.EmojiInfo r0 = new com.tencent.mm.storage.emotion.EmojiInfo
            r0.<init>()
            ru1.m.a(r8, r0)
            com.tencent.mm.storage.r4 r8 = com.tencent.mm.storage.r4.f()
            uu4.l r8 = r8.c()
            com.tencent.mm.storage.emotion.EmojiInfo r1 = r2.f293521a
            java.lang.String r4 = r1.getMd5()
            com.tencent.mm.storage.emotion.EmojiInfo r8 = r8.X1(r4)
            if (r8 == 0) goto L9e
            ru1.m.r(r0, r8)
            com.tencent.mm.storage.r4 r4 = com.tencent.mm.storage.r4.f()
            uu4.l r4 = r4.c()
            r4.F3(r8)
        L9e:
            boolean r8 = xp.n.b(r0)
            if (r8 != 0) goto Lb2
            boolean r8 = xp.n.a(r0)
            if (r8 != 0) goto Lb2
            java.lang.String r8 = r0.field_cdnUrl
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r8 != 0) goto Lc2
        Lb2:
            java.lang.String r8 = r2.f293540g
            java.lang.String r2 = "get download info from cgi"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r5)
            ru1.m.r(r0, r1)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r3.invoke(r8)
            goto Lc7
        Lc2:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r3.invoke(r8)
        Lc7:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kq.s.call(java.lang.Object):java.lang.Object");
    }
}
