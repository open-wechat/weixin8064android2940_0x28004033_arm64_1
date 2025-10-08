package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import is4.a;
import ji1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallButtonViewV2;", "Lcom/tencent/mm/plugin/ball/view/BaseFloatBallButtonView;", "", "show", "Loh5/f0;", "setShowAudioWaveButton", "Landroid/view/View$OnClickListener;", "clickListener", "setOnPlayButtonClickListener", "setOnDeleteButtonClickListener", "setOnPlayModeButtonClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FloatBallButtonViewV2 extends BaseFloatBallButtonView {

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f88057d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f88058e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f88059f;

    /* renamed from: g, reason: collision with root package name */
    public FloatBallAudioWaveRootView f88060g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f88061h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallButtonViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void a(BallInfo ballInfo) {
        o.g(ballInfo, "ballInfo");
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
        boolean z16 = ballButtonInfo.f87658e;
        boolean z17 = ballButtonInfo.f87659f;
        WeImageView weImageView = this.f88057d;
        if (weImageView == null) {
            o.o("mPlayButton");
            throw null;
        }
        boolean z18 = false;
        weImageView.setVisibility(z16 ? 0 : 8);
        WeImageView weImageView2 = this.f88057d;
        if (weImageView2 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView2.setEnabled(z17);
        boolean z19 = ballButtonInfo.f87666p;
        boolean z26 = ballButtonInfo.f87667q;
        WeImageView weImageView3 = this.f88058e;
        if (weImageView3 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView3.setVisibility(z19 ? 0 : 8);
        WeImageView weImageView4 = this.f88058e;
        if (weImageView4 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView4.setEnabled(z26);
        boolean z27 = ballButtonInfo.f87661h;
        boolean z28 = ballButtonInfo.f87662i;
        WeImageView weImageView5 = this.f88059f;
        if (weImageView5 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView5.setVisibility(z27 ? 0 : 8);
        WeImageView weImageView6 = this.f88059f;
        if (weImageView6 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView6.setEnabled(z28);
        if (ballButtonInfo.f87668r && !ballButtonInfo.f87665o) {
            z18 = true;
        }
        setShowAudioWaveButton(z18);
        boolean z29 = ballButtonInfo.f87657d;
        WeImageView weImageView7 = this.f88057d;
        if (weImageView7 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView7.setImageResource(z29 ? R.raw.float_ball_icon_pause_regular : R.raw.float_ball_icon_specialplay_regular);
        WeImageView weImageView8 = this.f88057d;
        if (weImageView8 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView8.setContentDescription(z29 ? getResources().getString(R.string.f49075lg1) : getResources().getString(R.string.f49076lg2));
        boolean z36 = ballButtonInfo.f87665o;
        WeImageView weImageView9 = this.f88058e;
        if (weImageView9 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView9.setImageResource(z36 ? R.raw.float_ball_icon_switch_to_video : R.raw.float_ball_icon_eyes_on);
        WeImageView weImageView10 = this.f88058e;
        if (weImageView10 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView10.setContentDescription(z36 ? getResources().getString(R.string.o_9) : getResources().getString(R.string.o_a));
        WeImageView weImageView11 = this.f88057d;
        if (weImageView11 == null) {
            o.o("mPlayButton");
            throw null;
        }
        b(weImageView11, getResources().getDimensionPixelSize(R.dimen.f37328a02));
        WeImageView weImageView12 = this.f88058e;
        if (weImageView12 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        b(weImageView12, getResources().getDimensionPixelSize(R.dimen.f37328a02));
        WeImageView weImageView13 = this.f88059f;
        if (weImageView13 != null) {
            b(weImageView13, getResources().getDimensionPixelSize(R.dimen.f37328a02));
        } else {
            o.o("mDeleteButton");
            throw null;
        }
    }

    public final void b(View view, int i16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = e0.a(i16);
        layoutParams.height = e0.a(i16);
        view.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void setOnDeleteButtonClickListener(View.OnClickListener onClickListener) {
        WeImageView weImageView = this.f88059f;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        } else {
            o.o("mDeleteButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        WeImageView weImageView = this.f88057d;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        } else {
            o.o("mPlayButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void setOnPlayModeButtonClickListener(View.OnClickListener onClickListener) {
        WeImageView weImageView = this.f88058e;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        } else {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
    }

    public final void setShowAudioWaveButton(boolean z16) {
        RelativeLayout relativeLayout = this.f88061h;
        if (relativeLayout == null) {
            o.o("mFloatBallAudioWaveContainer");
            throw null;
        }
        relativeLayout.setVisibility(z16 ? 0 : 8);
        if (z16) {
            FloatBallAudioWaveRootView floatBallAudioWaveRootView = this.f88060g;
            if (floatBallAudioWaveRootView == null) {
                o.o("mFloatBallAudioWaveRoot");
                throw null;
            }
            m2.j(floatBallAudioWaveRootView.f88025d, "[showAnim] isQuickMode:true", null);
            FloatBallAudioWaveView floatBallAudioWaveView = floatBallAudioWaveRootView.leftWave;
            if (!floatBallAudioWaveView.f88041q) {
                int i16 = floatBallAudioWaveView.f88032e / 2;
                floatBallAudioWaveView.f88034g = floatBallAudioWaveView.f88033f / 2;
            }
            floatBallAudioWaveView.f88041q = true;
            FloatBallAudioWaveView floatBallAudioWaveView2 = floatBallAudioWaveRootView.rightWave;
            if (!floatBallAudioWaveView2.f88041q) {
                int i17 = floatBallAudioWaveView2.f88032e / 2;
                floatBallAudioWaveView2.f88034g = floatBallAudioWaveView2.f88033f / 2;
            }
            floatBallAudioWaveView2.f88041q = true;
            FloatBallAudioWaveRootView floatBallAudioWaveRootView2 = this.f88060g;
            if (floatBallAudioWaveRootView2 == null) {
                o.o("mFloatBallAudioWaveRoot");
                throw null;
            }
            floatBallAudioWaveRootView2.titleTxt.setTextSize(1, 12.0f);
            int iH = a.h(floatBallAudioWaveRootView2.getContext(), R.dimen.f36506cn);
            int iH2 = a.h(floatBallAudioWaveRootView2.getContext(), R.dimen.f36491ca);
            a.h(floatBallAudioWaveRootView2.getContext(), R.dimen.f36462bl);
            float fB = a.b(floatBallAudioWaveRootView2.getContext(), 2);
            floatBallAudioWaveRootView2.leftWave.setLayoutParams(new LinearLayout.LayoutParams(iH2, iH));
            floatBallAudioWaveRootView2.rightWave.setLayoutParams(new LinearLayout.LayoutParams(iH2, iH));
            floatBallAudioWaveRootView2.leftWave.setTranslationX(a.b(floatBallAudioWaveRootView2.getContext(), 2));
            floatBallAudioWaveRootView2.rightWave.setTranslationX(-a.b(floatBallAudioWaveRootView2.getContext(), 2));
            float f16 = iH2;
            floatBallAudioWaveRootView2.leftWave.setArcWidth(f16);
            floatBallAudioWaveRootView2.rightWave.setArcWidth(f16);
            floatBallAudioWaveRootView2.leftWave.setWaveWidth(fB);
            floatBallAudioWaveRootView2.rightWave.setWaveWidth(fB);
            floatBallAudioWaveRootView2.leftWave.b(true, false);
            floatBallAudioWaveRootView2.rightWave.b(true, true);
            FloatBallAudioWaveRootView floatBallAudioWaveRootView3 = this.f88060g;
            if (floatBallAudioWaveRootView3 != null) {
                floatBallAudioWaveRootView3.getTitleTxt().setText(getContext().getResources().getString(R.string.o__));
            } else {
                o.o("mFloatBallAudioWaveRoot");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallButtonViewV2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.f45253e95, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kwj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f88057d = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.crz);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f88059f = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tms);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f88058e = (WeImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.t69);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f88060g = (FloatBallAudioWaveRootView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.t68);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f88061h = (RelativeLayout) viewFindViewById5;
        WeImageView weImageView = this.f88059f;
        if (weImageView == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView.setContentDescription(getResources().getString(R.string.f49074lg0));
        View viewFindViewById6 = findViewById(R.id.t6_);
        o.f(viewFindViewById6, "findViewById(...)");
        ((FloatBallRoundGradientFrameLayout) viewFindViewById6).setUseBottomGradient(true);
        int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.f36464bn));
        WeImageView weImageView2 = this.f88057d;
        if (weImageView2 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView2.setPadding(iA, iA, iA, iA);
        WeImageView weImageView3 = this.f88058e;
        if (weImageView3 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView3.setPadding(iA, iA, iA, iA);
        WeImageView weImageView4 = this.f88059f;
        if (weImageView4 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView4.setPadding(iA, iA, iA, iA);
        int iD = a.d(context, R.color.aby);
        WeImageView weImageView5 = this.f88057d;
        if (weImageView5 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView5.setIconColor(iD);
        WeImageView weImageView6 = this.f88058e;
        if (weImageView6 == null) {
            o.o("mPlayModeSwitchButton");
            throw null;
        }
        weImageView6.setIconColor(iD);
        WeImageView weImageView7 = this.f88059f;
        if (weImageView7 != null) {
            weImageView7.setIconColor(iD);
        } else {
            o.o("mDeleteButton");
            throw null;
        }
    }
}
