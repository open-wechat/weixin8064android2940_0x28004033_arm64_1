package w92;

import ah0.v;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes14.dex */
public abstract class b extends gb2.m implements View.OnClickListener {
    public ImageView A;
    public TextView B;
    public TextView C;
    public ViewGroup D;
    public ViewGroup E;

    /* renamed from: t, reason: collision with root package name */
    public boolean f389915t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f389916u;

    /* renamed from: v, reason: collision with root package name */
    public WeImageView f389917v;

    /* renamed from: w, reason: collision with root package name */
    public ab2.c f389918w;

    /* renamed from: x, reason: collision with root package name */
    public ViewGroup f389919x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f389920y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f389921z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012c A[PHI: r2
  0x012c: PHI (r2v2 int) = (r2v1 int), (r2v3 int), (r2v4 int), (r2v5 int) binds: [B:5:0x003c, B:7:0x0047, B:9:0x0052, B:11:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(android.content.Context r13, wa2.m0 r14, wa2.o0 r15) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w92.b.<init>(android.content.Context, wa2.m0, wa2.o0):void");
    }

    @Override // gb2.m
    public void G(boolean z16) {
        if (this.f389915t == z16) {
            ab2.c waveViewCallback = getWaveViewCallback();
            boolean z17 = false;
            if (waveViewCallback != null && waveViewCallback.c() == z16) {
                z17 = true;
            }
            if (!z17) {
                return;
            }
        }
        m2.j(getTAG(), "notifyUserVolumeChange notTalking:" + z16 + " lastNotTalking: " + this.f389915t, null);
        this.f389915t = z16;
        v.V(new a(z16, this));
    }

    @Override // gb2.m
    public abstract void H();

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

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        super.f(z16, i16, z17);
        if (A() || (E() && getPluginAbility().Y().C())) {
            getMicAudioWaveViewCallback().a();
            getMicMuteIcon().setVisibility(0);
            return;
        }
        getMicMuteIcon().setVisibility(8);
        if (this.f389915t != z16 || getMicAudioWaveViewCallback().c() == z16) {
            m2.j(getTAG(), "notifyMicUserTalkingState notTalking:" + z16 + " lastNotTalking: " + this.f389915t + " animating: " + getMicAudioWaveViewCallback().c(), null);
            this.f389915t = z16;
            if (z16) {
                getMicAudioWaveViewCallback().a();
            } else {
                getMicAudioWaveViewCallback().b();
            }
        }
    }

    @Override // wa2.l0
    public void g() {
        r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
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
        ViewGroup viewGroup = this.E;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveLuckyMoneyBubbleUiRoot");
        throw null;
    }

    public final ViewGroup getFinderLiveMicGiftItemLayout() {
        ViewGroup viewGroup = this.D;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("finderLiveMicGiftItemLayout");
        throw null;
    }

    public final TextView getFinderLiveMicHeartText() {
        TextView textView = this.C;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicHeartText");
        throw null;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f389916u;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final WeImageView getFinderLiveMicMuteIconWe() {
        WeImageView weImageView = this.f389917v;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIconWe");
        throw null;
    }

    public final ImageView getFinderLiveMicUserAvatar() {
        ImageView imageView = this.A;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserAvatar");
        throw null;
    }

    public final TextView getFinderLiveMicUserNickText() {
        TextView textView = this.B;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserNickText");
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

    public final ViewGroup getMicTagLayout() {
        ViewGroup viewGroup = this.f389920y;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("micTagLayout");
        throw null;
    }

    public final TextView getMicTagTextView() {
        TextView textView = this.f389921z;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("micTagTextView");
        throw null;
    }

    public TextView getNickTextView() {
        return getFinderLiveMicUserNickText();
    }

    public final ViewGroup getRoot() {
        ViewGroup viewGroup = this.f389919x;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final ab2.c getWaveViewCallback() {
        ab2.c cVar = this.f389918w;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("waveViewCallback");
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveBaseKTVRoomCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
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
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveBaseKTVRoomCoverWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMicAudioWaveViewCallback().a();
    }

    public final void setFinderLiveLuckyMoneyBubbleUiRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.E = viewGroup;
    }

    public final void setFinderLiveMicGiftItemLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.D = viewGroup;
    }

    public final void setFinderLiveMicHeartText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.C = textView;
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f389916u = frameLayout;
    }

    public final void setFinderLiveMicMuteIconWe(WeImageView weImageView) {
        kotlin.jvm.internal.o.g(weImageView, "<set-?>");
        this.f389917v = weImageView;
    }

    public final void setFinderLiveMicUserAvatar(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.A = imageView;
    }

    public final void setFinderLiveMicUserNickText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.B = textView;
    }

    public final void setMicTagLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f389920y = viewGroup;
    }

    public final void setMicTagTextView(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f389921z = textView;
    }

    public final void setRoot(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.f389919x = viewGroup;
    }

    public final void setWaveViewCallback(ab2.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.f389918w = cVar;
    }
}
