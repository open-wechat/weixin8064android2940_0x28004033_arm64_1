package fb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import ba2.s1;
import cb2.m;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l92.h;
import wa2.m0;
import wa2.o0;
import za2.l;

/* loaded from: classes14.dex */
public final class a extends l {
    public ViewGroup C;
    public ViewGroup D;
    public ViewGroup E;
    public ViewGroup F;
    public ViewGroup G;
    public ViewGroup H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f227669J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // za2.l, gb2.m
    public void L() {
        super.L();
        if (U()) {
            ViewGroup viewGroup = this.H;
            if (viewGroup == null) {
                o.o("smallLayout");
                throw null;
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup2 = this.I;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
                return;
            } else {
                o.o("focusLayout");
                throw null;
            }
        }
        ViewGroup viewGroup3 = this.H;
        if (viewGroup3 == null) {
            o.o("smallLayout");
            throw null;
        }
        viewGroup3.setVisibility(0);
        ViewGroup viewGroup4 = this.I;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        } else {
            o.o("focusLayout");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0159 A[PHI: r3
  0x0159: PHI (r3v5 int) = (r3v4 int), (r3v6 int) binds: [B:29:0x00c1, B:31:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015d A[PHI: r12
  0x015d: PHI (r12v2 int) = (r12v1 int), (r12v3 int) binds: [B:23:0x0097, B:25:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0161 A[PHI: r8
  0x0161: PHI (r8v2 int) = (r8v1 int), (r8v3 int), (r8v4 int) binds: [B:15:0x0067, B:17:0x0072, B:19:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fb2.a.T():void");
    }

    public final boolean U() {
        h hVar;
        l92.a bindMicData = getBindMicData();
        return (bindMicData == null || (hVar = bindMicData.f296807b) == null || hVar.f296835e != 1) ? false : true;
    }

    @Override // za2.l, cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    @Override // za2.l, cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    @Override // za2.l, gb2.m, wa2.l0
    public ViewGroup getAnchorAudioModeLayout() {
        if (!U()) {
            return getFinderLiveMicAnchorAudioLayout();
        }
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveMicFocusAnchorAudioLayout");
        throw null;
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

    @Override // za2.l, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        if (!U()) {
            return getFinderLiveMicNewNormalMicGiftItemLayout();
        }
        ViewGroup viewGroup = this.D;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveFocusMicGiftItemLayout");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public ViewGroup getLotteryBubbleRootView() {
        if (!U()) {
            return getFinderLiveLotteryBubbleRoot();
        }
        ViewGroup viewGroup = this.C;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveFocusLotteryBubbleRoot");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        if (!U()) {
            return getFinderLiveLuckyMoneyBubbleUiRoot();
        }
        ViewGroup viewGroup = this.E;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveFocusLuckyMoneyBubbleUiRoot");
        throw null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // za2.l
    public TextView getMicTagText() {
        return U() ? this.f227669J : getFinderLiveMicTagText();
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabFocusCoverAnchorWidget";
    }

    @Override // za2.l, gb2.m, wa2.l0
    public ViewGroup getVoteBubbleRootView() {
        if (!U()) {
            return getFinderLiveVoteBubbleRoot();
        }
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveFocusVoteBubbleRoot");
        throw null;
    }
}
