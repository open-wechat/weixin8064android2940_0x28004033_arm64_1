package gb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class b extends za2.l {
    public ViewGroup C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    private final void setBubbleLayoutScale(float f16) {
        ViewGroup viewGroup = this.C;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("bubbleLayout");
            throw null;
        }
        viewGroup.setScaleX(f16);
        ViewGroup viewGroup2 = this.C;
        if (viewGroup2 != null) {
            viewGroup2.setScaleY(f16);
        } else {
            kotlin.jvm.internal.o.o("bubbleLayout");
            throw null;
        }
    }

    @Override // za2.l, gb2.m
    public void L() {
        super.L();
        if (getPluginAbility().Y().j().size() <= 2) {
            setBubbleLayoutScale(1.0f);
        } else {
            setBubbleLayoutScale(0.8f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9 A[PHI: r5
  0x00a9: PHI (r5v2 int) = (r5v1 int), (r5v3 int), (r5v4 int) binds: [B:11:0x0049, B:13:0x0054, B:15:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T() {
        /*
            r11 = this;
            android.content.Context r0 = r11.getContext()
            android.view.LayoutInflater r0 = com.tencent.mm.ui.ad.b(r0)
            r1 = 2131495666(0x7f0c0af2, float:1.8614875E38)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r11, r2)
            r1 = 2131297190(0x7f0903a6, float:1.8212318E38)
            android.view.View r2 = q5.b.a(r0, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto Lac
            r1 = 2131305293(0x7f09234d, float:1.8228753E38)
            android.view.View r3 = q5.b.a(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto Lac
            r1 = 2131306036(0x7f092634, float:1.823026E38)
            android.view.View r4 = q5.b.a(r0, r1)
            if (r4 == 0) goto Lac
            v72.q r1 = v72.q.a(r4)
            r4 = 2131306073(0x7f092659, float:1.8230335E38)
            android.view.View r5 = q5.b.a(r0, r4)
            if (r5 == 0) goto Lab
            v72.u r4 = v72.u.a(r5)
            r5 = 2131306138(0x7f09269a, float:1.8230467E38)
            android.view.View r6 = q5.b.a(r0, r5)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto La9
            r5 = 2131306198(0x7f0926d6, float:1.8230588E38)
            android.view.View r7 = q5.b.a(r0, r5)
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto La9
            r5 = 2131306211(0x7f0926e3, float:1.8230615E38)
            android.view.View r8 = q5.b.a(r0, r5)
            if (r8 == 0) goto La9
            v72.o0 r5 = v72.o0.a(r8)
            r8 = r0
            com.tencent.mm.ui.widget.RoundCornerConstraintLayout r8 = (com.tencent.mm.ui.widget.RoundCornerConstraintLayout) r8
            r9 = 2131306989(0x7f0929ed, float:1.8232193E38)
            android.view.View r10 = q5.b.a(r0, r9)
            if (r10 == 0) goto La7
            v72.p1 r0 = v72.p1.a(r10)
            java.lang.String r9 = "getRoot(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            r11.setRoot(r8)
            r11.setFinderLiveMicAnchorAudioLayout(r6)
            android.widget.RelativeLayout r0 = r0.f379927a
            kotlin.jvm.internal.o.f(r0, r9)
            r11.setFinderLiveVoteBubbleRoot(r0)
            android.widget.RelativeLayout r0 = r4.f379960a
            kotlin.jvm.internal.o.f(r0, r9)
            r11.setFinderLiveLuckyMoneyBubbleUiRoot(r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r5.f379909a
            kotlin.jvm.internal.o.f(r0, r9)
            r11.setFinderLiveMicNewNormalMicGiftItemLayout(r0)
            android.widget.RelativeLayout r0 = r1.f379928a
            kotlin.jvm.internal.o.f(r0, r9)
            r11.setFinderLiveLotteryBubbleRoot(r0)
            r11.setFinderLiveMicHeartText(r7)
            r11.C = r3
            r11.setAnchorAudioCoverView(r2)
            return
        La7:
            r1 = r9
            goto Lac
        La9:
            r1 = r5
            goto Lac
        Lab:
            r1 = r4
        Lac:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gb2.b.T():void");
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.l, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "CoverAnchorWidget";
    }
}
