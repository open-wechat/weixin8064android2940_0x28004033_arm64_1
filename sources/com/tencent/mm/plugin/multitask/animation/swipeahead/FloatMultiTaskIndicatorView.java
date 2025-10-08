package com.tencent.mm.plugin.multitask.animation.swipeahead;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import v83.a;
import v83.e;
import v83.g;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u00a2\u0006\u0004\b$\u0010%J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R$\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/multitask/animation/swipeahead/FloatMultiTaskIndicatorView;", "Landroid/widget/FrameLayout;", "", "Landroid/view/View;", "getView", "Landroid/graphics/drawable/Drawable;", "drawable", "Loh5/f0;", "setIconDrawable", "Lv83/g;", "orientationChangedListener", "setOnOrientationChangedListener", "Landroid/widget/ImageView;", "getInnerIndicatorImageView", "Landroid/widget/TextView;", "getInnerIndicatorTextView", "e", "Landroid/widget/ImageView;", "getIndicatorImageView", "()Landroid/widget/ImageView;", "setIndicatorImageView", "(Landroid/widget/ImageView;)V", "indicatorImageView", "f", "Landroid/widget/TextView;", "getIndicatorTextView", "()Landroid/widget/TextView;", "setIndicatorTextView", "(Landroid/widget/TextView;)V", "indicatorTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FloatMultiTaskIndicatorView extends FrameLayout {

    /* renamed from: d */
    public ImageView f141603d;

    /* renamed from: e, reason: from kotlin metadata */
    public ImageView indicatorImageView;

    /* renamed from: f, reason: from kotlin metadata */
    public TextView indicatorTextView;

    /* renamed from: g */
    public Vibrator f141606g;

    /* renamed from: h */
    public Animator f141607h;

    /* renamed from: i */
    public Animator f141608i;

    /* renamed from: m */
    public g f141609m;

    /* renamed from: n */
    public Drawable f141610n;

    public FloatMultiTaskIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public final boolean a() {
        return ((i1) n0.c(i1.class)).ga();
    }

    public final ImageView getIndicatorImageView() {
        return this.indicatorImageView;
    }

    public final TextView getIndicatorTextView() {
        return this.indicatorTextView;
    }

    public ImageView getInnerIndicatorImageView() {
        return this.indicatorImageView;
    }

    public TextView getInnerIndicatorTextView() {
        return this.indicatorTextView;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        g gVar = this.f141609m;
        if (gVar != null) {
            boolean z16 = newConfig.orientation == 2;
            m2.j("MicroMsg.FloatMultiTaskIndicatorController", "onOrientationChanged, isLandscape:%s", Boolean.valueOf(z16));
            e eVar = ((a) gVar).f380220a;
            eVar.getClass();
            m2.j("MicroMsg.FloatMultiTaskIndicatorController", "updateOrientation, isLandscape:%b", Boolean.valueOf(z16));
            eVar.f380231h = z16;
            eVar.d();
            FrameLayout.LayoutParams layoutParams = eVar.f380230g;
            if (layoutParams != null) {
                layoutParams.bottomMargin = eVar.f380229f;
            }
            if (layoutParams != null) {
                layoutParams.rightMargin = eVar.f380228e;
            }
            FloatMultiTaskIndicatorView floatMultiTaskIndicatorView = eVar.f380227d;
            if (floatMultiTaskIndicatorView != null) {
                floatMultiTaskIndicatorView.setLayoutParams(layoutParams);
            }
            Object[] objArr = new Object[2];
            FrameLayout.LayoutParams layoutParams2 = eVar.f380230g;
            objArr[0] = layoutParams2 != null ? Integer.valueOf(layoutParams2.rightMargin) : null;
            FrameLayout.LayoutParams layoutParams3 = eVar.f380230g;
            objArr[1] = layoutParams3 != null ? Integer.valueOf(layoutParams3.bottomMargin) : null;
            m2.j("MicroMsg.FloatMultiTaskIndicatorController", "onOrientationChanged layoutParams, right:%s, bottom:%s", objArr);
        }
    }

    public void setIconDrawable(Drawable drawable) {
        o.g(drawable, "drawable");
        this.f141610n = drawable;
        ImageView imageView = this.indicatorImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setIndicatorImageView(ImageView imageView) {
        this.indicatorImageView = imageView;
    }

    public final void setIndicatorTextView(TextView textView) {
        this.indicatorTextView = textView;
    }

    public void setOnOrientationChangedListener(g gVar) {
        this.f141609m = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatMultiTaskIndicatorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.d(context);
        View.inflate(context, R.layout.bof, this);
        this.f141603d = (ImageView) findViewById(R.id.aaj);
        this.indicatorImageView = (ImageView) findViewById(R.id.hc8);
        this.indicatorTextView = (TextView) findViewById(R.id.hc9);
        Object systemService = context.getSystemService("vibrator");
        o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f141606g = (Vibrator) systemService;
        float f16 = q0.f141679g;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f141603d, "scaleX", f16, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f141603d, "scaleY", f16, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f141607h = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f141603d, "scaleX", 1.0f, f16);
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f141603d, "scaleY", 1.0f, f16);
        objectAnimatorOfFloat4.setDuration(200L);
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        this.f141608i = animatorSet2;
    }

    public /* synthetic */ FloatMultiTaskIndicatorView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }
}
