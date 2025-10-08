package y62;

/* loaded from: classes.dex */
public final class ka extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ta f431097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f431098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(ta taVar, Boolean bool) {
        super(0);
        this.f431097d = taVar;
        this.f431098e = bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            java.lang.String r0 = "$it"
            java.lang.Boolean r1 = r11.f431098e
            kotlin.jvm.internal.o.f(r1, r0)
            boolean r0 = r1.booleanValue()
            y62.ta r1 = r11.f431097d
            r1.getClass()
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_TASK_BANNER_ANIM_SHOWN_BOOLEAN_SYNC
            r4 = 0
            boolean r2 = r2.o(r3, r4)
            java.lang.Class<zd2.v0> r3 = zd2.v0.class
            androidx.lifecycle.c1 r5 = r1.business(r3)
            zd2.v0 r5 = (zd2.v0) r5
            boolean r5 = r5.W4()
            if (r5 != 0) goto Ld8
            androidx.lifecycle.c1 r5 = r1.business(r3)
            zd2.v0 r5 = (zd2.v0) r5
            wq4.pa1 r5 = r5.K5
            if (r5 != 0) goto L39
            wq4.pa1 r5 = r1.f431773p
        L39:
            boolean r5 = r1.Q3(r5)
            if (r5 == 0) goto Ld8
            if (r2 == 0) goto L43
            if (r0 == 0) goto Ld8
        L43:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r0 = r1.P3()
            if (r0 != 0) goto L4a
            goto L4d
        L4a:
            r0.setVisibility(r4)
        L4d:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r0 = r1.P3()
            r4 = 1
            if (r0 == 0) goto L5c
            com.tencent.mm.plugin.finder.live.widget.sx r5 = new com.tencent.mm.plugin.finder.live.widget.sx
            r5.<init>(r4, r0)
            ah0.v.V(r5)
        L5c:
            androidx.lifecycle.c1 r0 = r1.business(r3)
            zd2.v0 r0 = (zd2.v0) r0
            wq4.pa1 r0 = r0.K5
            if (r0 != 0) goto L68
            wq4.pa1 r0 = r1.f431773p
        L68:
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getString(r4)
            if (r0 != 0) goto L72
        L70:
            java.lang.String r0 = ""
        L72:
            y62.da r3 = y62.ta.f431769x
            if (r2 != 0) goto L99
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r2 = r1.getStore()
            tb2.e r4 = r2.getLiveRoomData()
            r5 = 1
            r6 = 2
            r7 = 0
            r8 = 0
            r9 = 24
            r10 = 0
            y62.da.b(r3, r4, r5, r6, r7, r8, r9, r10)
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r2 = r1.P3()
            if (r2 == 0) goto Lc9
            y62.ga r3 = new y62.ga
            r3.<init>(r1, r0)
            r4 = 100
            r2.postDelayed(r3, r4)
            goto Lc9
        L99:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r2 = r1.getStore()
            tb2.e r4 = r2.getLiveRoomData()
            r5 = 1
            r6 = 1
            r7 = 0
            r8 = 0
            r9 = 24
            r10 = 0
            y62.da.b(r3, r4, r5, r6, r7, r8, r9, r10)
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r2 = r1.P3()
            if (r2 == 0) goto Lb4
            r2.setMarqueeText(r0)
        Lb4:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r0 = r1.P3()
            if (r0 == 0) goto Lc9
            com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView r0 = r0.f111178e
            if (r0 == 0) goto Lc2
            r0.e()
            goto Lc9
        Lc2:
            java.lang.String r0 = "txtView"
            kotlin.jvm.internal.o.o(r0)
            r0 = 0
            throw r0
        Lc9:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r0 = r1.P3()
            if (r0 == 0) goto Le4
            y62.ha r2 = new y62.ha
            r2.<init>(r1)
            r0.setOnClickListener(r2)
            goto Le4
        Ld8:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew r0 = r1.P3()
            if (r0 != 0) goto Ldf
            goto Le4
        Ldf:
            r1 = 8
            r0.setVisibility(r1)
        Le4:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ka.invoke():java.lang.Object");
    }
}
