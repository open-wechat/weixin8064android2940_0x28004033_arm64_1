package wd2;

import com.tencent.mm.plugin.finder.live.fragment.FinderLiveVisitorFragment;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d82.g f390943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y72.n f390944f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFragment f390945g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC, d82.g gVar, y72.n nVar, FinderLiveVisitorFragment finderLiveVisitorFragment) {
        super(0);
        this.f390942d = finderLiveExitAnimateOpUIC;
        this.f390943e = gVar;
        this.f390944f = nVar;
        this.f390945g = finderLiveVisitorFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC r0 = r11.f390942d
            java.lang.String r1 = r0.f110543d
            java.lang.Class<wd2.o6> r2 = wd2.o6.class
            d82.g r3 = r11.f390943e
            com.tencent.mm.plugin.finder.live.fragment.FinderLiveVisitorFragment r4 = r11.f390945g
            r5 = 0
            if (r4 == 0) goto La3
            y72.n r6 = r11.f390944f
            xh0.w r7 = r6.f432761h
            if (r7 != 0) goto L15
            goto La3
        L15:
            d05.z r7 = d05.z.f207384a
            d05.v r7 = r7.b(r4)
            androidx.lifecycle.c1 r7 = r7.a(r2)
            wd2.o6 r7 = (wd2.o6) r7
            bc2.a r7 = r7.D3()
            if (r7 == 0) goto L36
            fe2.l5 r7 = (fe2.l5) r7
            td2.c r7 = r7.f389183c
            if (r7 == 0) goto L36
            ni0.s r7 = r7.getLiveCore()
            if (r7 == 0) goto L36
            qi0.n r7 = r7.f221494p
            goto L37
        L36:
            r7 = r5
        L37:
            if (r7 == 0) goto L9a
            android.view.View r7 = r7.f337212h
            boolean r8 = r7 instanceof wi0.a
            if (r8 != 0) goto L40
            goto L9a
        L40:
            java.lang.String r8 = "null cannot be cast to non-null type com.tencent.mm.live.core.view.FluentSwitchRelativeLayout"
            kotlin.jvm.internal.o.e(r7, r8)
            wi0.a r7 = (wi0.a) r7
            com.tencent.rtmp.ui.TXCloudVideoView r8 = new com.tencent.rtmp.ui.TXCloudVideoView
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r8.<init>(r9)
            r7.addView(r8)
            xh0.w r9 = r6.f432761h
            if (r9 == 0) goto L5b
            r10 = 0
            xh0.t r9 = (xh0.t) r9
            r9.K(r10)
        L5b:
            xh0.w r9 = r6.f432761h
            if (r9 == 0) goto L63
            r10 = 2
            xh0.w.L(r9, r8, r5, r10, r5)
        L63:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "attachToWindow visibility : "
            r8.<init>(r9)
            int r9 = r7.getVisibility()
            r8.append(r9)
            java.lang.String r9 = ", player:"
            r8.append(r9)
            xh0.w r6 = r6.f432761h
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r5)
            kotlin.jvm.internal.c0 r1 = new kotlin.jvm.internal.c0
            r1.<init>()
            wd2.c r5 = new wd2.c
            r5.<init>(r0, r1, r3, r7)
            r7.setNotifyVisibilityFunction(r5)
            wd2.d r5 = new wd2.d
            r5.<init>(r0, r1, r3)
            r6 = 150(0x96, double:7.4E-322)
            ah0.v.T(r6, r5)
            goto Lb0
        L9a:
            r3.c()
            y72.m r1 = y72.m.f432745a
            r1.d()
            goto Lb0
        La3:
            java.lang.String r6 = "start attachToWindow data = null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r5)
            r3.c()
            y72.m r1 = y72.m.f432745a
            r1.d()
        Lb0:
            java.lang.String r1 = "fragment"
            kotlin.jvm.internal.o.g(r4, r1)
            d05.z r1 = d05.z.f207384a
            d05.v r1 = r1.b(r4)
            androidx.lifecycle.c1 r1 = r1.a(r2)
            wd2.o6 r1 = (wd2.o6) r1
            r1.I3()
            r1 = 1
            y72.m.f432749e = r1
            java.lang.String r1 = "onWindowExit"
            r0.C3(r1)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.l.invoke():java.lang.Object");
    }
}
