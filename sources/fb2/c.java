package fb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import cb2.m;
import wa2.m0;
import wa2.o0;
import za2.o;

/* loaded from: classes14.dex */
public final class c extends o {
    public ViewGroup C;
    public ViewGroup D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7 A[PHI: r4
  0x00d7: PHI (r4v2 int) = (r4v1 int), (r4v3 int), (r4v4 int), (r4v5 int) binds: [B:11:0x004b, B:13:0x0056, B:15:0x0061, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U() {
        /*
            r13 = this;
            android.content.Context r0 = r13.getContext()
            android.view.LayoutInflater r0 = com.tencent.mm.ui.ad.b(r0)
            r1 = 2131495647(0x7f0c0adf, float:1.8614837E38)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r13, r2)
            r1 = 2131301515(0x7f09148b, float:1.822109E38)
            android.view.View r2 = q5.b.a(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            if (r2 == 0) goto Ldc
            r1 = 2131305619(0x7f092493, float:1.8229414E38)
            android.view.View r2 = q5.b.a(r0, r1)
            if (r2 == 0) goto Ldc
            v72.u r1 = v72.u.a(r2)
            r2 = 2131305621(0x7f092495, float:1.8229418E38)
            android.view.View r3 = q5.b.a(r0, r2)
            if (r3 == 0) goto Ldb
            v72.o0 r2 = v72.o0.a(r3)
            r3 = 2131306073(0x7f092659, float:1.8230335E38)
            android.view.View r4 = q5.b.a(r0, r3)
            if (r4 == 0) goto Ld9
            v72.v r3 = v72.v.a(r4)
            r4 = 2131306198(0x7f0926d6, float:1.8230588E38)
            android.view.View r5 = q5.b.a(r0, r4)
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto Ld7
            r4 = 2131306207(0x7f0926df, float:1.8230607E38)
            android.view.View r6 = q5.b.a(r0, r4)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto Ld7
            r4 = 2131306208(0x7f0926e0, float:1.8230609E38)
            android.view.View r7 = q5.b.a(r0, r4)
            com.tencent.mm.ui.widget.imageview.WeImageView r7 = (com.tencent.mm.ui.widget.imageview.WeImageView) r7
            if (r7 == 0) goto Ld7
            r4 = 2131306211(0x7f0926e3, float:1.8230615E38)
            android.view.View r8 = q5.b.a(r0, r4)
            if (r8 == 0) goto Ld7
            v72.o0 r4 = v72.o0.a(r8)
            r8 = 2131306230(0x7f0926f6, float:1.8230653E38)
            android.view.View r9 = q5.b.a(r0, r8)
            if (r9 == 0) goto Ld5
            v72.p0 r8 = v72.p0.a(r9)
            r9 = 2131306883(0x7f092983, float:1.8231978E38)
            android.view.View r10 = q5.b.a(r0, r9)
            com.tencent.mm.plugin.finder.live.view.FinderFixedTextView r10 = (com.tencent.mm.plugin.finder.live.view.FinderFixedTextView) r10
            if (r10 == 0) goto Ld3
            r9 = r0
            android.widget.RelativeLayout r9 = (android.widget.RelativeLayout) r9
            r11 = 2131306885(0x7f092985, float:1.8231982E38)
            android.view.View r12 = q5.b.a(r0, r11)
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto Ld1
            r13.setFinderLiveMicMuteIcon(r6)
            r13.setFinderLiveMicMuteIconWe(r7)
            java.lang.String r0 = "getRoot(...)"
            kotlin.jvm.internal.o.f(r9, r0)
            r13.setRoot(r9)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f379909a
            kotlin.jvm.internal.o.f(r4, r0)
            r13.setFinderLiveMicNewNormalMicGiftItemLayout(r4)
            r13.setFinderLiveVideoLinkBottomBarName(r10)
            r13.setFinderLiveMicHeartText(r5)
            r13.setFinderLiveVideoLinkBottomBarUserLevel(r12)
            android.widget.RelativeLayout r3 = r3.f379967a
            kotlin.jvm.internal.o.f(r3, r0)
            r13.setFinderLiveLuckyMoneyBubbleUiRoot(r3)
            android.widget.RelativeLayout r1 = r1.f379960a
            kotlin.jvm.internal.o.f(r1, r0)
            r13.C = r1
            androidx.constraintlayout.widget.ConstraintLayout r1 = r2.f379909a
            kotlin.jvm.internal.o.f(r1, r0)
            r13.D = r1
            android.widget.TextView r0 = r8.f379926b
            r13.setFinderLiveMicTagText(r0)
            return
        Ld1:
            r1 = r11
            goto Ldc
        Ld3:
            r1 = r9
            goto Ldc
        Ld5:
            r1 = r8
            goto Ldc
        Ld7:
            r1 = r4
            goto Ldc
        Ld9:
            r1 = r3
            goto Ldc
        Ldb:
            r1 = r2
        Ldc:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fb2.c.U():void");
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    @Override // za2.o, gb2.m, cb2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.ViewGroup getGiftRootView() {
        /*
            r2 = this;
            l92.a r0 = r2.getBindMicData()
            if (r0 == 0) goto L10
            l92.h r0 = r0.f296807b
            if (r0 == 0) goto L10
            int r0 = r0.f296835e
            r1 = 1
            if (r0 != r1) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            if (r1 == 0) goto L1f
            android.view.ViewGroup r0 = r2.D
            if (r0 == 0) goto L18
            goto L23
        L18:
            java.lang.String r0 = "finderLiveMicFocusNewNormalMicGiftItemLayout"
            kotlin.jvm.internal.o.o(r0)
            r0 = 0
            throw r0
        L1f:
            android.view.ViewGroup r0 = r2.getFinderLiveMicNewNormalMicGiftItemLayout()
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fb2.c.getGiftRootView():android.view.ViewGroup");
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    @Override // za2.o, gb2.m, wa2.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.ViewGroup getLuckyMoneyRootView() {
        /*
            r2 = this;
            l92.a r0 = r2.getBindMicData()
            if (r0 == 0) goto L10
            l92.h r0 = r0.f296807b
            if (r0 == 0) goto L10
            int r0 = r0.f296835e
            r1 = 1
            if (r0 != r1) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            if (r1 == 0) goto L1f
            android.view.ViewGroup r0 = r2.C
            if (r0 == 0) goto L18
            goto L23
        L18:
            java.lang.String r0 = "finderLiveFocusLuckyMoneyBubbleUiRoot"
            kotlin.jvm.internal.o.o(r0)
            r0 = 0
            throw r0
        L1f:
            android.view.ViewGroup r0 = r2.getFinderLiveLuckyMoneyBubbleUiRoot()
        L23:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fb2.c.getLuckyMoneyRootView():android.view.ViewGroup");
    }

    @Override // za2.o, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverVideoWidget";
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }
}
