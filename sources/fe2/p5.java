package fe2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.plugin.uh0;

/* loaded from: classes3.dex */
public final class p5 extends w62.f {

    /* renamed from: f, reason: collision with root package name */
    public final String f228274f;

    /* renamed from: g, reason: collision with root package name */
    public uh0 f228275g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f228276h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f228277i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f228274f = "FinderLiveVisitorPrepareUIC";
        this.f228277i = new m5(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // w62.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(td2.c r5, wq4.al2 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "baseRouter"
            kotlin.jvm.internal.o.g(r5, r0)
            super.i(r5, r6)
            td2.c r5 = r4.f389183c
            r6 = 0
            if (r5 == 0) goto L15
            boolean r5 = r5.isLandscape()
            r0 = 1
            if (r5 != r0) goto L15
            goto L16
        L15:
            r0 = r6
        L16:
            if (r0 != 0) goto L65
            td2.c r5 = r4.f389183c
            r0 = 0
            if (r5 == 0) goto L2d
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r4.c(r1)
            zd2.v0 r1 = (zd2.v0) r1
            java.lang.String r1 = r1.f444185n
            r2 = 2
            boolean r5 = com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(r5, r1, r6, r2, r0)
            goto L2e
        L2d:
            r5 = r6
        L2e:
            if (r5 == 0) goto L37
            td2.c r1 = r4.f389183c
            if (r1 == 0) goto L37
            r1.hideProgress()
        L37:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setVisitorDefaultBg liveId:"
            r1.<init>(r2)
            java.lang.Class<zd2.x0> r2 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r4.c(r2)
            zd2.x0 r2 = (zd2.x0) r2
            wq4.jp1 r2 = r2.f444317q
            long r2 = r2.getLong(r6)
            r1.append(r2)
            java.lang.String r6 = ",haveBg:"
            r1.append(r6)
            r1.append(r5)
            r5 = 33
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r6 = r4.f228274f
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.p5.i(td2.c, wq4.al2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepareLive forceFetchObject:"
            r0.<init>(r1)
            xd2.m r1 = r12.f389184d
            r2 = 0
            if (r1 == 0) goto L17
            com.tencent.mm.live.api.LiveConfig r1 = r1.f422690d
            if (r1 == 0) goto L17
            boolean r1 = r1.F
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L18
        L17:
            r1 = r2
        L18:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r12.f228274f
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            xd2.m r0 = r12.f389184d
            r3 = 0
            if (r0 == 0) goto L33
            com.tencent.mm.live.api.LiveConfig r0 = r0.f422690d
            if (r0 == 0) goto L33
            boolean r0 = r0.F
            r4 = 1
            if (r0 != r4) goto L33
            goto L34
        L33:
            r4 = r3
        L34:
            if (r4 == 0) goto L78
            java.lang.String r0 = "loadFeedAndPrepareLive!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<dc5.g> r0 = dc5.g.class
            bv4.m r0 = bv4.n0.c(r0)
            dc5.g r0 = (dc5.g) r0
            vf2.k r0 = (vf2.k) r0
            r0.getClass()
            cg2.e r4 = cg2.e.f23654a
            androidx.appcompat.app.AppCompatActivity r0 = r12.f389182b
            boolean r1 = r0 instanceof com.tencent.mm.ui.MMActivity
            if (r1 == 0) goto L53
            r2 = r0
            com.tencent.mm.ui.MMActivity r2 = (com.tencent.mm.ui.MMActivity) r2
        L53:
            r5 = r2
            java.lang.Class<zd2.x0> r0 = zd2.x0.class
            androidx.lifecycle.c1 r1 = r12.c(r0)
            zd2.x0 r1 = (zd2.x0) r1
            long r6 = r1.f444313m
            androidx.lifecycle.c1 r0 = r12.c(r0)
            zd2.x0 r0 = (zd2.x0) r0
            java.lang.String r8 = r0.f444321u
            r9 = 0
            xd2.n r0 = qb2.nc.D
            if (r0 == 0) goto L71
            xd2.q r0 = r0.f422707c
            if (r0 == 0) goto L71
            int r3 = r0.f422755k
        L71:
            r10 = r3
            di5.l r11 = r12.f228277i
            r4.c(r5, r6, r8, r9, r10, r11)
            goto L7f
        L78:
            td2.c r0 = r12.f389183c
            if (r0 == 0) goto L7f
            r0.prepareToStart(r3)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.p5.k():void");
    }
}
