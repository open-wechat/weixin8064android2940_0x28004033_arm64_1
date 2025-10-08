package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import qb2.h4;
import v72.e1;
import v72.n1;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class t extends za2.c {
    public ViewGroup A;
    public TextView B;
    public ViewGroup C;
    public final int D;
    public wa2.j0 E;
    public za2.s F;

    /* renamed from: y, reason: collision with root package name */
    public TextView f380608y;

    /* renamed from: z, reason: collision with root package name */
    public FrameLayout f380609z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.D = Color.parseColor("#A18B98");
    }

    @Override // za2.c, gb2.m
    public void L() {
        String str;
        String str2;
        super.L();
        v(getFinderLiveMicUserNickText());
        r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setTranslationY(-is4.a.b(getContext(), 10));
        }
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            wa2.j0 j0Var = this.E;
            if (j0Var != null) {
                xd2.p pVar = bindMicData.f296806a;
                String str3 = "";
                if (pVar == null || (str = pVar.f422721c) == null) {
                    str = "";
                }
                if (pVar != null && (str2 = pVar.f422719a) != null) {
                    str3 = str2;
                }
                j0Var.c(str, str3);
            }
            za2.s sVar = this.F;
            if (sVar != null) {
                sVar.b(getTagTextColor(), bindMicData);
            }
        }
        e();
        if (getPluginAbility().Y().G() == null || getCurWidgetMode() != be2.a.f14711r) {
            getPluginAbility().Y().b(new q(this));
        } else {
            RipperAnimateView waveView = getWaveView();
            if (waveView != null) {
                waveView.setColor(this.D);
            }
        }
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
        v72.h hVarA = v72.h.a(ad.b(getContext()), this, false);
        setWaveView(hVarA.f379733i);
        getPluginAbility().Y().b(new s(this));
        setFinderLiveMicUserAvatar(hVarA.f379732h);
        FinderFixedTextView finderLiveMicNickName = hVarA.f379730f;
        kotlin.jvm.internal.o.f(finderLiveMicNickName, "finderLiveMicNickName");
        setFinderLiveMicUserNickText(finderLiveMicNickName);
        setFinderLiveMicHeartText(hVarA.f379727c);
        RelativeLayout relativeLayout = hVarA.f379729e.f379672a;
        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
        this.C = relativeLayout;
        e1 e1Var = hVarA.f379731g;
        RoundCornerRelativeLayout roundCornerRelativeLayout = e1Var.f379686a;
        kotlin.jvm.internal.o.f(roundCornerRelativeLayout, "getRoot(...)");
        setMicTagLayout(roundCornerRelativeLayout);
        TextView tagTextView = e1Var.f379687b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        setMicTagTextView(tagTextView);
        this.F = new za2.s(getMicTagLayout(), getPluginAbility());
        FrameLayout finderLiveMicMuteIcon = hVarA.f379728d;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        n1 n1Var = hVarA.f379726b;
        RelativeLayout relativeLayout2 = n1Var.f379894a;
        kotlin.jvm.internal.o.f(relativeLayout2, "getRoot(...)");
        this.E = new wa2.j0(relativeLayout2);
        n1Var.f379894a.setTranslationY(is4.a.b(getContext(), 14));
        n1Var.f379894a.setTranslationX(is4.a.b(getContext(), -3));
        ConstraintLayout constraintLayout = hVarA.f379725a;
        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
        setRoot(constraintLayout);
    }

    @Override // za2.c, wa2.l0
    public void e() {
        oh5.f0 f0Var;
        za2.s sVar;
        TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
        if (finderLiveMicHeartText != null) {
            finderLiveMicHeartText.setVisibility(8);
        }
        TextView finderLiveMicHeartText2 = getFinderLiveMicHeartText();
        int i16 = R.drawable.a5v;
        if (finderLiveMicHeartText2 != null) {
            finderLiveMicHeartText2.setBackgroundResource(R.drawable.a5v);
        }
        h4 h4VarG = getPluginAbility().Y().G();
        if (h4VarG != null) {
            if (h4VarG.h() || h4VarG.i()) {
                TextView finderLiveMicHeartText3 = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText3 != null) {
                    finderLiveMicHeartText3.setText("0");
                }
                if (h4VarG.f334440g == 1) {
                    int iL = getPluginAbility().Y().l(getBindLinkMicUser());
                    TextView finderLiveMicHeartText4 = getFinderLiveMicHeartText();
                    if (finderLiveMicHeartText4 != null) {
                        if (iL == 1) {
                            i16 = R.drawable.a2y;
                        }
                        finderLiveMicHeartText4.setBackgroundResource(i16);
                    }
                    Q(getFinderLiveMicHeartText());
                    TextView finderLiveMicHeartText5 = getFinderLiveMicHeartText();
                    if (finderLiveMicHeartText5 != null) {
                        finderLiveMicHeartText5.setVisibility(0);
                    }
                } else {
                    M(getFinderLiveMicHeartText());
                }
            } else {
                super.e();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            super.e();
        }
        l92.a bindMicData = getBindMicData();
        if (bindMicData == null || (sVar = this.F) == null) {
            return;
        }
        sVar.b(getTagTextColor(), bindMicData);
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
    public o92.a getBattleResultWidget() {
        return this.E;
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
        FrameLayout frameLayout = this.f380609z;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("finderLiveMicMuteIcon");
        throw null;
    }

    public final TextView getFinderLiveMicUserNickText() {
        TextView textView = this.f380608y;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("finderLiveMicUserNickText");
        throw null;
    }

    @Override // za2.c, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new r(this));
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

    @Override // wa2.i
    public Drawable getTagLayoutBackgroundDrawable() throws Resources.NotFoundException {
        Drawable drawable = getContext().getResources().getDrawable(R.color.aaz);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        return drawable;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverAnchorWidget";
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

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        za2.s sVar = this.F;
        if (sVar != null) {
            sVar.c();
        }
    }

    public final void setFinderLiveMicMuteIcon(FrameLayout frameLayout) {
        kotlin.jvm.internal.o.g(frameLayout, "<set-?>");
        this.f380609z = frameLayout;
    }

    public final void setFinderLiveMicUserNickText(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.f380608y = textView;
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
