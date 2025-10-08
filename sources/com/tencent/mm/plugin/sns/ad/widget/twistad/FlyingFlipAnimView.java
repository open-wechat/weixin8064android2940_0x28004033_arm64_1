package com.tencent.mm.plugin.sns.ad.widget.twistad;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import aw3.c;
import aw3.d;
import aw3.e;
import aw3.f;
import bv3.z;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mx3.t0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\nB\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/twistad/FlyingFlipAnimView;", "Landroid/widget/FrameLayout;", "Landroid/view/View;", "targetView", "Loh5/f0;", "setAnimCardView", "", "status", "setPickStatus", "getPickStatus", "Law3/c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCardAnimListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FlyingFlipAnimView extends FrameLayout {
    public static final /* synthetic */ int F = 0;
    public float A;
    public float B;
    public final ViewOutlineProvider C;
    public final HashMap D;
    public c E;

    /* renamed from: d, reason: collision with root package name */
    public int f154094d;

    /* renamed from: e, reason: collision with root package name */
    public int f154095e;

    /* renamed from: f, reason: collision with root package name */
    public final float f154096f;

    /* renamed from: g, reason: collision with root package name */
    public final int f154097g;

    /* renamed from: h, reason: collision with root package name */
    public final float f154098h;

    /* renamed from: i, reason: collision with root package name */
    public final float f154099i;

    /* renamed from: m, reason: collision with root package name */
    public final int f154100m;

    /* renamed from: n, reason: collision with root package name */
    public final int f154101n;

    /* renamed from: o, reason: collision with root package name */
    public float f154102o;

    /* renamed from: p, reason: collision with root package name */
    public String f154103p;

    /* renamed from: q, reason: collision with root package name */
    public int f154104q;

    /* renamed from: r, reason: collision with root package name */
    public AnimatorSet f154105r;

    /* renamed from: s, reason: collision with root package name */
    public AnimatorSet f154106s;

    /* renamed from: t, reason: collision with root package name */
    public View f154107t;

    /* renamed from: u, reason: collision with root package name */
    public int f154108u;

    /* renamed from: v, reason: collision with root package name */
    public View f154109v;

    /* renamed from: w, reason: collision with root package name */
    public View f154110w;

    /* renamed from: x, reason: collision with root package name */
    public final int f154111x;

    /* renamed from: y, reason: collision with root package name */
    public View f154112y;

    /* renamed from: z, reason: collision with root package name */
    public final ShapeDrawable f154113z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyingFlipAnimView(Context context, AttributeSet attributeSet) {
        Resources resources;
        super(context, attributeSet);
        o.g(context, "context");
        this.f154096f = a.b(getContext(), 16);
        this.f154097g = a.b(getContext(), 3);
        Context context2 = getContext();
        this.f154111x = (context2 == null || (resources = context2.getResources()) == null) ? 0 : resources.getColor(R.color.ajd);
        this.f154098h = a.b(getContext(), 72);
        this.f154099i = a.b(getContext(), 89);
        int[] iArrC = ka.c(getContext());
        int i16 = iArrC[0];
        int i17 = iArrC[1];
        this.f154100m = i16 / 2;
        this.f154101n = (int) (i17 * 0.46f);
        d();
        setCameraDistance(this.f154102o);
        f fVar = new f();
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(fVar);
        this.f154113z = paintDrawable;
        this.C = new e(this);
        this.D = new HashMap();
    }

    public final AnimatorSet a() {
        SnsMethodCalculate.markStartTimeMs("alphaAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        View view = this.f154109v;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("alphaAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return null;
        }
        if (this.f154110w == null) {
            SnsMethodCalculate.markEndTimeMs("alphaAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return null;
        }
        o.d(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.33f, 1.0f);
        objectAnimatorOfFloat.setDuration(384L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.09f, 1.0f));
        View view2 = this.f154109v;
        o.d(view2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        View view3 = this.f154110w;
        o.d(view3);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "alpha", 0.33f, 1.0f);
        objectAnimatorOfFloat3.setDuration(384L);
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.09f, 1.0f));
        View view4 = this.f154110w;
        o.d(view4);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setStartDelay(1466L);
        animatorSet3.playTogether(animatorSet, animatorSet2);
        SnsMethodCalculate.markEndTimeMs("alphaAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet3;
    }

    public final View b() {
        SnsMethodCalculate.markStartTimeMs("createAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        if (getContext() == null) {
            SnsMethodCalculate.markEndTimeMs("createAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f154094d, this.f154095e);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setBackgroundColor(this.f154104q);
        Context context = getContext();
        o.f(context, "getContext(...)");
        RoundBorderView roundBorderView = new RoundBorderView(context);
        roundBorderView.setClipToOutline(true);
        ViewOutlineProvider viewOutlineProvider = this.C;
        roundBorderView.setOutlineProvider(viewOutlineProvider);
        float f16 = this.f154097g;
        SnsMethodCalculate.markStartTimeMs("setBorderParams", "com.tencent.mm.plugin.sns.ad.widget.twistad.RoundBorderView");
        int i16 = this.f154111x;
        roundBorderView.f154125e = i16;
        roundBorderView.f154126f = f16;
        float f17 = this.f154096f;
        roundBorderView.f154124d = f17;
        roundBorderView.postInvalidate();
        SnsMethodCalculate.markEndTimeMs("setBorderParams", "com.tencent.mm.plugin.sns.ad.widget.twistad.RoundBorderView");
        roundBorderView.setAlpha(0.33f);
        this.f154109v = roundBorderView;
        h(imageView, this.f154103p, this.f154094d, this.f154095e);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(imageView);
        frameLayout.addView(this.f154109v);
        frameLayout.setRotationY(180.0f);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(this.f154094d, this.f154095e));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setLayoutParams(layoutParams);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setBackgroundColor(this.f154104q);
        h(imageView2, this.f154103p, this.f154094d, this.f154095e);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        RoundBorderView roundBorderView2 = new RoundBorderView(context2);
        roundBorderView2.setClipToOutline(true);
        roundBorderView2.setOutlineProvider(viewOutlineProvider);
        SnsMethodCalculate.markStartTimeMs("setBorderParams", "com.tencent.mm.plugin.sns.ad.widget.twistad.RoundBorderView");
        roundBorderView2.f154125e = i16;
        roundBorderView2.f154126f = f16;
        roundBorderView2.f154124d = f17;
        roundBorderView2.postInvalidate();
        SnsMethodCalculate.markEndTimeMs("setBorderParams", "com.tencent.mm.plugin.sns.ad.widget.twistad.RoundBorderView");
        roundBorderView2.setAlpha(0.33f);
        this.f154110w = roundBorderView2;
        float f18 = this.f154094d;
        this.A = 2.69f * f18;
        this.B = f18 * 0.78f;
        View view = new View(getContext());
        view.setLayoutParams(new FrameLayout.LayoutParams((int) this.A, (int) this.B));
        view.setBackground(this.f154113z);
        view.setRotation(45.0f);
        float f19 = this.A;
        float f26 = this.f154094d;
        view.setTranslationX(((-(f19 - f26)) * 0.5f) - (f26 * 0.86f));
        view.setTranslationY(((this.f154095e - this.B) * 0.5f) + (this.f154094d * 1.07f));
        this.f154112y = view;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.addView(imageView2);
        frameLayout2.addView(this.f154110w);
        frameLayout2.addView(this.f154112y);
        frameLayout2.setRotationY(0.0f);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(this.f154094d, this.f154095e));
        FrameLayout frameLayout3 = new FrameLayout(getContext());
        frameLayout3.setClipToOutline(true);
        frameLayout3.setOutlineProvider(viewOutlineProvider);
        frameLayout3.addView(frameLayout);
        frameLayout3.addView(frameLayout2);
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f154094d, this.f154095e);
        layoutParams2.leftMargin = this.f154100m - (this.f154094d / 2);
        layoutParams2.topMargin = this.f154101n - (this.f154095e / 2);
        frameLayout3.setLayoutParams(layoutParams2);
        SnsMethodCalculate.markEndTimeMs("createAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return frameLayout3;
    }

    public final AnimatorSet c() {
        Animator animatorOfFloat;
        SnsMethodCalculate.markStartTimeMs("doEggCardFlipAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        if (this.f154107t == null) {
            SnsMethodCalculate.markEndTimeMs("doEggCardFlipAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("prepareFlipAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        View view = this.f154107t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/twistad/FlyingFlipAnimView", "prepareFlipAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/twistad/FlyingFlipAnimView", "prepareFlipAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view2 = this.f154107t;
        if (view2 != null) {
            view2.setRotationY(-90.0f);
        }
        SnsMethodCalculate.markEndTimeMs("prepareFlipAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        int i16 = this.f154108u;
        if (i16 == 3 || i16 == 0) {
            View view3 = this.f154107t;
            o.d(view3);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "rotationY", -90.0f, 7.0f);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.37f, 0.82f, 0.64f, 1.0f));
            View view4 = this.f154107t;
            o.d(view4);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "rotationY", 7.0f, 0.0f);
            objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.28f, 0.0f, 0.58f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorOfFloat = animatorSet;
        } else {
            View view5 = this.f154107t;
            o.d(view5);
            animatorOfFloat = ObjectAnimator.ofFloat(view5, "rotationY", -90.0f, 0.0f);
            animatorOfFloat.setInterpolator(new PathInterpolator(0.26f, 0.99f, 0.52f, 1.0f));
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(667L);
        animatorSet2.addListener(new d(this));
        animatorSet2.play(animatorOfFloat);
        animatorSet2.start();
        SnsMethodCalculate.markEndTimeMs("doEggCardFlipAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet2;
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("initCameraDistance", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        this.f154102o = getContext().getResources().getDisplayMetrics().density * (-8000);
        SnsMethodCalculate.markEndTimeMs("initCameraDistance", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
    }

    public final AnimatorSet e() {
        SnsMethodCalculate.markStartTimeMs("moveLightAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        View view = this.f154112y;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("moveLightAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return null;
        }
        o.d(view);
        View view2 = this.f154112y;
        o.d(view2);
        View view3 = this.f154112y;
        o.d(view3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view2.getTranslationX(), view3.getTranslationX() + (this.f154094d * 1.72f));
        objectAnimatorOfFloat.setDuration(700L);
        View view4 = this.f154112y;
        o.d(view4);
        View view5 = this.f154112y;
        o.d(view5);
        View view6 = this.f154112y;
        o.d(view6);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "translationY", view5.getTranslationY(), view6.getTranslationY() - (this.f154094d * 2.14f));
        objectAnimatorOfFloat2.setDuration(700L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(1133L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        SnsMethodCalculate.markEndTimeMs("moveLightAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet;
    }

    public final AnimatorSet f() {
        SnsMethodCalculate.markStartTimeMs("rotationAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rotation", 6.3f, 4.7f);
        objectAnimatorOfFloat.setDuration(1383L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.15f, 0.0f, 0.64f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "rotationY", -110.0f, 360.0f);
        objectAnimatorOfFloat2.setDuration(1350L);
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.5f, 0.27f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "rotationY", 360.0f, 450.0f);
        objectAnimatorOfFloat3.setDuration(650L);
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.76f, 0.0f, 0.77f, 0.31f));
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.playTogether(objectAnimatorOfFloat, animatorSet2);
        SnsMethodCalculate.markEndTimeMs("rotationAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet;
    }

    public final AnimatorSet g() {
        SnsMethodCalculate.markStartTimeMs("scaleAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 0.27f, 1.0f);
        objectAnimatorOfFloat.setDuration(1350L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.5f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 0.27f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1350L);
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.5f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.91f);
        objectAnimatorOfFloat3.setDuration(417L);
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.47f, 0.0f, 0.57f, 0.96f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.91f);
        objectAnimatorOfFloat4.setDuration(417L);
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.47f, 0.0f, 0.57f, 0.96f));
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "scaleX", 0.91f, 0.96f);
        objectAnimatorOfFloat5.setDuration(233L);
        objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.35f, 0.0f, 0.75f, 0.82f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "scaleY", 0.91f, 0.96f);
        objectAnimatorOfFloat6.setDuration(233L);
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.35f, 0.0f, 0.75f, 0.82f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(animatorSet, animatorSet2, animatorSet3);
        SnsMethodCalculate.markEndTimeMs("scaleAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet4;
    }

    public final int getPickStatus() {
        SnsMethodCalculate.markStartTimeMs("getPickStatus", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        int i16 = this.f154108u;
        SnsMethodCalculate.markEndTimeMs("getPickStatus", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return i16;
    }

    public final void h(ImageView imageView, String str, int i16, int i17) {
        Bitmap bitmap;
        Bitmap bitmapH;
        SnsMethodCalculate.markStartTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return;
        }
        HashMap map = this.D;
        try {
            bitmap = (Bitmap) map.get(str);
        } catch (Throwable th6) {
            m2.e("FlyingFlipAnimView", "setCardBackgroundImg, exp=" + th6, null);
        }
        if (bitmap != null) {
            m2.j("FlyingFlipAnimView", "setCardBackgroundImg, hit memCache", null);
            imageView.setImageBitmap(bitmap);
            SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return;
        }
        String strL = t0.l("adId", str);
        if (w6.k(strL) && (bitmapH = x.H(strL, i16, i17)) != null && !bitmapH.isRecycled()) {
            m2.j("FlyingFlipAnimView", "setCardBackgroundImg, hit diskCache", null);
            imageView.setImageBitmap(bitmapH);
            o.d(str);
            map.put(str, bitmapH);
            SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
            return;
        }
        m2.j("FlyingFlipAnimView", "setCardBackgroundImg, download img", null);
        z.c(str, imageView);
        SnsMethodCalculate.markEndTimeMs("setCardBackgroundImg", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
    }

    public final AnimatorSet i() {
        SnsMethodCalculate.markStartTimeMs("translationAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        float f16 = this.f154099i;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.f154098h, -f16);
        objectAnimatorOfFloat.setDuration(443L);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.5f, 0.11f, 0.63f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", -f16, 0.0f);
        objectAnimatorOfFloat2.setDuration(917L);
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.38f, 0.0f, 0.34f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        SnsMethodCalculate.markEndTimeMs("translationAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        return animatorSet;
    }

    public final void setAnimCardView(View targetView) {
        SnsMethodCalculate.markStartTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        o.g(targetView, "targetView");
        this.f154107t = targetView;
        targetView.setCameraDistance(this.f154102o);
        SnsMethodCalculate.markEndTimeMs("setAnimCardView", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
    }

    public final void setOnCardAnimListener(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        this.E = cVar;
        SnsMethodCalculate.markEndTimeMs("setOnCardAnimListener", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
    }

    public final void setPickStatus(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPickStatus", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
        this.f154108u = i16;
        SnsMethodCalculate.markEndTimeMs("setPickStatus", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyingFlipAnimView(Context context, AttributeSet attributeSet, int i16) {
        Resources resources;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f154096f = a.b(getContext(), 16);
        this.f154097g = a.b(getContext(), 3);
        Context context2 = getContext();
        this.f154111x = (context2 == null || (resources = context2.getResources()) == null) ? 0 : resources.getColor(R.color.ajd);
        this.f154098h = a.b(getContext(), 72);
        this.f154099i = a.b(getContext(), 89);
        int[] iArrC = ka.c(getContext());
        int i17 = iArrC[0];
        int i18 = iArrC[1];
        this.f154100m = i17 / 2;
        this.f154101n = (int) (i18 * 0.46f);
        d();
        setCameraDistance(this.f154102o);
        f fVar = new f();
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(fVar);
        this.f154113z = paintDrawable;
        this.C = new e(this);
        this.D = new HashMap();
    }
}
