package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.webview.FinderWebViewHelper;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.s6;
import wq4.am;

/* loaded from: classes4.dex */
public final class g2 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {
    public FrameLayout A;
    public ImageView B;
    public ImageView C;
    public TextView D;
    public TextView E;
    public FrameLayout F;
    public View G;
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 H;
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 I;

    /* renamed from: J, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 f153092J;
    public MMProcessBar K;
    public View L;
    public com.tencent.mm.plugin.finder.webview.p0 M;
    public q1 N;
    public float P;
    public String Q;
    public final Handler R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public String W;
    public int X;
    public boolean Y;
    public final Runnable Z;

    /* renamed from: p0, reason: collision with root package name */
    public List f153093p0;

    /* renamed from: s, reason: collision with root package name */
    public final js3.u f153094s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f153095t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f153096u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f153097v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f153098w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f153099x;

    /* renamed from: x0, reason: collision with root package name */
    public final v1 f153100x0;

    /* renamed from: y, reason: collision with root package name */
    public FrameLayout f153101y;

    /* renamed from: z, reason: collision with root package name */
    public FrameLayout f153102z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(Context context, js3.u mCompInfo, ViewGroup viewGroup) {
        super(context, mCompInfo, viewGroup);
        kotlin.jvm.internal.o.g(mCompInfo, "mCompInfo");
        this.f153094s = mCompInfo;
        this.P = 1.0f;
        this.Q = "";
        this.R = new Handler(Looper.getMainLooper());
        this.W = "";
        this.Z = new w1(this);
        this.f153100x0 = new v1(this);
    }

    public static final /* synthetic */ TextView L(g2 g2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPreAnimSubTitleTextView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        TextView textView = g2Var.E;
        SnsMethodCalculate.markEndTimeMs("access$getMPreAnimSubTitleTextView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return textView;
    }

    public static final /* synthetic */ TextView N(g2 g2Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMPreAnimTitleTextView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        TextView textView = g2Var.D;
        SnsMethodCalculate.markEndTimeMs("access$getMPreAnimTitleTextView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return textView;
    }

    public static final void O(g2 g2Var, TextView textView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$setBulletCommentItemViewEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setBulletCommentItemViewEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (z16) {
            if (textView != null) {
                textView.setClickable(true);
                g2Var.k0(textView, false);
            }
        } else if (textView != null) {
            textView.setClickable(false);
            g2Var.k0(textView, true);
        }
        SnsMethodCalculate.markEndTimeMs("setBulletCommentItemViewEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$setBulletCommentItemViewEnable", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public static final void P(g2 g2Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$startReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "startReqCardAnim", null);
        ImageView imageView = g2Var.B;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView.setVisibility(0);
        ImageView imageView2 = g2Var.B;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView2.setAlpha(1.0f);
        float f16 = g2Var.f155306d.getResources().getDisplayMetrics().density * (-4000);
        ImageView imageView3 = g2Var.B;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView3.setCameraDistance(f16);
        ImageView imageView4 = g2Var.B;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView4, "translationY", g2Var.f155313n.getLayoutParams().height / 2.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(g2Var.Y());
        objectAnimatorOfFloat.setDuration(1000L);
        ImageView imageView5 = g2Var.B;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView5, "rotationY", 720.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(g2Var.Y());
        objectAnimatorOfFloat2.setDuration(1500L);
        ImageView imageView6 = g2Var.B;
        if (imageView6 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView6, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setInterpolator(g2Var.Y());
        objectAnimatorOfFloat3.setDuration(500L);
        objectAnimatorOfFloat3.setStartDelay(1500 - objectAnimatorOfFloat3.getDuration());
        objectAnimatorOfFloat2.addListener(new d2(g2Var, z16));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("startReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$startReqCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean A(JSONArray jSONArray) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        JSONObject jSONObject = new JSONObject();
        if (B(jSONObject)) {
            String str = this.Q;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("cardId", str);
            if (jSONArray != null) {
                jSONArray.put(jSONObject);
            }
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153092J;
        if (a2Var != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (a2Var.B(jSONObject2) && jSONArray != null) {
                jSONArray.put(jSONObject2);
            }
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var2 = this.I;
        if (a2Var2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            if (a2Var2.B(jSONObject3) && jSONArray != null) {
                jSONArray.put(jSONObject3);
            }
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var3 = this.H;
        if (a2Var3 != null) {
            JSONObject jSONObject4 = new JSONObject();
            if (a2Var3.B(jSONObject4) && jSONArray != null) {
                jSONArray.put(jSONObject4);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        super.G();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153092J;
        if (a2Var != null) {
            a2Var.G();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var2 = this.H;
        if (a2Var2 != null) {
            a2Var2.G();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var3 = this.I;
        if (a2Var3 != null) {
            a2Var3.G();
        }
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        super.H();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153092J;
        if (a2Var != null) {
            a2Var.H();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var2 = this.H;
        if (a2Var2 != null) {
            a2Var2.H();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var3 = this.I;
        if (a2Var3 != null) {
            a2Var3.H();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        super.I();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "viewWillDestroy", null);
        this.R.removeCallbacksAndMessages(null);
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153092J;
        if (a2Var != null) {
            a2Var.I();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var2 = this.H;
        if (a2Var2 != null) {
            a2Var2.I();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var3 = this.I;
        if (a2Var3 != null) {
            a2Var3.I();
        }
        com.tencent.mm.plugin.finder.webview.p0 p0Var = this.M;
        if (p0Var != null) {
            p0Var.release();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        super.K();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.f153092J;
        if (a2Var != null) {
            a2Var.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var2 = this.H;
        if (a2Var2 != null) {
            a2Var2.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var3 = this.I;
        if (a2Var3 != null) {
            a2Var3.K();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final TextView Q(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("createTextView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        int iR = pw3.l0.r(24);
        TextView textView = new TextView(this.f155306d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = pw3.l0.r(i17);
        layoutParams.leftMargin = iR;
        layoutParams.rightMargin = iR;
        textView.setLayoutParams(layoutParams);
        pw3.l0.o0(textView, i16);
        textView.setTextColor(Color.parseColor(str));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        SnsMethodCalculate.markEndTimeMs("createTextView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return textView;
    }

    public final TextView S(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("createTextViewWithBottomMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        int iR = pw3.l0.r(24);
        TextView textView = new TextView(this.f155306d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = pw3.l0.r(i17);
        layoutParams.leftMargin = iR;
        layoutParams.rightMargin = iR;
        textView.setLayoutParams(layoutParams);
        pw3.l0.o0(textView, i16);
        textView.setTextColor(Color.parseColor(str));
        textView.setSingleLine(true);
        SnsMethodCalculate.markEndTimeMs("createTextViewWithBottomMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return textView;
    }

    public final String T() {
        String strX;
        SnsMethodCalculate.markStartTimeMs("doSelectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        q1 q1Var = this.N;
        boolean z16 = true;
        if (q1Var != null) {
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.u uVar = (com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.u) q1Var;
            SnsMethodCalculate.markStartTimeMs("onGetServerCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$22");
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = uVar.f153424c;
            i0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getEggCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            strX = i0Var.f153384h.f153373a;
            SnsMethodCalculate.markEndTimeMs("getEggCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            if (TextUtils.isEmpty(strX)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 4);
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.h(com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0.a(i0Var).r7(), "", 2);
            } else {
                com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.h(com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0.a(i0Var).r7(), strX, 1);
            }
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageEggCardHelper", "checkShowHalfEggCard pageId=" + uVar.f153422a + ", reqDuration=" + (System.currentTimeMillis() - uVar.f153423b) + ", ret=" + strX, null);
            SnsMethodCalculate.markEndTimeMs("onGetServerCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$22");
        } else {
            strX = null;
        }
        if (strX != null && strX.length() != 0) {
            z16 = false;
        }
        if (z16) {
            strX = X();
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "onGetServerCardId empty, defaultId=" + strX, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "onGetServerCardId cardId=" + strX, null);
        }
        j0(strX);
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.j(s().i(), strX);
        AdLandingPagesProxy.getInstance().notifyFinderCnyEggCardResult(s().i(), strX);
        SnsMethodCalculate.markEndTimeMs("doSelectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return strX;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U(js3.q r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.g2.U(js3.q):void");
    }

    public final void V(FrameLayout frameLayout, View view, float f16) {
        SnsMethodCalculate.markStartTimeMs("fitCenterChild", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        try {
            if (f16 < (frameLayout.getLayoutParams().width * 1.0f) / frameLayout.getLayoutParams().height) {
                int i16 = (int) (f16 * frameLayout.getLayoutParams().height);
                int i17 = (frameLayout.getLayoutParams().width - i16) / 2;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = i16;
                layoutParams2.height = frameLayout.getLayoutParams().height;
                layoutParams2.leftMargin = i17;
                layoutParams2.gravity = 3;
            } else {
                int i18 = (int) (frameLayout.getLayoutParams().width / f16);
                int i19 = (frameLayout.getLayoutParams().height - i18) / 2;
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.width = frameLayout.getLayoutParams().width;
                layoutParams4.height = i18;
                layoutParams4.topMargin = i19;
                layoutParams4.gravity = 48;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "fitCenterChild, exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("fitCenterChild", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final List W(js3.q qVar) {
        SnsMethodCalculate.markStartTimeMs("getCardBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        qVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        int i16 = qVar.f283990j;
        SnsMethodCalculate.markEndTimeMs("getBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        js3.u uVar = this.f153094s;
        if (i16 == 1) {
            uVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getPositiveBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
            List list = uVar.M;
            SnsMethodCalculate.markEndTimeMs("getPositiveBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
            SnsMethodCalculate.markEndTimeMs("getCardBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            return list;
        }
        SnsMethodCalculate.markStartTimeMs("getBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        int i17 = qVar.f283990j;
        SnsMethodCalculate.markEndTimeMs("getBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        if (i17 != 2) {
            SnsMethodCalculate.markEndTimeMs("getCardBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            return null;
        }
        uVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getNegativeBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        List list2 = uVar.N;
        SnsMethodCalculate.markEndTimeMs("getNegativeBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        SnsMethodCalculate.markEndTimeMs("getCardBulletCommentList", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return list2;
    }

    public final String X() {
        SnsMethodCalculate.markStartTimeMs("getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        js3.u uVar = this.f153094s;
        Iterator it = ((ArrayList) uVar.c()).iterator();
        while (it.hasNext()) {
            js3.q qVar = (js3.q) it.next();
            qVar.getClass();
            SnsMethodCalculate.markStartTimeMs("isDefaultCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
            boolean z16 = qVar.f283985e;
            SnsMethodCalculate.markEndTimeMs("isDefaultCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
            if (z16) {
                String strA = qVar.a();
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "getDefaultCardId, findXmlDetault=" + strA, null);
                SnsMethodCalculate.markEndTimeMs("getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
                return strA;
            }
        }
        if (((ArrayList) uVar.c()).size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "getDefaultCardId, empty", null);
            SnsMethodCalculate.markEndTimeMs("getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            return "";
        }
        String strA2 = ((js3.q) ((ArrayList) uVar.c()).get(0)).a();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "getDefaultCardId, findFirstCard=" + strA2, null);
        SnsMethodCalculate.markEndTimeMs("getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return strA2;
    }

    public final Interpolator Y() {
        SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return pathInterpolator;
    }

    public final Interpolator Z() {
        SnsMethodCalculate.markStartTimeMs("getPreAnimEaseInInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        PathInterpolator pathInterpolator = new PathInterpolator(0.25f, 0.11f, 0.2f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getPreAnimEaseInInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return pathInterpolator;
    }

    public final Interpolator a0() {
        SnsMethodCalculate.markStartTimeMs("getPreAnimEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getPreAnimEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return pathInterpolator;
    }

    public final int b0(float f16) {
        SnsMethodCalculate.markStartTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        int i16 = (int) (f16 * this.P);
        SnsMethodCalculate.markEndTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return i16;
    }

    public final void c0() {
        SnsMethodCalculate.markStartTimeMs("iniContentVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "initCardViewVisibility", null);
        ImageView imageView = this.f153096u;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mBgView");
            throw null;
        }
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        TextView textView = this.f153097v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mTopTitleView");
            throw null;
        }
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        TextView textView2 = this.f153098w;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("mTitleView");
            throw null;
        }
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        TextView textView3 = this.f153099x;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mDescView");
            throw null;
        }
        textView3.setVisibility(4);
        textView3.setAlpha(0.0f);
        FrameLayout frameLayout = this.f153102z;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("mCenterCompContainer");
            throw null;
        }
        frameLayout.setVisibility(4);
        frameLayout.setAlpha(0.0f);
        frameLayout.removeAllViews();
        FrameLayout frameLayout2 = this.A;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("mBtnCompContainer");
            throw null;
        }
        frameLayout2.setVisibility(4);
        frameLayout2.setAlpha(0.0f);
        frameLayout2.removeAllViews();
        ImageView imageView2 = this.B;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        imageView2.setVisibility(4);
        imageView2.setAlpha(0.0f);
        View view = this.L;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "iniContentVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "iniContentVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "iniContentVisibility", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "iniContentVisibility", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        FrameLayout frameLayout3 = this.F;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(4);
            frameLayout3.setAlpha(0.0f);
        }
        ImageView imageView3 = this.C;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("mPreAnimImageView");
            throw null;
        }
        imageView3.setVisibility(4);
        imageView3.setAlpha(0.0f);
        TextView textView4 = this.D;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
            throw null;
        }
        textView4.setVisibility(4);
        textView4.setAlpha(0.0f);
        TextView textView5 = this.E;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
            throw null;
        }
        textView5.setVisibility(4);
        textView5.setAlpha(0.0f);
        SnsMethodCalculate.markEndTimeMs("iniContentVisibility", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void d0(View view, float f16) {
        SnsMethodCalculate.markStartTimeMs("relativeBottomMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        kotlin.jvm.internal.o.g(view, "<this>");
        int iB0 = b0(f16);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iB0;
        SnsMethodCalculate.markEndTimeMs("relativeBottomMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void e0(TextView textView, float f16) {
        SnsMethodCalculate.markStartTimeMs("relativeFontSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        textView.setTextSize(0, b0(f16));
        SnsMethodCalculate.markEndTimeMs("relativeFontSize", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void f0(View view, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("relativeLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        kotlin.jvm.internal.o.g(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (f16 >= 0.0f) {
                layoutParams.width = b0(f16);
            }
            if (f17 >= 0.0f) {
                layoutParams.height = b0(f17);
            }
        }
        SnsMethodCalculate.markEndTimeMs("relativeLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        c0();
        js3.u uVar = this.f153094s;
        js3.t tVarB = uVar.b();
        tVarB.getClass();
        SnsMethodCalculate.markStartTimeMs("getAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
        String str = tVarB.f283994a;
        SnsMethodCalculate.markEndTimeMs("getAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
        boolean z16 = true;
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                ImageView imageView = this.B;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("mAnimView");
                    throw null;
                }
                bv3.z.h(str, imageView);
            }
        }
        ImageView imageView2 = this.f153096u;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mBgView");
            throw null;
        }
        imageView2.setImageDrawable(null);
        SnsMethodCalculate.markStartTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        String str2 = uVar.I;
        SnsMethodCalculate.markEndTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
        if (!(str2 == null || str2.length() == 0)) {
            SnsMethodCalculate.markStartTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
            String str3 = uVar.I;
            SnsMethodCalculate.markEndTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
            bv3.z.h(str3, imageView2);
        }
        ImageView imageView3 = this.C;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("mPreAnimImageView");
            throw null;
        }
        imageView3.setImageResource(R.raw.ad_native_half_egg_pre_anim_default);
        String strA = uVar.d().a();
        if (strA != null && strA.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            bv3.z.h(uVar.d().a(), imageView3);
        }
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void g0(View view, float f16) {
        SnsMethodCalculate.markStartTimeMs("relativeTopMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        kotlin.jvm.internal.o.g(view, "<this>");
        int iB0 = b0(f16);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iB0;
        SnsMethodCalculate.markEndTimeMs("relativeTopMargin", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void h0(nx3.n0 n0Var, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (n0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "reportAutoJumpH5, landingPageData==null", null);
            SnsMethodCalculate.markEndTimeMs("reportAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String strO = n0Var.o();
            boolean z16 = x8.f182599a;
            if (strO == null) {
                strO = "";
            }
            jSONObject.put("uxinfo", strO);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, n0Var.l());
            JSONObject jSONObject2 = new JSONObject();
            String strE = n0Var.e();
            if (strE == null) {
                strE = "";
            }
            jSONObject2.put("canvasId", strE);
            String strI = n0Var.i();
            if (strI == null) {
                strI = "";
            }
            jSONObject2.put("pageId", strI);
            if (str == null) {
                str = "";
            }
            jSONObject2.put("cardId", str);
            jSONObject2.put("cardIdType", i16);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            pw3.l0.a("finder_cny_auto_jump_h5", string);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "reportAutoJumpH5, content=".concat(string), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "reportAutoJumpH5 exp:" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAutoJumpH5", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        MMWebView withInitWebView;
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        String strH = s().h();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "initData, cfg=" + strH, null);
        if (!(strH == null || strH.length() == 0)) {
            try {
                JSONObject jSONObject = new JSONObject(strH);
                this.V = jSONObject.optLong("finderFeedId");
                String strOptString = jSONObject.optString("finderJumpId", "");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                this.W = strOptString;
                this.X = jSONObject.optInt("commentScene");
                this.Y = jSONObject.optBoolean("finderEnableDanmaku", false);
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "initData, finderConfig=" + strH, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "initData, exp=" + e16 + ", cfg=" + strH, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markStartTimeMs("doCustomLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "doCustomLayout", null);
        Context context = this.f155306d;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(this.f155315p, this.f155316q));
        this.f153095t = frameLayout;
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f153096u = imageView;
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = pw3.l0.r(36);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        s6 s6Var = (s6) bv4.n0.c(s6.class);
        kotlin.jvm.internal.o.f(context, "context");
        ((j00.p) s6Var).getClass();
        am amVar = new am();
        amVar.f394891e = UUID.randomUUID().toString();
        amVar.f394892f = "";
        FinderWebViewHelper finderWebViewHelper = new FinderWebViewHelper(context, amVar, null, 89, null, 20, null);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        finderWebViewHelper.setDialogWindow(activity != null ? activity.getWindow() : null);
        this.M = finderWebViewHelper;
        finderWebViewHelper.addWebViewStateListener(new s1(this));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        com.tencent.mm.plugin.finder.webview.p0 p0Var = this.M;
        if (p0Var == null || (withInitWebView = p0Var.getWithInitWebView()) == null) {
            withInitWebView = null;
        } else {
            withInitWebView.setVisibility(4);
            withInitWebView.setAlpha(0.0f);
            withInitWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.L = withInitWebView;
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--createWebView, t1=" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ", t2=" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        MMProcessBar mMProcessBar = new MMProcessBar(context);
        int iR = pw3.l0.r(20);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iR, iR);
        layoutParams2.gravity = 17;
        mMProcessBar.setLayoutParams(layoutParams2);
        mMProcessBar.setBackgroundResource(R.drawable.avm);
        mMProcessBar.setVisibility(4);
        this.K = mMProcessBar;
        FrameLayout frameLayout2 = this.f153095t;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("mRoot");
            throw null;
        }
        ImageView imageView2 = this.f153096u;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mBgView");
            throw null;
        }
        frameLayout2.addView(imageView2);
        View view = this.L;
        if (view != null) {
            FrameLayout frameLayout3 = this.f153095t;
            if (frameLayout3 == null) {
                kotlin.jvm.internal.o.o("mRoot");
                throw null;
            }
            frameLayout3.addView(view);
            FrameLayout frameLayout4 = this.f153095t;
            if (frameLayout4 == null) {
                kotlin.jvm.internal.o.o("mRoot");
                throw null;
            }
            frameLayout4.addView(this.K);
        }
        FrameLayout frameLayout5 = this.f153095t;
        if (frameLayout5 == null) {
            kotlin.jvm.internal.o.o("mRoot");
            throw null;
        }
        frameLayout5.addView(linearLayout);
        this.f153097v = Q("#EFB600", R.dimen.a_j, 16);
        this.f153098w = Q("#000000", R.dimen.a_k, 20);
        this.f153099x = Q("#80000000", R.dimen.a_i, 10);
        FrameLayout frameLayout6 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(pw3.l0.r(174), pw3.l0.r(233));
        layoutParams3.topMargin = pw3.l0.r(25);
        frameLayout6.setLayoutParams(layoutParams3);
        this.f153101y = frameLayout6;
        FrameLayout frameLayout7 = new FrameLayout(context);
        frameLayout7.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f153102z = frameLayout7;
        ImageView imageView3 = new ImageView(context);
        imageView3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        js3.t tVarB = this.f153094s.b();
        tVarB.getClass();
        SnsMethodCalculate.markStartTimeMs("getBgColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
        String str = tVarB.f283995b;
        SnsMethodCalculate.markEndTimeMs("getBgColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                try {
                    imageView3.setImageDrawable(new ColorDrawable(Color.parseColor(str)));
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "parseColor exp=".concat(str), null);
                }
            }
        }
        this.B = imageView3;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f155308f = -16777216;
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams4.topMargin = pw3.l0.r(36);
        relativeLayout.setLayoutParams(layoutParams4);
        relativeLayout.setClipChildren(false);
        FrameLayout frameLayout8 = this.f153095t;
        if (frameLayout8 == null) {
            kotlin.jvm.internal.o.o("mRoot");
            throw null;
        }
        frameLayout8.addView(relativeLayout);
        ImageView imageView4 = new ImageView(context);
        imageView4.setLayoutParams(new RelativeLayout.LayoutParams(148, 148));
        ViewGroup.LayoutParams layoutParams5 = imageView4.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null) {
            layoutParams6.addRule(13, -1);
        }
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setId(View.generateViewId());
        this.C = imageView4;
        TextView textViewS = S("#CC9C00", R.dimen.a_k, 64);
        textViewS.setId(View.generateViewId());
        ImageView imageView5 = this.C;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o("mPreAnimImageView");
            throw null;
        }
        int id6 = imageView5.getId();
        ViewGroup.LayoutParams layoutParams7 = textViewS.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            layoutParams8.addRule(2, id6);
        }
        ViewGroup.LayoutParams layoutParams9 = textViewS.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams10 = layoutParams9 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            layoutParams10.addRule(14, -1);
        }
        textViewS.setGravity(er3.a.d());
        this.E = textViewS;
        TextView textViewS2 = S("#CC9C00", R.dimen.a_k, 16);
        TextView textView = this.E;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
            throw null;
        }
        int id7 = textView.getId();
        ViewGroup.LayoutParams layoutParams11 = textViewS2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams12 = layoutParams11 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            layoutParams12.addRule(2, id7);
        }
        ViewGroup.LayoutParams layoutParams13 = textViewS2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams14 = layoutParams13 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams13 : null;
        if (layoutParams14 != null) {
            layoutParams14.addRule(14, -1);
        }
        textViewS2.setGravity(er3.a.d());
        this.D = textViewS2;
        ImageView imageView6 = this.C;
        if (imageView6 == null) {
            kotlin.jvm.internal.o.o("mPreAnimImageView");
            throw null;
        }
        relativeLayout.addView(imageView6);
        TextView textView2 = this.D;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("mPreAnimTitleTextView");
            throw null;
        }
        relativeLayout.addView(textView2);
        TextView textView3 = this.E;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mPreAnimSubTitleTextView");
            throw null;
        }
        relativeLayout.addView(textView3);
        FrameLayout frameLayout9 = this.f153101y;
        if (frameLayout9 == null) {
            kotlin.jvm.internal.o.o("mCenterContainer");
            throw null;
        }
        FrameLayout frameLayout10 = this.f153102z;
        if (frameLayout10 == null) {
            kotlin.jvm.internal.o.o("mCenterCompContainer");
            throw null;
        }
        frameLayout9.addView(frameLayout10);
        FrameLayout frameLayout11 = this.f153101y;
        if (frameLayout11 == null) {
            kotlin.jvm.internal.o.o("mCenterContainer");
            throw null;
        }
        ImageView imageView7 = this.B;
        if (imageView7 == null) {
            kotlin.jvm.internal.o.o("mAnimView");
            throw null;
        }
        frameLayout11.addView(imageView7);
        FrameLayout frameLayout12 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams15.topMargin = pw3.l0.r(32);
        frameLayout12.setLayoutParams(layoutParams15);
        this.A = frameLayout12;
        FrameLayout frameLayout13 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams16.topMargin = pw3.l0.r(24);
        frameLayout13.setLayoutParams(layoutParams16);
        this.F = frameLayout13;
        TextView textView4 = this.f153097v;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("mTopTitleView");
            throw null;
        }
        linearLayout.addView(textView4);
        TextView textView5 = this.f153098w;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("mTitleView");
            throw null;
        }
        linearLayout.addView(textView5);
        TextView textView6 = this.f153099x;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("mDescView");
            throw null;
        }
        linearLayout.addView(textView6);
        FrameLayout frameLayout14 = this.f153101y;
        if (frameLayout14 == null) {
            kotlin.jvm.internal.o.o("mCenterContainer");
            throw null;
        }
        linearLayout.addView(frameLayout14);
        FrameLayout frameLayout15 = this.A;
        if (frameLayout15 == null) {
            kotlin.jvm.internal.o.o("mBtnCompContainer");
            throw null;
        }
        linearLayout.addView(frameLayout15);
        linearLayout.addView(this.F);
        FrameLayout frameLayout16 = this.f153095t;
        if (frameLayout16 == null) {
            kotlin.jvm.internal.o.o("mRoot");
            throw null;
        }
        SnsMethodCalculate.markEndTimeMs("doCustomLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return frameLayout16;
    }

    public final boolean i0(String str) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        js3.u uVar = this.f153094s;
        if (((ArrayList) uVar.c()).size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "selectCard, cardId=" + str + ", cardInfoList empty", null);
            SnsMethodCalculate.markEndTimeMs("selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            return false;
        }
        Iterator it = ((ArrayList) uVar.c()).iterator();
        while (it.hasNext()) {
            js3.q qVar = (js3.q) it.next();
            String strA = qVar.a();
            if (strA != null && strA.equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "selectCard, cardId=" + str + ", cardCount=" + ((ArrayList) uVar.c()).size(), null);
                U(qVar);
                SnsMethodCalculate.markEndTimeMs("selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "selectCard, cardId=" + str + ", by default, cardCount=" + ((ArrayList) uVar.c()).size(), null);
        U((js3.q) ((ArrayList) uVar.c()).get(0));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 7);
        SnsMethodCalculate.markEndTimeMs("selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        super.j();
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void j0(String str) {
        SnsMethodCalculate.markStartTimeMs("selectCardFromUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "selectCardFromUI, isSelectedBefore=" + this.S + ", cardId=" + str, null);
        if (!this.S) {
            this.S = i0(str);
        }
        SnsMethodCalculate.markEndTimeMs("selectCardFromUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    public final void k0(View view, boolean z16) {
        Drawable drawable;
        SnsMethodCalculate.markStartTimeMs("showBulletCommentViewDisableMask", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (z16) {
            try {
                drawable = this.f155306d.getDrawable(R.drawable.cqh);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "showBulletCommentViewDisableMask ex=" + e16, null);
            }
        } else {
            drawable = null;
        }
        view.setForeground(drawable);
        SnsMethodCalculate.markEndTimeMs("showBulletCommentViewDisableMask", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0(boolean r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.g2.l0(boolean):void");
    }

    public final void m0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showH5Content", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "showH5Content, directShow=" + z16, null);
        View view = this.L;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "showH5Content", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent", "showH5Content", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        MMProcessBar mMProcessBar = this.K;
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(0);
        }
        MMProcessBar mMProcessBar2 = this.K;
        if (mMProcessBar2 != null) {
            mMProcessBar2.d();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        SnsMethodCalculate.markStartTimeMs("getEaseInInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getEaseInInterpolator", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new a2(this));
        valueAnimatorOfFloat.start();
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 5);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 6);
        }
        SnsMethodCalculate.markEndTimeMs("showH5Content", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
    }
}
