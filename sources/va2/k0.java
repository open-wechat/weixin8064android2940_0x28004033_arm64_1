package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.storage.d3;
import md2.k4;
import qb2.h4;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public class k0 extends za2.f {
    public RipperAnimateView K;
    public wa2.j0 L;
    public final int M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.M = Color.parseColor("#A18B98");
    }

    @Override // gb2.m
    public void L() {
        String str;
        String str2;
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            v(getNickTextView());
            t(getAvatarView());
            f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
            M(getMicHeartTextView());
            r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
        }
        if (z()) {
            getMicHeartTextView().setOnClickListener(this);
            setTouchDelegate(getMicHeartTextView());
        }
        RipperAnimateView ripperAnimateView = this.K;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(getService().a());
        }
        xd2.p bindLinkMicUser2 = getBindLinkMicUser();
        if (bindLinkMicUser2 != null) {
            if (d3.L3(bindLinkMicUser2.f422721c)) {
                RipperAnimateView ripperAnimateView2 = this.K;
                if (ripperAnimateView2 != null) {
                    ripperAnimateView2.setAnimateMode(ua2.e.f371652d);
                }
            } else {
                RipperAnimateView ripperAnimateView3 = this.K;
                if (ripperAnimateView3 != null) {
                    ripperAnimateView3.setAnimateMode(ua2.e.f371653e);
                }
            }
        }
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setTranslationY(-is4.a.b(getContext(), 10));
        }
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            wa2.j0 j0Var = this.L;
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
            za2.s micTagLocationWidget = getMicTagLocationWidget();
            if (micTagLocationWidget != null) {
                micTagLocationWidget.b(getTagTextColor(), bindMicData);
            }
        }
        e();
        if (getPluginAbility().Y().G() == null || getCurWidgetMode() != be2.a.f14711r) {
            getPluginAbility().Y().b(new h0(this));
            return;
        }
        RipperAnimateView ripperAnimateView4 = this.K;
        if (ripperAnimateView4 != null) {
            ripperAnimateView4.setColor(this.M);
        }
    }

    @Override // wa2.l0
    public void e() {
        oh5.f0 f0Var;
        za2.s micTagLocationWidget;
        h4 h4VarG;
        l92.h hVar;
        TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
        if (finderLiveMicHeartText != null) {
            finderLiveMicHeartText.setVisibility(8);
        }
        TextView finderLiveMicHeartText2 = getFinderLiveMicHeartText();
        int i16 = R.drawable.a5v;
        if (finderLiveMicHeartText2 != null) {
            finderLiveMicHeartText2.setBackgroundResource(R.drawable.a5v);
        }
        wa2.k0 k0VarY = getPluginAbility().Y();
        if (k0VarY == null || (h4VarG = k0VarY.G()) == null) {
            f0Var = null;
        } else {
            if (h4VarG.h() || h4VarG.i()) {
                TextView finderLiveMicHeartText3 = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText3 != null) {
                    finderLiveMicHeartText3.setText("0");
                }
                int i17 = h4VarG.f334440g;
                if (i17 == 2) {
                    TextView finderLiveMicHeartText4 = getFinderLiveMicHeartText();
                    if (finderLiveMicHeartText4 != null) {
                        wa2.k0 k0VarY2 = getPluginAbility().Y();
                        l92.a bindMicData = getBindMicData();
                        finderLiveMicHeartText4.setBackgroundResource(k0VarY2.d((bindMicData == null || (hVar = bindMicData.f296807b) == null) ? 0 : hVar.f296835e) ? R.drawable.coa : R.drawable.cjh);
                    }
                } else if (i17 == 1) {
                    int iL = getPluginAbility().Y().l(getBindLinkMicUser());
                    TextView finderLiveMicHeartText5 = getFinderLiveMicHeartText();
                    if (finderLiveMicHeartText5 != null) {
                        if (iL == 1) {
                            i16 = R.drawable.a2y;
                        }
                        finderLiveMicHeartText5.setBackgroundResource(i16);
                    }
                }
                Q(getFinderLiveMicHeartText());
                TextView finderLiveMicHeartText6 = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText6 != null) {
                    finderLiveMicHeartText6.setVisibility(0);
                }
            } else {
                M(getMicHeartTextView());
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            M(getMicHeartTextView());
        }
        l92.a bindMicData2 = getBindMicData();
        if (bindMicData2 == null || (micTagLocationWidget = getMicTagLocationWidget()) == null) {
            return;
        }
        micTagLocationWidget.b(getTagTextColor(), bindMicData2);
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public o92.a getBattleResultWidget() {
        return this.L;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.f, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new i0(this));
        return valueAnimatorOfFloat;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.f, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // gb2.m
    public int getProfileSourceType() {
        return k4.f304092a.B1() ? 8 : 3;
    }

    @Override // wa2.i
    public String getTagString() {
        return "AudioRoomVisitorWidget";
    }

    @Override // wa2.i
    public int getTagTextColor() {
        return getContext().getResources().getColor(R.color.aaz);
    }

    @Override // za2.f, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.f, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        za2.s micTagLocationWidget = getMicTagLocationWidget();
        if (micTagLocationWidget != null) {
            micTagLocationWidget.c();
        }
    }

    @Override // gb2.m
    public boolean y() {
        return false;
    }
}
