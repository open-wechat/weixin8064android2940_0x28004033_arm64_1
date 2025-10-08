package com.tencent.mm.plugin.sns.ad.widget.animlabel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cv3.f;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mv3.g;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB%\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/animlabel/AnimLabelView;", "Landroid/widget/RelativeLayout;", "", "outContentW", "Loh5/f0;", "setContentWidth", "Lcv3/f;", "value", "setContentDisappearListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AnimLabelView extends RelativeLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f153724r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f153725d;

    /* renamed from: e, reason: collision with root package name */
    public View f153726e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f153727f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f153728g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f153729h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f153730i;

    /* renamed from: m, reason: collision with root package name */
    public LabelBackgroundView f153731m;

    /* renamed from: n, reason: collision with root package name */
    public AnimatorSet f153732n;

    /* renamed from: o, reason: collision with root package name */
    public AnimatorSet f153733o;

    /* renamed from: p, reason: collision with root package name */
    public AnimatorSet f153734p;

    /* renamed from: q, reason: collision with root package name */
    public f f153735q;

    public AnimLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("startAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        setVisibility(0);
        ImageView imageView = this.f153730i;
        if (imageView == null) {
            o.o("mArrowIcon");
            throw null;
        }
        imageView.setAlpha(0.0f);
        SnsMethodCalculate.markStartTimeMs("startContentAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        if (this.f153733o == null) {
            float fB = a.b(getContext(), 12);
            View view = this.f153726e;
            if (view == null) {
                o.o("mContentView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -fB, 0.0f);
            objectAnimatorOfFloat.setDuration(500L);
            SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
            PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
            SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            View view2 = this.f153726e;
            if (view2 == null) {
                o.o("mContentView");
                throw null;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(500L);
            SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
            SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.addListener(new g(this));
            this.f153733o = animatorSet;
        }
        AnimatorSet animatorSet2 = this.f153733o;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
        SnsMethodCalculate.markEndTimeMs("startContentAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        SnsMethodCalculate.markStartTimeMs("startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        LabelBackgroundView labelBackgroundView = this.f153731m;
        if (labelBackgroundView == null) {
            o.o("mBackgroundView");
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("startTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        labelBackgroundView.f153742m = false;
        int measuredWidth = labelBackgroundView.getMeasuredWidth();
        if (measuredWidth == 0 && (i16 = labelBackgroundView.f153743n) != 0) {
            measuredWidth = i16;
        }
        int i17 = measuredWidth + labelBackgroundView.f153737e;
        m2.j(labelBackgroundView.f153736d, "startTranslateAnim, isStoped=" + labelBackgroundView.f153742m + ", transDis=" + i17 + ", measuredWidth=" + labelBackgroundView.getMeasuredWidth() + ", outW=" + labelBackgroundView.f153743n, null);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(labelBackgroundView, "midDrawLeftEdge", -i17, 0);
        objectAnimatorOfInt.setDuration(1000L);
        SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
        PathInterpolator pathInterpolator3 = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
        objectAnimatorOfInt.setInterpolator(pathInterpolator3);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(labelBackgroundView, "midDrawLeftEdge", 0, 0);
        objectAnimatorOfInt2.setDuration(500L);
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(labelBackgroundView, "midDrawLeftEdge", 0, i17);
        objectAnimatorOfInt3.setDuration(1000L);
        SnsMethodCalculate.markStartTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
        PathInterpolator pathInterpolator4 = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        SnsMethodCalculate.markEndTimeMs("getEaseOutInterpolator", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$Companion");
        objectAnimatorOfInt3.setInterpolator(pathInterpolator4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.play(objectAnimatorOfInt);
        animatorSet3.play(objectAnimatorOfInt2).after(objectAnimatorOfInt);
        animatorSet3.play(objectAnimatorOfInt3).after(objectAnimatorOfInt2);
        animatorSet3.start();
        SnsMethodCalculate.markEndTimeMs("startTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        SnsMethodCalculate.markEndTimeMs("startBackgroundAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        SnsMethodCalculate.markEndTimeMs("startAppearAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f153732n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
    }

    public final void setContentDisappearListener(f fVar) {
        SnsMethodCalculate.markStartTimeMs("setContentDisappearListener", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        this.f153735q = fVar;
        SnsMethodCalculate.markEndTimeMs("setContentDisappearListener", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
    }

    public final void setContentWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        LabelBackgroundView labelBackgroundView = this.f153731m;
        if (labelBackgroundView == null) {
            o.o("mBackgroundView");
            throw null;
        }
        labelBackgroundView.setContentWidth(i16);
        SnsMethodCalculate.markEndTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
    }

    public AnimLabelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153725d = "AnimLabelView";
        LayoutInflater.from(context).inflate(R.layout.coo, (ViewGroup) this, true);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        View viewFindViewById = findViewById(R.id.lbg);
        o.f(viewFindViewById, "findViewById(...)");
        this.f153727f = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lbh);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f153728g = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cuv);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f153729h = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.a4s);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f153730i = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.chq);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f153726e = viewFindViewById5;
        LabelBackgroundView labelBackgroundView = new LabelBackgroundView(getContext(), null);
        this.f153731m = labelBackgroundView;
        SnsMethodCalculate.markStartTimeMs("stopTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        labelBackgroundView.f153742m = true;
        labelBackgroundView.invalidate();
        SnsMethodCalculate.markEndTimeMs("stopTranslateAnim", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        LabelBackgroundView labelBackgroundView2 = this.f153731m;
        if (labelBackgroundView2 == null) {
            o.o("mBackgroundView");
            throw null;
        }
        addView(labelBackgroundView2, 0, new ViewGroup.LayoutParams(-1, -1));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
    }
}
