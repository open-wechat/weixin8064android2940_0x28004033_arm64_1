package com.tencent.mm.plugin.sns.ad.helper.randompickcard;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rr3.b;
import rr3.q;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0012J\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/helper/randompickcard/AdLandingPagePickCardTipView;", "Landroid/widget/FrameLayout;", "", "getCurrentUnPickedNum", "Lcom/tencent/mm/plugin/sns/ad/landingpage/helper/anim/i0;", "helper", "Loh5/f0;", "setAdLandingPageEggCardHelper", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBtnClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdLandingPagePickCardTipView extends FrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f152946n = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f152947d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f152948e;

    /* renamed from: f, reason: collision with root package name */
    public RoundedCornerFrameLayout f152949f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f152950g;

    /* renamed from: h, reason: collision with root package name */
    public final b f152951h;

    /* renamed from: i, reason: collision with root package name */
    public int f152952i;

    /* renamed from: m, reason: collision with root package name */
    public i0 f152953m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdLandingPagePickCardTipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("reStartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        c();
        setVisibility(0);
        m2.j("AdLandingPagePickCardTipView", "reStartAnim", null);
        this.f152951h.sendEmptyMessage(1);
        SnsMethodCalculate.markEndTimeMs("reStartAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
    }

    public final int b(int i16) {
        SnsMethodCalculate.markStartTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        if (this.f152952i == 0) {
            int iA = er3.b.a(i16);
            SnsMethodCalculate.markEndTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
            return iA;
        }
        int i17 = (int) ((r2 * i16) / 375.0f);
        SnsMethodCalculate.markEndTimeMs("relativeDp", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        return i17;
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        m2.j("AdLandingPagePickCardTipView", "resetAnim", null);
        LinearLayout linearLayout = this.f152948e;
        if (linearLayout != null) {
            q.f348820a.b(linearLayout);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f152949f;
        if (roundedCornerFrameLayout != null) {
            q.f348820a.b(roundedCornerFrameLayout);
        }
        LinearLayout linearLayout2 = this.f152948e;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(0.0f);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = this.f152949f;
        if (roundedCornerFrameLayout2 != null) {
            roundedCornerFrameLayout2.setAlpha(0.0f);
        }
        this.f152951h.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
    }

    public final int getCurrentUnPickedNum() {
        SnsMethodCalculate.markStartTimeMs("getCurrentUnPickedNum", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        int i16 = this.f152947d;
        SnsMethodCalculate.markEndTimeMs("getCurrentUnPickedNum", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        return i16;
    }

    public final void setAdLandingPageEggCardHelper(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("setAdLandingPageEggCardHelper", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        this.f152953m = i0Var;
        SnsMethodCalculate.markEndTimeMs("setAdLandingPageEggCardHelper", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
    }

    public final void setOnBtnClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setOnBtnClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        setOnClickListener(onClickListener);
        SnsMethodCalculate.markEndTimeMs("setOnBtnClickListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdLandingPagePickCardTipView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f152951h = new b(this, Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        SnsMethodCalculate.markStartTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        y yVar = context instanceof y ? (y) context : null;
        if (yVar != null) {
            m2.j("AdLandingPagePickCardTipView", "initLifeCycleListener", null);
            androidx.lifecycle.o lifecycle = yVar.getLifecycle();
            if (lifecycle != null) {
                lifecycle.a(new f() { // from class: com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$initLifeCycleListener$1$1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onPause(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        m2.j("AdLandingPagePickCardTipView", "onPause", null);
                        int i17 = AdLandingPagePickCardTipView.f152946n;
                        SnsMethodCalculate.markStartTimeMs("access$setMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        this.f152954d.f152950g = true;
                        SnsMethodCalculate.markEndTimeMs("access$setMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$initLifeCycleListener$1$1");
                    }

                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onResume(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$initLifeCycleListener$1$1");
                        o.g(owner, "owner");
                        StringBuilder sb6 = new StringBuilder("onResume, pauseFlag=");
                        int i17 = AdLandingPagePickCardTipView.f152946n;
                        SnsMethodCalculate.markStartTimeMs("access$getMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        AdLandingPagePickCardTipView adLandingPagePickCardTipView = this.f152954d;
                        boolean z16 = adLandingPagePickCardTipView.f152950g;
                        SnsMethodCalculate.markEndTimeMs("access$getMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        sb6.append(z16);
                        m2.j("AdLandingPagePickCardTipView", sb6.toString(), null);
                        SnsMethodCalculate.markStartTimeMs("access$getMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        boolean z17 = adLandingPagePickCardTipView.f152950g;
                        SnsMethodCalculate.markEndTimeMs("access$getMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        if (z17) {
                            adLandingPagePickCardTipView.a();
                            SnsMethodCalculate.markStartTimeMs("access$setMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                            adLandingPagePickCardTipView.f152950g = false;
                            SnsMethodCalculate.markEndTimeMs("access$setMHasPauseFlag$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
                        }
                        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView$initLifeCycleListener$1$1");
                    }
                });
            }
        }
        SnsMethodCalculate.markEndTimeMs("initLifeCycleListener", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView");
    }
}
