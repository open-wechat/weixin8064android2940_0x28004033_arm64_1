package su3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import uq3.c1;
import uq3.i1;
import uu3.p4;

/* loaded from: classes4.dex */
public final class t {
    public float A;
    public boolean B;
    public final q3 C;
    public AnimatorSet D;
    public AnimatorSet E;
    public AnimatorSet F;
    public AnimatorSet G;
    public AnimatorSet H;
    public AnimatorSet I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f359158J;

    /* renamed from: a, reason: collision with root package name */
    public final Context f359159a;

    /* renamed from: b, reason: collision with root package name */
    public final au3.n f359160b;

    /* renamed from: c, reason: collision with root package name */
    public final AdSlideRecyclerView f359161c;

    /* renamed from: d, reason: collision with root package name */
    public final vv3.h f359162d;

    /* renamed from: e, reason: collision with root package name */
    public final View f359163e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f359164f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f359165g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f359166h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f359167i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f359168j;

    /* renamed from: k, reason: collision with root package name */
    public final AdAppCompatTextView f359169k;

    /* renamed from: l, reason: collision with root package name */
    public final ViewGroup f359170l;

    /* renamed from: m, reason: collision with root package name */
    public final AdAppCompatTextView f359171m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f359172n;

    /* renamed from: o, reason: collision with root package name */
    public final View f359173o;

    /* renamed from: p, reason: collision with root package name */
    public SnsInfo f359174p;

    /* renamed from: q, reason: collision with root package name */
    public int f359175q;

    /* renamed from: r, reason: collision with root package name */
    public int f359176r;

    /* renamed from: s, reason: collision with root package name */
    public i1 f359177s;

    /* renamed from: t, reason: collision with root package name */
    public i1 f359178t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f359179u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f359180v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f359181w;

    /* renamed from: x, reason: collision with root package name */
    public final PathInterpolator f359182x;

    /* renamed from: y, reason: collision with root package name */
    public final PathInterpolator f359183y;

    /* renamed from: z, reason: collision with root package name */
    public float f359184z;

    public t(Context mContext, int i16, ViewGroup viewGroup, au3.n nVar, AdSlideRecyclerView adSlideRecyclerView, vv3.h hVar) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f359159a = mContext;
        this.f359160b = nVar;
        this.f359161c = adSlideRecyclerView;
        this.f359162d = hVar;
        this.f359176r = -1;
        this.f359179u = oh5.h.a(new r(this));
        this.f359180v = oh5.h.a(new s(this));
        this.f359181w = oh5.h.a(new g(this));
        this.f359182x = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        this.f359183y = new PathInterpolator(0.15f, 0.15f, 0.2f, 1.0f);
        this.C = new q3(Looper.getMainLooper());
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.rb6) : null;
        this.f359163e = viewFindViewById;
        this.f359164f = viewFindViewById != null ? (ViewGroup) viewFindViewById.findViewById(R.id.f40423by4) : null;
        ViewGroup viewGroup2 = viewFindViewById != null ? (ViewGroup) viewFindViewById.findViewById(R.id.raj) : null;
        this.f359165g = viewGroup2;
        this.f359166h = viewFindViewById != null ? (ViewGroup) viewFindViewById.findViewById(R.id.rak) : null;
        this.f359167i = viewFindViewById != null ? (ImageView) viewFindViewById.findViewById(R.id.ram) : null;
        this.f359168j = viewFindViewById != null ? (ImageView) viewFindViewById.findViewById(R.id.ral) : null;
        this.f359169k = viewFindViewById != null ? (AdAppCompatTextView) viewFindViewById.findViewById(R.id.obc) : null;
        this.f359170l = viewFindViewById != null ? (ViewGroup) viewFindViewById.findViewById(R.id.f39191db0) : null;
        this.f359171m = viewFindViewById != null ? (AdAppCompatTextView) viewFindViewById.findViewById(R.id.f39197db1) : null;
        this.f359172n = viewFindViewById != null ? (WeImageView) viewFindViewById.findViewById(R.id.f39210fd) : null;
        this.f359173o = viewFindViewById != null ? viewFindViewById.findViewById(R.id.r_a) : null;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new f(this));
        }
    }

    public static final /* synthetic */ float a(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getAnimOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        float fT = tVar.t();
        SnsMethodCalculate.markEndTimeMs("access$getAnimOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return fT;
    }

    public static final /* synthetic */ ViewGroup b(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMActionBtnLayout$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ViewGroup viewGroup = tVar.f359170l;
        SnsMethodCalculate.markEndTimeMs("access$getMActionBtnLayout$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return viewGroup;
    }

    public static final /* synthetic */ q3 c(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        q3 q3Var = tVar.C;
        SnsMethodCalculate.markEndTimeMs("access$getMHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return q3Var;
    }

    public static final /* synthetic */ View d(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMHighlightBackground$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        View view = tVar.f359173o;
        SnsMethodCalculate.markEndTimeMs("access$getMHighlightBackground$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return view;
    }

    public static final /* synthetic */ int e(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMIndex$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        int i16 = tVar.f359175q;
        SnsMethodCalculate.markEndTimeMs("access$getMIndex$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return i16;
    }

    public static final /* synthetic */ int f(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMPreIndex$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        int i16 = tVar.f359176r;
        SnsMethodCalculate.markEndTimeMs("access$getMPreIndex$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return i16;
    }

    public static final /* synthetic */ ImageView g(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ImageView imageView = tVar.f359168j;
        SnsMethodCalculate.markEndTimeMs("access$getMProductIconIn$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return imageView;
    }

    public static final /* synthetic */ ImageView h(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ImageView imageView = tVar.f359167i;
        SnsMethodCalculate.markEndTimeMs("access$getMProductIconOut$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return imageView;
    }

    public static final /* synthetic */ i1 i(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMProductInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        i1 i1Var = tVar.f359177s;
        SnsMethodCalculate.markEndTimeMs("access$getMProductInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return i1Var;
    }

    public static final /* synthetic */ SnsInfo j(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsInfo snsInfo = tVar.f359174p;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return snsInfo;
    }

    public static final /* synthetic */ AdAppCompatTextView k(t tVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMTitleView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        AdAppCompatTextView adAppCompatTextView = tVar.f359169k;
        SnsMethodCalculate.markEndTimeMs("access$getMTitleView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return adAppCompatTextView;
    }

    public final void l(int i16) {
        ADXml adXml;
        uq3.x0 x0Var;
        uq3.w0 w0Var;
        List listC;
        SnsMethodCalculate.markStartTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (uq3.w0.f375043c.a(this.f359174p)) {
            this.f359176r = this.f359175q;
            this.f359178t = this.f359177s;
            this.f359175q = i16;
            SnsInfo snsInfo = this.f359174p;
            this.f359177s = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null || (w0Var = x0Var.f375057e) == null || (listC = w0Var.c()) == null) ? null : (i1) listC.get(i16);
            m2.j("AdSlideProductItemViewLogic", "bindData, mPreIndex is " + this.f359176r + ", mIndex is " + this.f359175q, null);
        }
        SnsMethodCalculate.markEndTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("cancelAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        this.C.removeCallbacksAndMessages(null);
        AnimatorSet animatorSet = this.D;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.E;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.F;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.G;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.H;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        AnimatorSet animatorSet6 = this.I;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        m2.j("AdSlideProductItemViewLogic", "cancelAnimation", null);
        SnsMethodCalculate.markEndTimeMs("cancelAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(int r19) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.t.n(int):void");
    }

    public final void o(boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5;
        long j16;
        SnsMethodCalculate.markStartTimeMs("doEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (z16) {
            boolean z17 = this.B;
            PathInterpolator pathInterpolator = this.f359182x;
            AdAppCompatTextView adAppCompatTextView = this.f359169k;
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("doTwoStatusEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                this.H = new AnimatorSet();
                r(this.f359177s, this.f359178t);
                s(this.f359178t);
                i1 i1Var = this.f359177s;
                SnsMethodCalculate.markStartTimeMs("drawStatusTwoProductTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                if (adAppCompatTextView != null) {
                    String strD = i1Var != null ? i1Var.d() : null;
                    if (!(strD == null || strD.length() == 0)) {
                        adAppCompatTextView.setText(i1Var != null ? i1Var.d() : null);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("drawStatusTwoProductTitle", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                ImageView imageView = this.f359167i;
                kotlin.jvm.internal.o.d(imageView);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
                p4 p4Var = p4.f375976a;
                objectAnimatorOfFloat6.setInterpolator(p4Var.e());
                objectAnimatorOfFloat6.setDuration(250L);
                View view = this.f359173o;
                kotlin.jvm.internal.o.d(view);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat7.setInterpolator(p4Var.e());
                objectAnimatorOfFloat7.setDuration(250L);
                ViewGroup viewGroup = this.f359170l;
                kotlin.jvm.internal.o.d(viewGroup);
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat8.setInterpolator(p4Var.e());
                objectAnimatorOfFloat8.setDuration(250L);
                kotlin.jvm.internal.o.d(adAppCompatTextView);
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(adAppCompatTextView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat9.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat9.setDuration(500L);
                if (this.f359175q > this.f359176r) {
                    ImageView imageView2 = this.f359168j;
                    kotlin.jvm.internal.o.d(imageView2);
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView2, "translationX", -t(), 0.0f);
                    objectAnimatorOfFloat5.setInterpolator(pathInterpolator);
                    j16 = 500;
                    objectAnimatorOfFloat5.setDuration(500L);
                } else {
                    ImageView imageView3 = this.f359168j;
                    kotlin.jvm.internal.o.d(imageView3);
                    objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView3, "translationX", t(), 0.0f);
                    objectAnimatorOfFloat5.setInterpolator(pathInterpolator);
                    j16 = 500;
                    objectAnimatorOfFloat5.setDuration(500L);
                }
                ImageView imageView4 = this.f359168j;
                kotlin.jvm.internal.o.d(imageView4);
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(imageView4, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat10.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat10.setDuration(j16);
                AnimatorSet animatorSet = this.H;
                if (animatorSet != null) {
                    animatorSet.addListener(new q(this));
                }
                AnimatorSet animatorSet2 = this.H;
                if (animatorSet2 != null) {
                    animatorSet2.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat5, objectAnimatorOfFloat10);
                }
                AnimatorSet animatorSet3 = this.H;
                if (animatorSet3 != null) {
                    animatorSet3.start();
                }
                SnsMethodCalculate.markEndTimeMs("doTwoStatusEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            } else {
                SnsMethodCalculate.markStartTimeMs("doOneStatusEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                if (this.f359167i == null || this.f359168j == null || adAppCompatTextView == null) {
                    SnsMethodCalculate.markEndTimeMs("doOneStatusEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                } else {
                    r(this.f359177s, this.f359178t);
                    s(this.f359178t);
                    this.F = new AnimatorSet();
                    if (this.f359175q > this.f359176r) {
                        ImageView imageView5 = this.f359167i;
                        kotlin.jvm.internal.o.d(imageView5);
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView5, "translationX", 0.0f, t());
                        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat.setDuration(250L);
                    } else {
                        ImageView imageView6 = this.f359168j;
                        kotlin.jvm.internal.o.d(imageView6);
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView6, "translationX", t(), 0.0f);
                        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat.setDuration(500L);
                    }
                    if (this.f359175q > this.f359176r) {
                        ImageView imageView7 = this.f359167i;
                        kotlin.jvm.internal.o.d(imageView7);
                        objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView7, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat2.setDuration(250L);
                    } else {
                        ImageView imageView8 = this.f359168j;
                        kotlin.jvm.internal.o.d(imageView8);
                        objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView8, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat2.setDuration(500L);
                    }
                    ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(adAppCompatTextView, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat11.setInterpolator(p4.f375976a.e());
                    objectAnimatorOfFloat11.setDuration(150L);
                    if (this.f359175q > this.f359176r) {
                        ImageView imageView9 = this.f359168j;
                        kotlin.jvm.internal.o.d(imageView9);
                        objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView9, "translationX", -t(), 0.0f);
                        objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat3.setDuration(500L);
                    } else {
                        ImageView imageView10 = this.f359167i;
                        kotlin.jvm.internal.o.d(imageView10);
                        objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView10, "translationX", 0.0f, -t());
                        objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat3.setDuration(500L);
                    }
                    ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(adAppCompatTextView, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat12.setInterpolator(pathInterpolator);
                    objectAnimatorOfFloat12.setDuration(350L);
                    if (this.f359175q > this.f359176r) {
                        ImageView imageView11 = this.f359168j;
                        kotlin.jvm.internal.o.d(imageView11);
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView11, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat4.setDuration(500L);
                    } else {
                        ImageView imageView12 = this.f359167i;
                        kotlin.jvm.internal.o.d(imageView12);
                        objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView12, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
                        objectAnimatorOfFloat4.setDuration(500L);
                    }
                    objectAnimatorOfFloat11.addListener(new j(this, objectAnimatorOfFloat12));
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.G = animatorSet4;
                    animatorSet4.addListener(new k(this));
                    AnimatorSet animatorSet5 = this.F;
                    if (animatorSet5 != null) {
                        animatorSet5.addListener(new m(this));
                    }
                    AnimatorSet animatorSet6 = this.F;
                    if (animatorSet6 != null) {
                        animatorSet6.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat11, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    }
                    AnimatorSet animatorSet7 = this.F;
                    if (animatorSet7 != null) {
                        animatorSet7.start();
                    }
                    SnsMethodCalculate.markEndTimeMs("doOneStatusEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
                }
            }
        } else {
            n(this.f359175q);
        }
        this.B = false;
        SnsMethodCalculate.markEndTimeMs("doEnterOrExitAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("doTwoStatusAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        this.I = new AnimatorSet();
        ImageView imageView = this.f359167i;
        kotlin.jvm.internal.o.d(imageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, -this.f359184z);
        PathInterpolator pathInterpolator = this.f359183y;
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setDuration(300L);
        AdAppCompatTextView adAppCompatTextView = this.f359169k;
        kotlin.jvm.internal.o.d(adAppCompatTextView);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(adAppCompatTextView, "translationX", 0.0f, -this.f359184z);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setDuration(300L);
        kotlin.jvm.internal.o.d(adAppCompatTextView);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(adAppCompatTextView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat3.setDuration(300L);
        View view = this.f359173o;
        kotlin.jvm.internal.o.d(view);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationX", this.A, 0.0f);
        objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat4.setDuration(300L);
        kotlin.jvm.internal.o.d(view);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat5.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat5.setDuration(300L);
        ViewGroup viewGroup = this.f359170l;
        kotlin.jvm.internal.o.d(viewGroup);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat6.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat6.setDuration(300L);
        AnimatorSet animatorSet = this.I;
        if (animatorSet != null) {
            animatorSet.addListener(new o(this));
        }
        AnimatorSet animatorSet2 = this.I;
        if (animatorSet2 != null) {
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        }
        AnimatorSet animatorSet3 = this.I;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        SnsMethodCalculate.markEndTimeMs("doTwoStatusAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void q(GradientDrawable gradientDrawable, int i16) {
        SnsMethodCalculate.markStartTimeMs("drawHighlightBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        gradientDrawable.setShape(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setCornerRadii(new float[]{v(), v(), v(), v(), v(), v(), v(), v()});
        if (Build.VERSION.SDK_INT >= 29) {
            gradientDrawable.setColors(new int[]{Color.parseColor("#00000000"), i16, i16}, new float[]{0.0f, 0.7f, 1.0f});
        } else {
            gradientDrawable.setColors(new int[]{Color.parseColor("#00000000"), i16});
        }
        SnsMethodCalculate.markEndTimeMs("drawHighlightBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void r(i1 i1Var, i1 i1Var2) {
        SnsMethodCalculate.markStartTimeMs("drawProductImg", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (this.f359167i != null) {
            String strB = i1Var2 != null ? i1Var2.b() : null;
            if (!(strB == null || strB.length() == 0)) {
                bv3.m.a(i1Var2 != null ? i1Var2.b() : null, this.f359167i);
            }
        }
        if (this.f359168j != null) {
            String strB2 = i1Var != null ? i1Var.b() : null;
            if (!(strB2 == null || strB2.length() == 0)) {
                bv3.m.a(i1Var != null ? i1Var.b() : null, this.f359168j);
            }
        }
        SnsMethodCalculate.markEndTimeMs("drawProductImg", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void s(i1 i1Var) {
        AdAppCompatTextView adAppCompatTextView;
        SnsMethodCalculate.markStartTimeMs("drawUI", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (i1Var == null) {
            SnsMethodCalculate.markEndTimeMs("drawUI", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            return;
        }
        String strD = i1Var.d();
        if (!(strD == null || strD.length() == 0) && (adAppCompatTextView = this.f359169k) != null) {
            adAppCompatTextView.setText(i1Var.d());
        }
        SnsMethodCalculate.markStartTimeMs("getActionBarTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        String str = i1Var.f374945c;
        SnsMethodCalculate.markEndTimeMs("getActionBarTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        boolean z16 = str == null || str.length() == 0;
        AdAppCompatTextView adAppCompatTextView2 = this.f359171m;
        if (!z16 && adAppCompatTextView2 != null) {
            SnsMethodCalculate.markStartTimeMs("getActionBarTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
            String str2 = i1Var.f374945c;
            SnsMethodCalculate.markEndTimeMs("getActionBarTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
            adAppCompatTextView2.setText(str2);
        }
        SnsMethodCalculate.markStartTimeMs("getActionBarTitleColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        c1 c1Var = i1Var.f374946d;
        SnsMethodCalculate.markEndTimeMs("getActionBarTitleColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        GradientDrawable gradientDrawable = null;
        int iE = pw3.m0.e(c1Var != null ? c1Var.a() : null, -1);
        SnsMethodCalculate.markStartTimeMs("getAlphaColor", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        int i16 = (((int) (255 * 0.9f)) << 24) | (16777215 & iE);
        SnsMethodCalculate.markEndTimeMs("getAlphaColor", "com.tencent.mm.plugin.sns.data.SnsAdUtilKt");
        if (adAppCompatTextView2 != null) {
            adAppCompatTextView2.setTextColor(i16);
        }
        TextPaint paint = adAppCompatTextView2 != null ? adAppCompatTextView2.getPaint() : null;
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        WeImageView weImageView = this.f359172n;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.sns_ad_slide_product_btn_arrow);
        }
        if (weImageView != null) {
            weImageView.setEnableColorFilter(true);
        }
        if (weImageView != null) {
            weImageView.setIconColor(iE);
        }
        SnsMethodCalculate.markStartTimeMs("getHighlightColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        c1 c1Var2 = i1Var.f374947e;
        SnsMethodCalculate.markEndTimeMs("getHighlightColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        int iE2 = pw3.m0.e(c1Var2 != null ? c1Var2.a() : null, Color.parseColor("#07C160"));
        View view = this.f359173o;
        if ((view != null ? view.getBackground() : null) instanceof GradientDrawable) {
            Drawable background = view != null ? view.getBackground() : null;
            GradientDrawable gradientDrawable2 = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable2 != null) {
                q(gradientDrawable2, iE2);
                gradientDrawable = gradientDrawable2;
            }
        } else {
            gradientDrawable = new GradientDrawable();
            q(gradientDrawable, iE2);
        }
        if (view != null) {
            view.setBackground(gradientDrawable);
        }
        SnsMethodCalculate.markEndTimeMs("drawUI", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final float t() {
        SnsMethodCalculate.markStartTimeMs("getAnimOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        float fFloatValue = ((Number) ((oh5.n) this.f359181w).getValue()).floatValue();
        SnsMethodCalculate.markEndTimeMs("getAnimOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return fFloatValue;
    }

    public final au3.n u() {
        SnsMethodCalculate.markStartTimeMs("getMClickActionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("getMClickActionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return this.f359160b;
    }

    public final float v() {
        SnsMethodCalculate.markStartTimeMs("getMCornerRadius", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        float fFloatValue = ((Number) ((oh5.n) this.f359179u).getValue()).floatValue();
        SnsMethodCalculate.markEndTimeMs("getMCornerRadius", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return fFloatValue;
    }

    public final int w() {
        SnsMethodCalculate.markStartTimeMs("getMargin", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        int iIntValue = ((Number) ((oh5.n) this.f359180v).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getMargin", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        return iIntValue;
    }

    public final void x(int i16) {
        ADXml adXml;
        uq3.x0 x0Var;
        uq3.w0 w0Var;
        List listC;
        SnsMethodCalculate.markStartTimeMs("initNoPAGStatus", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsInfo snsInfo = this.f359174p;
        i1 i1Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null || (w0Var = x0Var.f375057e) == null || (listC = w0Var.c()) == null) ? null : (i1) listC.get(i16);
        SnsMethodCalculate.markStartTimeMs("drawProductImg$default", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        r(i1Var, null);
        SnsMethodCalculate.markEndTimeMs("drawProductImg$default", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        s(i1Var);
        ImageView imageView = this.f359167i;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        }
        ImageView imageView2 = this.f359168j;
        if (imageView2 != null) {
            imageView2.setTranslationX(0.0f);
        }
        ImageView imageView3 = this.f359168j;
        if (imageView3 != null) {
            imageView3.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.f359165g;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        bv3.y0.h(this.f359168j);
        ImageView imageView4 = this.f359168j;
        this.f359168j = this.f359167i;
        this.f359167i = imageView4;
        bv3.y0.b(this.f359166h, imageView4, 0);
        SnsMethodCalculate.markEndTimeMs("initNoPAGStatus", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }

    public final void y(float f16) {
        SnsMethodCalculate.markStartTimeMs("setAlpha", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        ViewGroup viewGroup = this.f359165g;
        if (viewGroup != null) {
            viewGroup.setAlpha(f16);
        }
        SnsMethodCalculate.markEndTimeMs("setAlpha", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
    }
}
