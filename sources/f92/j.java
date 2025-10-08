package f92;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gb2.m;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.k4;
import org.json.JSONException;
import qa2.s;
import xd2.p;
import yc2.f4;

/* loaded from: classes14.dex */
public abstract class j extends m implements View.OnClickListener {
    public TextView A;
    public ViewGroup B;
    public ViewGroup C;

    /* renamed from: t */
    public boolean f227508t;

    /* renamed from: u */
    public FrameLayout f227509u;

    /* renamed from: v */
    public WeImageView f227510v;

    /* renamed from: w */
    public ab2.c f227511w;

    /* renamed from: x */
    public ViewGroup f227512x;

    /* renamed from: y */
    public ImageView f227513y;

    /* renamed from: z */
    public TextView f227514z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128 A[PHI: r1
  0x0128: PHI (r1v4 int) = (r1v3 int), (r1v5 int), (r1v6 int), (r1v7 int) binds: [B:37:0x0046, B:39:0x0051, B:41:0x005c, B:43:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j(android.content.Context r11, wa2.m0 r12, wa2.o0 r13, int r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.j.<init>(android.content.Context, wa2.m0, wa2.o0, int):void");
    }

    @Override // gb2.m
    public void H() throws JSONException {
        String str;
        super.H();
        if (k4.f304092a.B1()) {
            s sVar = s.f334078a;
            f4 f4Var = f4.f433864e;
            p bindLinkMicUser = getBindLinkMicUser();
            if (bindLinkMicUser == null || (str = bindLinkMicUser.f422721c) == null) {
                str = "";
            }
            s.g(sVar, f4Var, str, 0, 0, 12, null);
        }
    }

    @Override // gb2.m
    public void I() {
        if (A()) {
            return;
        }
        super.I();
    }

    @Override // gb2.m
    public void M(TextView textView) {
        if (textView != null) {
            textView.setText("0");
        }
        super.M(textView);
    }

    @Override // cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    @Override // cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    @Override // wa2.l0
    public void e() {
        M(getMicHeartTextView());
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        super.f(z16, i16, z17);
        if (A() || (E() && getPluginAbility().Y().C())) {
            getMicAudioWaveViewCallback().a();
            getMicMuteIcon().setVisibility(0);
            return;
        }
        getMicMuteIcon().setVisibility(8);
        if (this.f227508t != z16 || getMicAudioWaveViewCallback().c() == z16) {
            m2.j(getTAG(), "notifyMicUserTalkingState notTalking:" + z16 + " lastNotTalking: " + this.f227508t, null);
            this.f227508t = z16;
            if (z16) {
                getMicAudioWaveViewCallback().a();
            } else {
                getMicAudioWaveViewCallback().b();
            }
        }
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    public ImageView getAvatarView() {
        return getFinderLiveMicUserAvatar();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLiveLuckyMoneyBubbleUiRoot() {
        ViewGroup viewGroup = this.C;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final ViewGroup getFinderLiveMicGiftItemLayout() {
        ViewGroup viewGroup = this.B;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveMicGiftItemLayout");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        TextView textView = this.A;
        if (textView != null) {
            return textView;
        }
        o.o("finderLiveMicHeartText");
        throw null;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f227509u;
        if (frameLayout != null) {
            return frameLayout;
        }
        o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final WeImageView getFinderLiveMicMuteIconWe() {
        WeImageView weImageView = this.f227510v;
        if (weImageView != null) {
            return weImageView;
        }
        o.o("finderLiveMicMuteIconWe");
        throw null;
    }

    public final ImageView getFinderLiveMicUserAvatar() {
        ImageView imageView = this.f227513y;
        if (imageView != null) {
            return imageView;
        }
        o.o("finderLiveMicUserAvatar");
        throw null;
    }

    public final TextView getFinderLiveMicUserNickText() {
        TextView textView = this.f227514z;
        if (textView != null) {
            return textView;
        }
        o.o("finderLiveMicUserNickText");
        throw null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return getFinderLiveMicGiftItemLayout();
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        m2.j(getTAG(), "getLuckyMoneyRootView", null);
        return getFinderLiveLuckyMoneyBubbleUiRoot();
    }

    public ab2.c getMicAudioWaveViewCallback() {
        return getWaveViewCallback();
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public TextView getMicHeartTextView() {
        return getFinderLiveMicHeartText();
    }

    public FrameLayout getMicMuteIcon() {
        return getFinderLiveMicMuteIcon();
    }

    public TextView getNickTextView() {
        return getFinderLiveMicUserNickText();
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f227512x;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("root");
        throw null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final ab2.c getWaveViewCallback() {
        ab2.c cVar = this.f227511w;
        if (cVar != null) {
            return cVar;
        }
        o.o("waveViewCallback");
        throw null;
    }

    @Override // cb2.m
    public void h() {
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setVisibility(8);
        }
        ViewGroup giftRootView2 = getGiftRootView();
        if (giftRootView2 == null) {
            return;
        }
        giftRootView2.setTranslationX(0.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicBaseCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = getRoot().getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            H();
        } else {
            int id7 = getFinderLiveMicMuteIcon().getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                J();
            } else {
                int id8 = getMicHeartTextView().getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    if (getMicHeartTextView().getVisibility() == 0) {
                        F();
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/widget/KTVSingMicBaseCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMicAudioWaveViewCallback().a();
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.C = viewGroup;
    }

    public final void setFinderLiveMicGiftItemLayout(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.B = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        o.g(textView, "<set-?>");
        this.A = textView;
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        o.g(frameLayout, "<set-?>");
        this.f227509u = frameLayout;
    }

    public final void setFinderLiveMicMuteIconWe(WeImageView weImageView) {
        o.g(weImageView, "<set-?>");
        this.f227510v = weImageView;
    }

    public final void setFinderLiveMicUserAvatar(ImageView imageView) {
        o.g(imageView, "<set-?>");
        this.f227513y = imageView;
    }

    public final void setFinderLiveMicUserNickText(TextView textView) {
        o.g(textView, "<set-?>");
        this.f227514z = textView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.f227512x = viewGroup;
    }

    public final void setWaveViewCallback(ab2.c cVar) {
        o.g(cVar, "<set-?>");
        this.f227511w = cVar;
    }
}
