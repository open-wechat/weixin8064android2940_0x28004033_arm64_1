package n72;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f309238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f309239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, boolean z16) {
        super(0);
        this.f309238d = vVar;
        this.f309239e = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            n72.v r0 = r7.f309238d
            boolean r1 = r0.f309241m
            r2 = 0
            boolean r3 = r7.f309239e
            if (r1 == r3) goto L35
            r0.f309241m = r3
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.xb0> r1 = com.tencent.mm.plugin.finder.live.plugin.xb0.class
            if (r3 == 0) goto L2a
            com.tencent.mm.plugin.finder.live.view.kc r4 = r0.f208501e
            boolean r5 = r4 instanceof com.tencent.mm.plugin.finder.live.view.k0
            if (r5 == 0) goto L18
            com.tencent.mm.plugin.finder.live.view.k0 r4 = (com.tencent.mm.plugin.finder.live.view.k0) r4
            goto L19
        L18:
            r4 = r2
        L19:
            if (r4 == 0) goto L1e
            r4.forceScreenToPortrait()
        L1e:
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r0.E3(r1)
            com.tencent.mm.plugin.finder.live.plugin.xb0 r1 = (com.tencent.mm.plugin.finder.live.plugin.xb0) r1
            if (r1 == 0) goto L35
            r1.s1()
            goto L35
        L2a:
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r0.E3(r1)
            com.tencent.mm.plugin.finder.live.plugin.xb0 r1 = (com.tencent.mm.plugin.finder.live.plugin.xb0) r1
            if (r1 == 0) goto L35
            r1.s1()
        L35:
            java.lang.Class<zd2.x0> r1 = zd2.x0.class
            androidx.lifecycle.c1 r1 = r0.business(r1)
            zd2.x0 r1 = (zd2.x0) r1
            boolean r1 = r1.R3()
            r4 = 8
            if (r1 == 0) goto Lc5
            android.view.ViewGroup r1 = r0.O3()
            r5 = 0
            if (r1 != 0) goto L4d
            goto L55
        L4d:
            if (r3 == 0) goto L51
            r6 = r5
            goto L52
        L51:
            r6 = r4
        L52:
            r1.setVisibility(r6)
        L55:
            if (r3 == 0) goto Lb0
            android.view.ViewGroup r1 = r0.O3()
            if (r1 != 0) goto L5e
            goto L61
        L5e:
            r1.setVisibility(r5)
        L61:
            android.view.ViewGroup r1 = n72.v.N3(r0)
            if (r1 == 0) goto L6f
            boolean r1 = r1.isShown()
            r3 = 1
            if (r1 != r3) goto L6f
            goto L70
        L6f:
            r3 = r5
        L70:
            if (r3 != 0) goto Ld9
            java.lang.String r1 = "FinderLiveVisitorScreenCastLivingStatusController"
            java.lang.String r3 = "#screenCastSceneListener show pauseBgRootView"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            android.view.ViewGroup r1 = n72.v.N3(r0)
            if (r1 != 0) goto L80
            goto L83
        L80:
            r1.setVisibility(r5)
        L83:
            android.view.ViewGroup r1 = n72.v.N3(r0)
            if (r1 == 0) goto Ld9
            r2 = 2131318036(0x7f095514, float:1.8254599E38)
            android.view.View r1 = r1.findViewById(r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto Ld9
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r0.business(r2)
            zd2.v0 r0 = (zd2.v0) r0
            java.lang.String r0 = r0.h4()
            java.lang.Class<v52.d5> r2 = v52.d5.class
            bv4.m r2 = bv4.n0.c(r2)
            v52.d5 r2 = (v52.d5) r2
            oe2.o1 r3 = oe2.o1.C
            dz0.p7 r2 = (dz0.p7) r2
            r2.ga(r0, r1, r3)
            goto Ld9
        Lb0:
            android.view.ViewGroup r1 = r0.O3()
            if (r1 != 0) goto Lb7
            goto Lba
        Lb7:
            r1.setVisibility(r4)
        Lba:
            android.view.ViewGroup r0 = n72.v.N3(r0)
            if (r0 != 0) goto Lc1
            goto Ld9
        Lc1:
            r0.setVisibility(r4)
            goto Ld9
        Lc5:
            android.view.ViewGroup r1 = r0.O3()
            if (r1 != 0) goto Lcc
            goto Lcf
        Lcc:
            r1.setVisibility(r4)
        Lcf:
            android.view.ViewGroup r0 = n72.v.N3(r0)
            if (r0 != 0) goto Ld6
            goto Ld9
        Ld6:
            r0.setVisibility(r4)
        Ld9:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.t.invoke():java.lang.Object");
    }
}
