package w92;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import v72.d0;
import v72.e1;
import wa2.m0;
import wa2.n0;
import wa2.o0;

/* loaded from: classes14.dex */
public class g extends za2.c {
    public ViewGroup A;
    public TextView B;
    public ViewGroup C;

    /* renamed from: y, reason: collision with root package name */
    public TextView f389928y;

    /* renamed from: z, reason: collision with root package name */
    public FrameLayout f389929z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(new c(this, pluginAbility, service));
        }
    }

    @Override // za2.c, gb2.m
    public void L() {
        super.L();
        v(getFinderLiveMicUserNickText());
        r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setTranslationY(-is4.a.b(getContext(), 10));
        }
        e();
        getPluginAbility().Y().b(new d(this));
        k(getPluginAbility().Y().C());
    }

    @Override // gb2.m
    public void M(TextView textView) {
        if (textView != null) {
            textView.setText("0");
        }
        super.M(textView);
    }

    @Override // za2.c
    public void S() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.drk, (ViewGroup) this, false);
        int i16 = R.id.fa_;
        FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(viewInflate, R.id.fa_);
        if (finderFixedTextView != null) {
            i16 = R.id.fag;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.fag);
            if (frameLayout != null) {
                i16 = R.id.fah;
                if (((WeImageView) q5.b.a(viewInflate, R.id.fah)) != null) {
                    i16 = R.id.fak;
                    View viewA = q5.b.a(viewInflate, R.id.fak);
                    if (viewA != null) {
                        d0 d0VarA = d0.a(viewA);
                        FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(viewInflate, R.id.qrk);
                        if (finderFixedTextView2 != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                            View viewA2 = q5.b.a(viewInflate, R.id.qrl);
                            if (viewA2 != null) {
                                e1 e1VarA = e1.a(viewA2);
                                int i17 = R.id.qrn;
                                ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.qrn);
                                if (imageView != null) {
                                    i17 = R.id.qxy;
                                    RipperAnimateView ripperAnimateView = (RipperAnimateView) q5.b.a(viewInflate, R.id.qxy);
                                    if (ripperAnimateView != null) {
                                        setWaveView(ripperAnimateView);
                                        getPluginAbility().Y().b(new f(this));
                                        setFinderLiveMicUserAvatar(imageView);
                                        setFinderLiveMicUserNickText(finderFixedTextView2);
                                        setFinderLiveMicHeartText(finderFixedTextView);
                                        RelativeLayout relativeLayout = d0VarA.f379672a;
                                        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
                                        this.C = relativeLayout;
                                        RoundCornerRelativeLayout roundCornerRelativeLayout = e1VarA.f379686a;
                                        kotlin.jvm.internal.o.f(roundCornerRelativeLayout, "getRoot(...)");
                                        setMicTagLayout(roundCornerRelativeLayout);
                                        TextView tagTextView = e1VarA.f379687b;
                                        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
                                        setMicTagTextView(tagTextView);
                                        sj.a(getMicTagTextView());
                                        setFinderLiveMicMuteIcon(frameLayout);
                                        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
                                        setRoot(constraintLayout);
                                        return;
                                    }
                                }
                                i16 = i17;
                            } else {
                                i16 = R.id.qrl;
                            }
                        } else {
                            i16 = R.id.qrk;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final FrameLayout getFinderLiveMicMuteIcon() {
        FrameLayout frameLayout = this.f389929z;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final TextView getFinderLiveMicUserNickText() {
        TextView textView = this.f389928y;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserNickText");
        throw null;
    }

    @Override // za2.c, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new e(this));
        return valueAnimatorOfFloat;
    }

    @Override // za2.c, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        ViewGroup viewGroup = this.C;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("giftRootView");
        throw null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    public final ViewGroup getMicTagLayout() {
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("micTagLayout");
        throw null;
    }

    public final TextView getMicTagTextView() {
        TextView textView = this.B;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("micTagTextView");
        throw null;
    }

    @Override // gb2.m
    public int getProfileSourceType() {
        return super.getProfileSourceType();
    }

    @Override // wa2.i
    public Drawable getTagLayoutBackgroundDrawable() throws Resources.NotFoundException {
        Drawable drawable = getContext().getResources().getDrawable(R.color.aaz);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        return drawable;
    }

    @Override // wa2.i
    public String getTagString() {
        return "KTVRoomAnchorWidget";
    }

    @Override // gb2.m, wa2.i
    public String getTagText() throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.m0l);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // wa2.i
    public int getTagTextColor() {
        return Color.parseColor("#E6000000");
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // wa2.l0
    public void k(boolean z16) {
        if (E() && z16) {
            getFinderLiveMicMuteIcon().setVisibility(0);
        } else {
            getFinderLiveMicMuteIcon().setVisibility(8);
        }
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f389929z = frameLayout;
    }

    public final void setFinderLiveMicUserNickText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f389928y = textView;
    }

    public final void setMicTagLayout(ViewGroup viewGroup) {
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        this.A = viewGroup;
    }

    public final void setMicTagTextView(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.B = textView;
    }
}
