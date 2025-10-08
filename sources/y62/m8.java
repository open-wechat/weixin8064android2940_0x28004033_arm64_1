package y62;

/* loaded from: classes3.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n8 f431243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(n8 n8Var) {
        super(0);
        this.f431243d = n8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0045  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r19 = this;
            r0 = r19
            y62.n8 r1 = r0.f431243d
            java.lang.String r1 = r1.f431322m
            java.lang.String r2 = "[preloadProductList]"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            com.tencent.mm.plugin.finder.live.view.k0 r1 = qb2.nc.f334687d
            boolean r2 = r1 instanceof com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout
            if (r2 == 0) goto L15
            com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout r1 = (com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout) r1
            goto L16
        L15:
            r1 = r3
        L16:
            if (r1 == 0) goto Ld5
            fe2.l5 r1 = r1.getStartUIC()
            if (r1 == 0) goto Ld5
            java.lang.Class<zd2.c6> r2 = zd2.c6.class
            androidx.lifecycle.c1 r4 = r1.c(r2)
            zd2.c6 r4 = (zd2.c6) r4
            boolean r4 = r4.f443648i
            if (r4 == 0) goto Ld5
            com.tencent.mm.plugin.finder.live.plugin.ci r4 = r1.f228203t0
            if (r4 == 0) goto L45
            com.tencent.mm.plugin.finder.live.widget.qi r4 = r4.f106240p
            if (r4 == 0) goto L3a
            boolean r3 = r4.b()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
        L3a:
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.o.e(r3, r4)
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto Ld5
        L45:
            java.lang.Class<zd2.v0> r3 = zd2.v0.class
            androidx.lifecycle.c1 r4 = r1.c(r3)
            zd2.v0 r4 = (zd2.v0) r4
            com.tencent.mm.protocal.protobuf.FinderObject r4 = r4.f444180m
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L5f
            long r7 = v52.y1.f378743j
            long r9 = r4.getId()
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 != 0) goto L5f
            r4 = r5
            goto L60
        L5f:
            r4 = r6
        L60:
            if (r4 != 0) goto Ld5
            java.lang.Class<yc2.p0> r4 = yc2.p0.class
            bv4.m r4 = bv4.n0.c(r4)
            yc2.p0 r4 = (yc2.p0) r4
            r4.f434203J = r5
            androidx.lifecycle.c1 r4 = r1.c(r2)
            zd2.c6 r4 = (zd2.c6) r4
            boolean r4 = r4.f443675z
            if (r4 != 0) goto Ld5
            androidx.lifecycle.c1 r2 = r1.c(r2)
            zd2.c6 r2 = (zd2.c6) r2
            r2.f443675z = r5
            qb2.dd r2 = r1.h()
            if (r2 == 0) goto Ld5
            androidx.appcompat.app.AppCompatActivity r4 = r1.f389182b
            java.lang.String r5 = "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity"
            kotlin.jvm.internal.o.e(r4, r5)
            r8 = r4
            com.tencent.mm.ui.MMActivity r8 = (com.tencent.mm.ui.MMActivity) r8
            java.lang.Class<zd2.x0> r4 = zd2.x0.class
            androidx.lifecycle.c1 r5 = r1.c(r4)
            zd2.x0 r5 = (zd2.x0) r5
            wq4.jp1 r5 = r5.f444317q
            long r9 = r5.getLong(r6)
            androidx.lifecycle.c1 r5 = r1.c(r4)
            zd2.x0 r5 = (zd2.x0) r5
            long r11 = r5.f444313m
            androidx.lifecycle.c1 r5 = r1.c(r3)
            zd2.v0 r5 = (zd2.v0) r5
            java.lang.String r13 = r5.f444185n
            androidx.lifecycle.c1 r4 = r1.c(r4)
            zd2.x0 r4 = (zd2.x0) r4
            byte[] r14 = r4.f444314n
            r15 = 0
            r16 = 1
            androidx.lifecycle.c1 r3 = r1.c(r3)
            zd2.v0 r3 = (zd2.v0) r3
            java.lang.String r3 = r3.f444126b5
            fe2.o r4 = new fe2.o
            java.lang.ref.SoftReference r5 = new java.lang.ref.SoftReference
            r5.<init>(r1)
            java.lang.String r1 = r1.f228160f
            r4.<init>(r5, r1)
            r7 = r2
            qb2.e4 r7 = (qb2.e4) r7
            r17 = r3
            r18 = r4
            r7.N(r8, r9, r11, r13, r14, r15, r16, r17, r18)
        Ld5:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m8.invoke():java.lang.Object");
    }
}
