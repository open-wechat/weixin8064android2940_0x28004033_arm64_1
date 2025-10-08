package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ue implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108534d;

    public ue(vf vfVar) {
        this.f108534d = vfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            qb2.fd r10 = (qb2.fd) r10
            oh5.f0 r11 = oh5.f0.f319900a
            if (r10 == 0) goto Lcc
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.A1()
            r1 = 100000(0x186a0, float:1.4013E-40)
            if (r0 == 0) goto L21
            int r0 = r10.getType()
            r2 = 20036(0x4e44, float:2.8076E-41)
            if (r0 == r2) goto Lcc
            int r0 = r10.getType()
            if (r0 != r1) goto L21
            goto Lcc
        L21:
            com.tencent.mm.plugin.finder.live.plugin.vf r0 = r9.f108534d
            boolean r2 = r0.f108686J
            r3 = 1
            java.lang.String r4 = "Finder.LiveCommentPlugin"
            r5 = 0
            if (r2 != 0) goto L39
            kotlinx.coroutines.q2 r10 = r0.W
            if (r10 == 0) goto L32
            kotlinx.coroutines.o2.a(r10, r5, r3, r5)
        L32:
            java.lang.String r10 = "#onStickTopShowingTitleMsgReceived comment ban"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
            goto Lcc
        L39:
            kotlinx.coroutines.q2 r2 = r0.W
            if (r2 == 0) goto L40
            kotlinx.coroutines.o2.a(r2, r5, r3, r5)
        L40:
            tb2.e r2 = r0.S0()
            java.lang.Class<zd2.v0> r6 = zd2.v0.class
            androidx.lifecycle.c1 r2 = r2.a(r6)
            zd2.v0 r2 = (zd2.v0) r2
            qb2.fd r2 = r2.O1
            if (r2 == 0) goto L57
            int r2 = r2.getType()
            if (r2 != r1) goto L57
            goto L58
        L57:
            r3 = 0
        L58:
            if (r3 == 0) goto L66
            int r2 = r10.getType()
            if (r2 != r1) goto L66
            java.lang.String r10 = "#onStickTopShowingTitleMsgReceived join live title again. ignore"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
            goto Lcc
        L66:
            tb2.e r1 = r0.S0()
            androidx.lifecycle.c1 r1 = r1.a(r6)
            zd2.v0 r1 = (zd2.v0) r1
            qb2.fd r1 = r1.O1
            if (r1 == 0) goto L7d
            long r1 = r1.l()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            goto L7e
        L7d:
            r1 = r5
        L7e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "#onStickTopShowingTitleMsgReceived last:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = ", cur:"
            r2.append(r3)
            long r7 = r10.l()
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)
            if (r1 == 0) goto Laf
            long r2 = r10.l()
            long r7 = r1.longValue()
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 != 0) goto Laf
            java.lang.String r10 = "#onStickTopShowingTitleMsgReceived same one, or sticky. ignore"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
            goto Lcc
        Laf:
            tb2.e r1 = r0.S0()
            androidx.lifecycle.c1 r1 = r1.a(r6)
            zd2.v0 r1 = (zd2.v0) r1
            r1.O1 = r10
            r3 = 0
            r4 = 0
            com.tencent.mm.plugin.finder.live.plugin.af r1 = new com.tencent.mm.plugin.finder.live.plugin.af
            r1.<init>(r10, r0, r5)
            r6 = 3
            r7 = 0
            r2 = r0
            r5 = r1
            kotlinx.coroutines.q2 r10 = ld2.u.n(r2, r3, r4, r5, r6, r7)
            r0.W = r10
        Lcc:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ue.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
