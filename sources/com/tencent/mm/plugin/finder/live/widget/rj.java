package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class rj implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ uj f113057d;

    /* renamed from: e */
    public final /* synthetic */ String f113058e;

    /* renamed from: f */
    public final /* synthetic */ z52.h f113059f;

    /* renamed from: g */
    public final /* synthetic */ boolean f113060g;

    /* renamed from: h */
    public final /* synthetic */ String f113061h;

    public rj(uj ujVar, String str, z52.h hVar, boolean z16, String str2) {
        this.f113057d = ujVar;
        this.f113058e = str;
        this.f113059f = hVar;
        this.f113060g = z16;
        this.f113061h = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r13 = this;
            com.tencent.mm.plugin.finder.live.widget.uj r0 = r13.f113057d
            com.tencent.mm.view.MMPAGView r1 = r0.f113318a
            r2 = 3
            r1.setScaleMode(r2)
            com.tencent.mm.view.MMPAGView r1 = r0.f113318a
            r3 = 0
            r1.setRepeatCount(r3)
            kotlin.jvm.internal.h0 r1 = new kotlin.jvm.internal.h0
            r1.<init>()
            java.lang.String r4 = r13.f113058e
            r1.f292782d = r4
            z52.h r4 = r13.f113059f
            boolean r5 = r4.d1()
            r6 = 0
            if (r5 == 0) goto L53
            wq4.r56 r5 = r4.field_switchSkinInfo
            r7 = 1
            if (r5 == 0) goto L2e
            r8 = 4
            boolean r5 = r5.getBoolean(r8)
            if (r5 != r7) goto L2e
            r5 = r7
            goto L2f
        L2e:
            r5 = r3
        L2f:
            if (r5 == 0) goto L53
            wq4.r56 r4 = r4.field_switchSkinInfo
            if (r4 == 0) goto L4f
            r5 = 5
            java.lang.String r5 = r4.getString(r5)
            if (r5 == 0) goto L49
            int r8 = r5.length()
            if (r8 <= 0) goto L43
            r3 = r7
        L43:
            if (r3 == 0) goto L46
            goto L47
        L46:
            r5 = r6
        L47:
            if (r5 != 0) goto L4d
        L49:
            java.lang.String r5 = r4.getString(r2)
        L4d:
            if (r5 != 0) goto L51
        L4f:
            java.lang.String r5 = ""
        L51:
            r1.f292782d = r5
        L53:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "customText:"
            r2.<init>(r3)
            java.lang.Object r3 = r1.f292782d
            java.lang.String r3 = (java.lang.String) r3
            r2.append(r3)
            java.lang.String r3 = ", useRfx:"
            r2.append(r3)
            boolean r3 = r13.f113060g
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "FinderLiveGiftPlayPagWidget"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r6)
            s65.k2 r2 = s65.k2.f352543a
            com.tencent.mm.view.MMPAGView r2 = r0.f113318a
            s65.i2[] r2 = s65.i2.f352507d
            com.tencent.mm.view.MMPAGView r2 = r0.f113318a
            r2.o(r3)
            com.tencent.mm.plugin.finder.live.plugin.ul r7 = r0.f113319b
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293216c
            r9 = 0
            com.tencent.mm.plugin.finder.live.widget.qj r10 = new com.tencent.mm.plugin.finder.live.widget.qj
            java.lang.String r2 = r13.f113061h
            r10.<init>(r2, r0, r1, r6)
            r11 = 2
            r12 = 0
            ld2.u.n(r7, r8, r9, r10, r11, r12)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "playGiftAnimation launch timer by "
            r1.<init>(r3)
            com.tencent.mm.view.MMPAGView r0 = r0.f113318a
            long r7 = r0.c()
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r9
            r1.append(r7)
            java.lang.String r0 = ", pagPath:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.rj.run():void");
    }
}
