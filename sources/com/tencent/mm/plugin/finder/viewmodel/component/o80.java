package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class o80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f127270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f127271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f127272f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f127273g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f127274h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f127275i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o80(Class cls, kotlin.jvm.internal.g0 g0Var, int[] iArr, boolean z16, FinderVideoRecycler finderVideoRecycler, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f127270d = cls;
        this.f127271e = g0Var;
        this.f127272f = iArr;
        this.f127273g = z16;
        this.f127274h = finderVideoRecycler;
        this.f127275i = h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r12) {
        /*
            r11 = this;
            xm2.o9 r12 = (xm2.o9) r12
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.Class r0 = r12.getClass()
            java.lang.Class r1 = r11.f127270d
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 == 0) goto Lf9
            r0 = 2131307708(0x7f092cbc, float:1.823365E38)
            java.lang.Object r0 = r12.getTag(r0)
            boolean r1 = r0 instanceof java.lang.Long
            r2 = 0
            if (r1 == 0) goto L22
            java.lang.Long r0 = (java.lang.Long) r0
            goto L23
        L22:
            r0 = r2
        L23:
            if (r0 == 0) goto L2a
            long r0 = r0.longValue()
            goto L2c
        L2a:
            r0 = 0
        L2c:
            kotlin.jvm.internal.g0 r3 = r11.f127271e
            long r4 = r3.f292780d
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r5 = 93
            java.lang.String r6 = ", "
            java.lang.String r7 = "Finder.VideoRecycler"
            if (r4 <= 0) goto Lb3
            int[] r4 = r11.f127272f
            r8 = 0
            r4[r8] = r8
            r9 = 1
            r4[r9] = r8
            android.view.View r8 = r12.getVideoView()
            int r8 = r8.getHeight()
            android.view.View r10 = r12.getVideoView()
            r10.getLocationInWindow(r4)
            boolean r10 = r11.f127273g
            if (r10 != 0) goto L7e
            android.view.View r10 = r12.getVideoView()
            boolean r10 = r10.isAttachedToWindow()
            if (r10 == 0) goto L7e
            r4 = r4[r9]
            int r8 = r8 + r4
            if (r8 <= 0) goto L7e
            android.view.View r8 = r12.getVideoView()
            android.content.Context r8 = r8.getContext()
            android.content.res.Resources r8 = r8.getResources()
            android.util.DisplayMetrics r8 = r8.getDisplayMetrics()
            int r8 = r8.heightPixels
            if (r4 > r8) goto L7e
            boolean r4 = r12.getIsViewFocused()
            if (r4 != 0) goto Lf9
        L7e:
            com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler r4 = r11.f127274h
            java.util.HashMap r4 = r4.f125679x
            int r8 = r12.hashCode()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r4 = r4.containsKey(r8)
            if (r4 != 0) goto Lf9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "findOldestVideoView hit update updateTime ["
            r4.<init>(r8)
            r4.append(r0)
            r4.append(r6)
            long r8 = r3.f292780d
            r4.append(r8)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r2)
            r3.f292780d = r0
            kotlin.jvm.internal.h0 r0 = r11.f127275i
            r0.f292782d = r12
            goto Lf9
        Lb3:
            boolean r4 = r12 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            java.lang.String r8 = "findOldestVideoView updateTime > minUpdateTime ["
            if (r4 == 0) goto Ldf
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r12 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r12
            java.lang.String r12 = r12.getFTPPTag()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r8)
            r4.append(r0)
            r4.append(r6)
            long r0 = r3.f292780d
            r4.append(r0)
            java.lang.String r0 = "] "
            r4.append(r0)
            r4.append(r12)
            java.lang.String r12 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r12, r2)
            goto Lf9
        Ldf:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r8)
            r12.append(r0)
            r12.append(r6)
            long r0 = r3.f292780d
            r12.append(r0)
            r12.append(r5)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r12, r2)
        Lf9:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.o80.invoke(java.lang.Object):java.lang.Object");
    }
}
