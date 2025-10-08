package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class y extends a2 {
    public final ViewGroup A;
    public o2 B;
    public boolean C;
    public int D;
    public final boolean E;
    public boolean F;
    public final IListener G;
    public final boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f156107J;
    public AnimatorSet K;
    public AnimatorSet L;
    public final Handler M;

    /* renamed from: s, reason: collision with root package name */
    public final Context f156108s;

    /* renamed from: t, reason: collision with root package name */
    public final nx3.j0 f156109t;

    /* renamed from: u, reason: collision with root package name */
    public View f156110u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f156111v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f156112w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f156113x;

    /* renamed from: y, reason: collision with root package name */
    public FrameLayout f156114y;

    /* renamed from: z, reason: collision with root package name */
    public RoundedCornerFrameLayout f156115z;

    /* JADX WARN: Multi-variable type inference failed */
    public y(Context context, nx3.j0 j0Var, ViewGroup viewGroup) {
        super(context, j0Var, viewGroup);
        this.C = false;
        this.D = 0;
        this.G = null;
        this.H = false;
        this.I = false;
        this.f156107J = false;
        this.K = null;
        this.L = null;
        this.M = new t(this, Looper.getMainLooper());
        this.f156108s = context;
        this.A = viewGroup;
        this.f156109t = j0Var;
        this.E = j0Var.f315134q == 141;
        boolean z16 = j0Var.f315133p == 1;
        this.H = z16;
        g();
        j();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "refreshView, cid=" + j0Var.f315124d + ", hash=" + hashCode(), null);
        if ((context instanceof androidx.lifecycle.y) && z16) {
            AdLandingFloatBarCompWrapper$1 adLandingFloatBarCompWrapper$1 = new AdLandingFloatBarCompWrapper$1(this, (androidx.lifecycle.y) context);
            this.G = adLandingFloatBarCompWrapper$1;
            adLandingFloatBarCompWrapper$1.alive();
        }
    }

    public static /* synthetic */ boolean L(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        boolean z16 = yVar.I;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return z16;
    }

    public static /* synthetic */ boolean N(y yVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        yVar.f156107J = z16;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return z16;
    }

    public static /* synthetic */ boolean O(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        boolean z16 = yVar.F;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        nx3.j0 j0Var = this.f156109t;
        if (j0Var == null) {
            StringBuilder sb6 = new StringBuilder("kvReport, mFloatBarInfo==null?");
            sb6.append(j0Var == null);
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return false;
        }
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return false;
        }
        try {
            jSONObject.put("clickCount", this.D);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "kv=" + jSONObject.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("AdLandingFloatBarCompWrapper", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        super.H();
        o2 o2Var = this.B;
        if (o2Var != null) {
            o2Var.H();
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "viewWillAppear", null);
        o2 o2Var2 = this.B;
        if ((o2Var2 instanceof j5) && !((j5) o2Var2).U().isEnabled()) {
            this.C = false;
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        IListener iListener;
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        super.I();
        o2 o2Var = this.B;
        if (o2Var != null) {
            o2Var.I();
        }
        this.M.removeCallbacksAndMessages(null);
        if (this.H && (iListener = this.G) != null) {
            iListener.dead();
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.end();
            this.L.removeAllListeners();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        super.K();
        o2 o2Var = this.B;
        if (o2Var != null) {
            o2Var.K();
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "viewWillDisappear, exposureCount=" + p() + ", stayTime=" + u(), null);
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void P() {
        SnsMethodCalculate.markStartTimeMs("animationFloatBarExitSnsNativeUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (W()) {
            this.F = true;
            o2 o2Var = this.B;
            View viewU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).v() : null;
            if (viewU != null && this.B.v() != null) {
                viewU.clearAnimation();
                this.B.v().clearAnimation();
                if (viewU.getVisibility() == 0) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewU, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "animationFloatBarExitSnsNativeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewU.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewU, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "animationFloatBarExitSnsNativeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.B.K();
                }
            }
            if (this.f156110u.getVisibility() == 0) {
                this.f156110u.clearAnimation();
                View view = this.f156110u;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "animationFloatBarExitSnsNativeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "animationFloatBarExitSnsNativeUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                K();
            }
        } else if (this.H) {
            SnsMethodCalculate.markStartTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            Q(false, false);
            SnsMethodCalculate.markEndTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        } else {
            T(false, 0L);
        }
        SnsMethodCalculate.markEndTimeMs("animationFloatBarExitSnsNativeUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void Q(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (this.f156110u.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "mContentView doHide ", null);
            View view = this.f156110u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K();
            this.f156110u.clearAnimation();
            if (z16) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.5f);
                translateAnimation.setDuration(400L);
                if (z17) {
                    View view2 = this.f156110u;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = this.f156110u;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doHide", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    translateAnimation.setAnimationListener(new u(this));
                } else {
                    translateAnimation.setAnimationListener(new v(this));
                }
                this.f156110u.startAnimation(translateAnimation);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void S(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (this.f156110u.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "mContentView doShow ", null);
            View view = this.f156110u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "doShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            H();
            this.f156110u.clearAnimation();
            if (z16) {
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.5f, 1, 0.0f);
                translateAnimation.setInterpolator(new OvershootInterpolator(1.0f));
                translateAnimation.setDuration(700L);
                this.f156110u.startAnimation(translateAnimation);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void T(boolean z16, long j16) {
        SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (this.H) {
            SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        } else {
            Handler handler = this.M;
            handler.removeCallbacksAndMessages(null);
            handler.sendMessageDelayed(handler.obtainMessage(2, Boolean.valueOf(z16)), j16);
            SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        }
        SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void U() {
        SnsMethodCalculate.markStartTimeMs("hideAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        try {
            V();
            K();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("hideAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public final void V() {
        SnsMethodCalculate.markStartTimeMs("hideViews", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        o2 o2Var = this.B;
        View viewU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).v() : null;
        if (viewU != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewU, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewU.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewU, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view = this.f156110u;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "hideViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("hideViews", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public boolean W() {
        SnsMethodCalculate.markStartTimeMs("isAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        SnsMethodCalculate.markEndTimeMs("isAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return this.E;
    }

    public boolean X() {
        SnsMethodCalculate.markStartTimeMs("isForHalfScreenType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        nx3.j0 j0Var = this.f156109t;
        if (j0Var == null) {
            SnsMethodCalculate.markEndTimeMs("isForHalfScreenType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return false;
        }
        boolean z16 = j0Var.f315133p == 2;
        SnsMethodCalculate.markEndTimeMs("isForHalfScreenType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return z16;
    }

    public boolean Y() {
        SnsMethodCalculate.markStartTimeMs("isShowing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (!W()) {
            z = this.f156110u.getVisibility() == 0;
            SnsMethodCalculate.markEndTimeMs("isShowing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return z;
        }
        o2 o2Var = this.B;
        Button buttonU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).n0() : null;
        if ((buttonU == null || buttonU.getVisibility() != 0) && this.f156110u.getVisibility() != 0) {
            z = false;
        }
        SnsMethodCalculate.markEndTimeMs("isShowing", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        return z;
    }

    public final void Z(o2 o2Var, View view, Button button, Button button2, SnsTextProgressBar snsTextProgressBar, nx3.u uVar, float f16, int i16, int i17) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        ObjectAnimator objectAnimatorOfInt3;
        SnsMethodCalculate.markStartTimeMs("playEnterSnsAdNativeAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        AnimatorSet animatorSet = this.K;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.K = animatorSet2;
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f16, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setStartDelay(1000L);
        this.f156107J = true;
        objectAnimatorOfFloat.addListener(new w(this, o2Var, snsTextProgressBar, button, button2, view));
        objectAnimatorOfFloat.addUpdateListener(new x(this, uVar, button));
        GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
        Context context = this.f155306d;
        ObjectAnimator objectAnimatorOfInt4 = ObjectAnimator.ofInt(gradientDrawable, "color", is4.a.d(context, R.color.BW_0_Alpha_0_2), Color.parseColor(uVar.M));
        objectAnimatorOfInt4.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt4.setDuration(500L);
        objectAnimatorOfInt4.setStartDelay(1000L);
        ObjectAnimator objectAnimatorOfInt5 = ObjectAnimator.ofInt((GradientDrawable) button.getBackground(), "color", is4.a.d(context, R.color.BW_0_Alpha_0_2), Color.parseColor(uVar.M));
        objectAnimatorOfInt5.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt5.setDuration(500L);
        objectAnimatorOfInt5.setStartDelay(1000L);
        if (button2 != null) {
            objectAnimatorOfInt = ObjectAnimator.ofInt((GradientDrawable) button2.getBackground(), "color", is4.a.d(context, R.color.BW_0_Alpha_0_2), Color.parseColor(uVar.M));
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.setDuration(500L);
            objectAnimatorOfInt.setStartDelay(1000L);
        } else {
            objectAnimatorOfInt = null;
        }
        if (snsTextProgressBar != null) {
            objectAnimatorOfInt2 = ObjectAnimator.ofInt((GradientDrawable) snsTextProgressBar.getProgressDrawable(), "color", is4.a.d(context, R.color.BW_0_Alpha_0_2), Color.parseColor(uVar.M));
            objectAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt2.setDuration(500L);
            objectAnimatorOfInt2.setStartDelay(1000L);
        } else {
            objectAnimatorOfInt2 = null;
        }
        ObjectAnimator objectAnimatorOfInt6 = ObjectAnimator.ofInt(button, "textColor", is4.a.d(context, R.color.aaw), Color.parseColor(uVar.I));
        objectAnimatorOfInt6.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt6.setDuration(500L);
        objectAnimatorOfInt6.setStartDelay(1000L);
        if (button2 != null) {
            objectAnimatorOfInt3 = ObjectAnimator.ofInt(button2, "textColor", is4.a.d(context, R.color.aaw), Color.parseColor(uVar.I));
            objectAnimatorOfInt3.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt3.setDuration(500L);
            objectAnimatorOfInt3.setStartDelay(1000L);
        } else {
            objectAnimatorOfInt3 = null;
        }
        objectAnimatorOfInt6.addUpdateListener(new m(this, uVar, button));
        AnimatorSet animatorSet3 = this.L;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.L = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f156110u, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimator = objectAnimatorOfInt2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, ((this.f155315p - i16) / 2) - is4.a.b(context, 28));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(is4.a.b(context, 190), i16);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(is4.a.b(context, 40), i17);
        valueAnimatorOfInt.addUpdateListener(new n(this, view, uVar, button));
        valueAnimatorOfInt2.addUpdateListener(new o(this, view));
        this.L.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(valueAnimatorOfInt).with(valueAnimatorOfInt2);
        this.L.setInterpolator(new AccelerateDecelerateInterpolator());
        this.L.setDuration(1000L);
        this.L.setStartDelay(1500L);
        this.L.addListener(new p(this, view, i16, i17));
        if (objectAnimatorOfInt == null || objectAnimator == null || objectAnimatorOfInt3 == null) {
            this.K.play(objectAnimatorOfInt5).with(objectAnimatorOfInt4).with(objectAnimatorOfInt6).after(objectAnimatorOfFloat).before(this.L);
        } else {
            this.K.play(objectAnimatorOfInt5).with(objectAnimatorOfInt4).with(objectAnimatorOfInt).with(objectAnimator).with(objectAnimatorOfInt6).with(objectAnimatorOfInt3).after(objectAnimatorOfFloat).before(this.L);
        }
        this.K.start();
        SnsMethodCalculate.markEndTimeMs("playEnterSnsAdNativeAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void a0(boolean z16, long j16) {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (this.H) {
            SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            return;
        }
        Handler handler = this.M;
        handler.removeCallbacksAndMessages(null);
        handler.sendMessageDelayed(handler.obtainMessage(1, Boolean.valueOf(z16)), j16);
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    public void b0() {
        SnsMethodCalculate.markStartTimeMs("showAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        if (this.H) {
            if (!this.I) {
                SnsMethodCalculate.markEndTimeMs("showAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                return;
            } else if (this.f156107J) {
                SnsMethodCalculate.markEndTimeMs("showAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                return;
            }
        }
        try {
            d0();
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) this.f156108s;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("isOnPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolean z16 = snsAdNativeLandingPagesUI.R1;
            SnsMethodCalculate.markEndTimeMs("isOnPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (!z16) {
                H();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("showAnimationFloatBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c0() {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y.c0():void");
    }

    public final void d0() {
        SnsMethodCalculate.markStartTimeMs("showViews", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        o2 o2Var = this.B;
        View viewU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).v() : null;
        if (viewU != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewU, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "showViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewU.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewU, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "showViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view = this.f156110u;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "showViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "showViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("showViews", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        Context context = this.f156108s;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup = this.A;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.cpg, viewGroup, false);
        this.f156110u = viewInflate;
        this.f156111v = (ImageView) viewInflate.findViewById(R.id.f41521g94);
        this.f156112w = (TextView) viewInflate.findViewById(R.id.g9a);
        this.f156113x = (TextView) viewInflate.findViewById(R.id.f41520g93);
        this.f156114y = (FrameLayout) viewInflate.findViewById(R.id.g8v);
        ((RoundedCornerFrameLayout) viewInflate.findViewById(R.id.g8q)).setRadius(is4.a.b(context, 8));
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate.findViewById(R.id.g8r);
        this.f156115z = roundedCornerFrameLayout;
        roundedCornerFrameLayout.setRadius(is4.a.b(context, 4));
        viewGroup.addView(this.f156110u);
        if (this.E) {
            ViewGroup.LayoutParams layoutParams = this.f156110u.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.bottomMargin = is4.a.b(context, 42);
                this.f156110u.setLayoutParams(layoutParams2);
            }
        }
        View view = this.f156110u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        nx3.j0 j0Var = this.f156109t;
        if (TextUtils.isEmpty(j0Var.iconUrl)) {
            this.f156115z.setVisibility(8);
        } else {
            String str = j0Var.iconUrl;
            mx3.t0.c(str, false, j0Var.f315125e, 0, new q(this, str));
        }
        if (TextUtils.isEmpty(j0Var.G)) {
            this.f156112w.setVisibility(8);
        } else {
            this.f156112w.setText(j0Var.G);
            this.f156112w.setVisibility(0);
        }
        if (TextUtils.isEmpty(j0Var.H)) {
            this.f156113x.setVisibility(8);
        } else {
            this.f156113x.setText(j0Var.H);
            this.f156113x.setVisibility(0);
        }
        Button button = null;
        if (!TextUtils.isEmpty(j0Var.F)) {
            try {
                this.f156110u.setBackgroundColor(Color.parseColor(j0Var.F));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView backgroundColor, exp=" + e16.toString() + ", color=" + j0Var.F, null);
            }
        } else if (!TextUtils.isEmpty(j0Var.backgroundImg)) {
            mx3.t0.c(j0Var.backgroundImg, false, j0Var.f315125e, 0, new r(this));
        }
        if (!TextUtils.isEmpty(j0Var.I)) {
            try {
                this.f156112w.setTextColor(Color.parseColor(j0Var.I));
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView titleColor, exp=" + e17.toString() + ", color=" + j0Var.I, null);
            }
        }
        if (!TextUtils.isEmpty(j0Var.f315162J)) {
            try {
                this.f156113x.setTextColor(Color.parseColor(j0Var.f315162J));
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView descColor, exp=" + e18.toString() + ", color=" + j0Var.f315162J, null);
            }
        }
        this.f156114y.removeAllViews();
        a2 a2VarA = sa.a(this.f156108s, j0Var.P, this.f156114y, 0);
        if (a2VarA instanceof o2) {
            this.B = (o2) a2VarA;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "btnComp=" + a2VarA, null);
        }
        o2 o2Var = this.B;
        boolean z16 = this.E;
        boolean z17 = this.H;
        if (o2Var != null) {
            if (o2Var instanceof z2) {
                SnsMethodCalculate.markStartTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                ((z2) o2Var).f156141z = true;
                SnsMethodCalculate.markEndTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            } else if (o2Var instanceof u4) {
                SnsMethodCalculate.markStartTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                ((u4) o2Var).X = true;
                SnsMethodCalculate.markEndTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                if (z16 || z17) {
                    u4 u4Var = (u4) this.B;
                    u4Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("setFloatBarAnimationEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                    u4Var.E = false;
                    SnsMethodCalculate.markEndTimeMs("setFloatBarAnimationEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                }
            }
            View viewV = this.B.v();
            o2 o2Var2 = this.B;
            if (o2Var2 instanceof z2) {
                button = (Button) viewV.findViewById(R.id.n4n);
            } else if (o2Var2 instanceof u4) {
                button = (Button) viewV.findViewById(R.id.f40723d31);
            }
            if ((this.B instanceof z2) && button != null) {
                button.setMaxLines(1);
                androidx.core.widget.a0.b(button, 1, (int) button.getTextSize(), 1, 0);
            }
            this.f156114y.addView(viewV);
        }
        this.C = j0Var.K;
        this.f156110u.setOnClickListener(new s(this));
        if (!z17 && !X()) {
            c0();
        } else if (z16) {
            V();
        } else {
            View view = this.f156110u;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "fillItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper", "fillItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
    }
}
