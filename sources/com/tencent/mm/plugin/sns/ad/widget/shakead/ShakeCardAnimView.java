package com.tencent.mm.plugin.sns.ad.widget.shakead;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import is4.a;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import oy1.e;
import qv3.c;
import qy1.d;
import uq3.o;
import vn.w0;
import wv3.h;
import wv3.j;
import wv3.n;
import wv3.p;
import wv3.q;

/* loaded from: classes4.dex */
public class ShakeCardAnimView extends FrameLayout {

    /* renamed from: o */
    public static final /* synthetic */ int f154033o = 0;

    /* renamed from: d */
    public Context f154034d;

    /* renamed from: e */
    public MMPAGView f154035e;

    /* renamed from: f */
    public o f154036f;

    /* renamed from: g */
    public CardAnimView f154037g;

    /* renamed from: h */
    public GLCardAnimView f154038h;

    /* renamed from: i */
    public boolean f154039i;

    /* renamed from: m */
    public boolean f154040m;

    /* renamed from: n */
    public q f154041n;

    public ShakeCardAnimView(Context context, AttributeSet attributeSet) {
        boolean z16;
        super(context, attributeSet);
        this.f154039i = false;
        this.f154040m = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        this.f154034d = context;
        SnsMethodCalculate.markStartTimeMs("isUseGLCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_shake_anim_gl, 0);
            z16 = iSa > 0;
            m2.j("ShakeCardAnimView", "isUseGLCardView, exptValue=" + iSa, null);
            SnsMethodCalculate.markEndTimeMs("isUseGLCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        } catch (Throwable th6) {
            m2.e("ShakeCardAnimView", "isUseGLCardView, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isUseGLCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            z16 = false;
        }
        this.f154039i = z16;
        Context context2 = this.f154034d;
        SnsMethodCalculate.markStartTimeMs("initCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        if (this.f154039i) {
            GLCardAnimView gLCardAnimView = new GLCardAnimView(context2);
            this.f154038h = gLCardAnimView;
            addView(gLCardAnimView, new FrameLayout.LayoutParams(-1, -1));
            g0.INSTANCE.y(1572, 15);
        } else {
            CardAnimView cardAnimView = new CardAnimView(context2);
            this.f154037g = cardAnimView;
            addView(cardAnimView, new FrameLayout.LayoutParams(-1, -1));
        }
        SnsMethodCalculate.markEndTimeMs("initCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        Context context3 = this.f154034d;
        SnsMethodCalculate.markStartTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        MMPAGView mMPAGView = new MMPAGView(context3);
        this.f154035e = mMPAGView;
        mMPAGView.o(d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        this.f154035e.a(new n(this));
        addView(this.f154035e, new FrameLayout.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
    }

    public static /* synthetic */ MMPAGView a(ShakeCardAnimView shakeCardAnimView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        MMPAGView mMPAGView = shakeCardAnimView.f154035e;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        return mMPAGView;
    }

    public static boolean b(ShakeCardAnimView shakeCardAnimView) {
        int[] iArrC;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        shakeCardAnimView.getClass();
        SnsMethodCalculate.markStartTimeMs("isForceLocalLowPag", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        boolean z16 = false;
        try {
            iArrC = ka.c(shakeCardAnimView.f154034d);
            m2.j("ShakeCardAnimView", "w=" + iArrC[0] + ", h=" + iArrC[1], null);
        } catch (Throwable th6) {
            m2.e("ShakeCardAnimView", "isForceLocalLowPag, exp=" + th6.toString(), null);
        }
        if (iArrC[0] * iArrC[1] <= 921600 || shakeCardAnimView.d()) {
            m2.j("ShakeCardAnimView", "isLowPerformanceDevice, ret=true", null);
            g0.INSTANCE.y(1572, 9);
            SnsMethodCalculate.markEndTimeMs("isForceLocalLowPag", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            z16 = true;
        } else {
            m2.j("ShakeCardAnimView", "isLowPerformanceDevice, ret=false", null);
            SnsMethodCalculate.markEndTimeMs("isForceLocalLowPag", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        return z16;
    }

    public final void c(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        MMPAGView mMPAGView = this.f154035e;
        if (mMPAGView == null) {
            m2.e("ShakeCardAnimView", "initPagAnimViewData, mPAGAnimView==null", null);
            SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        } else {
            mMPAGView.post(new wv3.o(this, str, str2));
            SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        }
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("isInBlackList", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        try {
            boolean z16 = true;
            String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_ad_shake_pag_black_list, "", true);
            String strM = w0.m();
            if (TextUtils.isEmpty(strFa) || TextUtils.isEmpty(strM) || !strFa.toLowerCase().contains(strM.toLowerCase())) {
                z16 = false;
            }
            m2.j("ShakeCardAnimView", "isInBlackList, blackList=" + strFa + ", curDev=" + strM + ", ret=" + z16, null);
            SnsMethodCalculate.markEndTimeMs("isInBlackList", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            return z16;
        } catch (Throwable th6) {
            m2.e("ShakeCardAnimView", "isInBlackList, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isInBlackList", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            return false;
        }
    }

    public void e() {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("startCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        m2.j("ShakeCardAnimView", "startCardAnim", null);
        if (this.f154039i) {
            GLCardAnimView gLCardAnimView = this.f154038h;
            gLCardAnimView.getClass();
            SnsMethodCalculate.markStartTimeMs("startCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
            gLCardAnimView.f154031y = true;
            int iB = a.b(gLCardAnimView.f154024r, 140);
            c cVar = (c) gLCardAnimView.e(0);
            c cVar2 = (c) gLCardAnimView.e(4);
            int i16 = -iB;
            gLCardAnimView.k(cVar, 0, 500, i16);
            gLCardAnimView.k(cVar2, 0, 500, iB);
            c cVar3 = (c) gLCardAnimView.e(2);
            gLCardAnimView.f154029w = cVar3;
            cVar3.j(1.0f);
            SnsMethodCalculate.markStartTimeMs("playMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cVar3, "translationY", -((gLCardAnimView.getHeight() / 2) + (gLCardAnimView.f154026t / 2) + gLCardAnimView.f154027u), 0.0f);
            long j16 = 500;
            objectAnimatorOfFloat.setDuration(j16);
            objectAnimatorOfFloat.addListener(new h(gLCardAnimView, cVar3));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cVar3, "scaleX", 0.33333334f, 1.0f);
            objectAnimatorOfFloat2.setDuration(j16);
            str = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView";
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cVar3, "scaleY", 0.33333334f, 1.0f);
            objectAnimatorOfFloat3.setDuration(j16);
            objectAnimatorOfFloat.addListener(new j(gLCardAnimView));
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cVar3, "scaleX", 1.0f, 3.3333333f);
            objectAnimatorOfFloat4.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(cVar3, "scaleY", 1.0f, 3.3333333f);
            objectAnimatorOfFloat5.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(gLCardAnimView.f154028v, "scaleX", 0.33333334f, 1.0f);
            objectAnimatorOfFloat6.setDuration(j16);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(gLCardAnimView.f154028v, "scaleY", 0.33333334f, 1.0f);
            objectAnimatorOfFloat7.setDuration(j16);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).after(objectAnimatorOfFloat2);
            animatorSet.setStartDelay(100L);
            animatorSet.start();
            SnsMethodCalculate.markEndTimeMs("playMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
            c cVar4 = (c) gLCardAnimView.e(1);
            c cVar5 = (c) gLCardAnimView.e(3);
            gLCardAnimView.k(cVar4, 50, 500, i16);
            gLCardAnimView.k(cVar5, 50, 500, iB);
            str2 = "startCardAnim";
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
        } else {
            str = "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView";
            CardAnimView cardAnimView = this.f154037g;
            cardAnimView.getClass();
            SnsMethodCalculate.markStartTimeMs("startCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
            cardAnimView.f154022n = true;
            int iB2 = a.b(cardAnimView.f154015d, 140);
            View childAt = cardAnimView.getChildAt(0);
            View childAt2 = cardAnimView.getChildAt(4);
            int i17 = -iB2;
            cardAnimView.d(childAt, 0, 500, i17);
            cardAnimView.d(childAt2, 0, 500, iB2);
            View childAt3 = cardAnimView.getChildAt(2);
            cardAnimView.f154020i = childAt3;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(childAt3, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startCardAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            childAt3.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(childAt3, "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "startCardAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            SnsMethodCalculate.markStartTimeMs("playMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(childAt3, "translationY", -((cardAnimView.getHeight() / 2) + (cardAnimView.f154017f / 2) + cardAnimView.f154018g), 0.0f);
            long j17 = 500;
            objectAnimatorOfFloat8.setDuration(j17);
            objectAnimatorOfFloat8.addListener(new wv3.c(cardAnimView, childAt3));
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(childAt3, "scaleX", 0.33333334f, 1.0f);
            objectAnimatorOfFloat9.setDuration(j17);
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(childAt3, "scaleY", 0.33333334f, 1.0f);
            objectAnimatorOfFloat10.setDuration(j17);
            objectAnimatorOfFloat8.addListener(new wv3.e(cardAnimView));
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(childAt3, "scaleX", 1.0f, 3.3333333f);
            objectAnimatorOfFloat11.setDuration(j17);
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(childAt3, "scaleY", 1.0f, 3.3333333f);
            objectAnimatorOfFloat12.setDuration(j17);
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(cardAnimView.f154019h, "scaleX", 0.33333334f, 1.0f);
            objectAnimatorOfFloat13.setDuration(j17);
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(cardAnimView.f154019h, "scaleY", 0.33333334f, 1.0f);
            objectAnimatorOfFloat14.setDuration(j17);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
            animatorSet2.play(objectAnimatorOfFloat11).with(objectAnimatorOfFloat12).with(objectAnimatorOfFloat13).with(objectAnimatorOfFloat14).after(objectAnimatorOfFloat9);
            animatorSet2.setStartDelay(100L);
            animatorSet2.start();
            SnsMethodCalculate.markEndTimeMs("playMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
            View childAt4 = cardAnimView.getChildAt(1);
            View childAt5 = cardAnimView.getChildAt(3);
            cardAnimView.d(childAt4, 50, 500, i17);
            cardAnimView.d(childAt5, 50, 500, iB2);
            str2 = "startCardAnim";
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
        }
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("startPAGAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        m2.j("ShakeCardAnimView", "startPAGAnim", null);
        MMPAGView mMPAGView = this.f154035e;
        if (mMPAGView == null) {
            SnsMethodCalculate.markEndTimeMs("startPAGAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        } else {
            mMPAGView.post(new p(this));
            SnsMethodCalculate.markEndTimeMs("startPAGAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        }
    }

    public void setAnimCardView(View view) {
        SnsMethodCalculate.markStartTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        m2.j("ShakeCardAnimView", "setAnimCardView", null);
        if (this.f154039i) {
            this.f154038h.setAnimCardView(view);
        } else {
            this.f154037g.setAnimCardView(view);
        }
        SnsMethodCalculate.markEndTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
    }

    public void setOnCardAnimListener(q qVar) {
        SnsMethodCalculate.markStartTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
        this.f154041n = qVar;
        if (this.f154039i) {
            this.f154038h.setOnCardAnimListener(qVar);
        } else {
            this.f154037g.setOnCardAnimListener(qVar);
        }
        SnsMethodCalculate.markEndTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
    }
}
