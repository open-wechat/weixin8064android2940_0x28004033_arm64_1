package com.tencent.mm.ui.tools;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n3 {
    public VelocityTracker F;
    public k3 G;
    public m3 H;
    public l3 I;

    /* renamed from: J */
    public h3 f197271J;

    /* renamed from: a */
    public final Context f197272a;

    /* renamed from: b */
    public int f197273b = 0;

    /* renamed from: c */
    public int f197274c = 0;

    /* renamed from: d */
    public int f197275d = 0;

    /* renamed from: e */
    public int f197276e = 0;

    /* renamed from: f */
    public int f197277f = 0;

    /* renamed from: g */
    public int f197278g = 0;

    /* renamed from: h */
    public int f197279h = 0;

    /* renamed from: i */
    public int f197280i = 0;

    /* renamed from: j */
    public float f197281j = 0.0f;

    /* renamed from: k */
    public float f197282k = 0.0f;

    /* renamed from: l */
    public float f197283l = 0.0f;

    /* renamed from: m */
    public float f197284m = 0.0f;

    /* renamed from: n */
    public float f197285n = 1.0f;

    /* renamed from: o */
    public int f197286o = 0;

    /* renamed from: p */
    public int f197287p = 0;

    /* renamed from: q */
    public float f197288q = 1.0f;

    /* renamed from: r */
    public int f197289r = 0;

    /* renamed from: s */
    public int f197290s = 0;

    /* renamed from: t */
    public int f197291t = 0;

    /* renamed from: u */
    public int f197292u = 0;

    /* renamed from: v */
    public int f197293v = 0;

    /* renamed from: w */
    public int f197294w = 200;

    /* renamed from: x */
    public int f197295x = 200;

    /* renamed from: y */
    public int f197296y = 0;

    /* renamed from: z */
    public final com.tencent.mm.sdk.platformtools.q3 f197297z = new com.tencent.mm.sdk.platformtools.q3();
    public float A = 0.0f;
    public float B = 0.0f;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;

    public n3(Context context) {
        this.f197272a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.ui.tools.n3 r10, float r11, float r12, android.view.View r13, android.view.View r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.n3.a(com.tencent.mm.ui.tools.n3, float, float, android.view.View, android.view.View, android.view.View):void");
    }

    public final void b(View view, boolean z16) {
        int i16;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (this.f197273b == 0 && this.f197274c == 0) {
            this.f197273b = view.getWidth() / 2;
            this.f197274c = view.getHeight() / 2;
        }
        this.f197279h = this.f197273b - iArr[0];
        this.f197280i = this.f197274c - iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            width = this.f197277f;
            height = this.f197278g;
        }
        if (width != 0 && height != 0) {
            this.f197281j = this.f197275d / width;
            this.f197282k = this.f197276e / height;
        }
        float f16 = (this.f197290s == 0 && this.f197291t == 0 && this.f197292u == 0 && this.f197293v == 0) ? 1.0f : 1.1f;
        if (z16) {
            int i17 = this.f197277f;
            if (i17 != 0 && (i16 = this.f197278g) != 0) {
                this.f197281j = this.f197275d / i17;
                this.f197282k = this.f197276e / i16;
            }
            f16 = 1.0f;
        }
        float f17 = this.f197285n;
        if (f17 != 1.0d) {
            int i18 = this.f197279h + iArr[0];
            int i19 = this.f197280i + iArr[1];
            float f18 = this.f197281j * f17;
            this.f197283l = f18;
            this.f197284m = f18;
            this.f197280i = (int) (i19 - (this.f197287p * f18));
            this.f197279h = (int) (i18 - (this.f197286o * f18));
            return;
        }
        float f19 = this.f197281j;
        float f26 = this.f197282k;
        if (f19 > f26) {
            float f27 = f19 * f16;
            this.f197283l = f27;
            this.f197280i = (int) (this.f197280i - (((height * f27) - (this.f197276e * f16)) / 2.0f));
        } else {
            float f28 = f26 * f16;
            this.f197283l = f28;
            this.f197279h = (int) (this.f197279h - (((width * f28) - (this.f197275d * f16)) / 2.0f));
            int i26 = this.f197278g;
            if (i26 != 0 && i26 < height) {
                this.f197280i = (int) (this.f197280i - (((height * f28) - (this.f197276e * f16)) / 2.0f));
            }
        }
        float f29 = this.f197280i;
        int i27 = this.f197276e;
        float f36 = f16 - 1.0f;
        int i28 = this.f197289r;
        int i29 = (int) ((f29 - ((i27 * f36) / 2.0f)) - ((i28 * this.f197283l) / 2.0f));
        this.f197280i = i29;
        float f37 = this.f197279h;
        int i36 = this.f197275d;
        int i37 = (int) (f37 - ((i36 * f36) / 2.0f));
        this.f197279h = i37;
        int i38 = this.f197278g;
        if (i38 != 0 && this.f197274c < (height - i38) / 2) {
            this.f197280i = (int) (i29 + ((i27 * f36) / 2.0f));
        } else if (i38 != 0 && this.f197274c + i27 > (i38 + height) / 2) {
            this.f197280i = (int) (i29 - ((i27 * f36) / 2.0f));
        }
        if (i36 == 0 && i27 == 0) {
            this.f197283l = 0.5f;
            this.f197288q = 0.0f;
            this.f197279h = (int) (i37 - ((width * 0.5f) / 2.0f));
            this.f197280i = (int) ((this.f197280i - ((height * 0.5f) / 2.0f)) - ((i28 * 0.5f) / 2.0f));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "left: %s; top: %s; width: %s; height: %s; zoomScale: %s; LeftDelta: %s; TopDelta: %s", Integer.valueOf(this.f197273b), Integer.valueOf(this.f197274c), Integer.valueOf(this.f197275d), Integer.valueOf(this.f197276e), Float.valueOf(this.f197283l), Integer.valueOf(this.f197279h), Integer.valueOf(this.f197280i));
    }

    public void c(View view, View view2, i3 i3Var) {
        int i16;
        float f16;
        TimeInterpolator decelerateInterpolator;
        if (view == null || (i16 = this.f197296y) == 2 || i16 == 4 || i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImagePreviewAnimation", "[runEnterAnimation] %s %s ", Integer.valueOf(this.f197296y), view);
            return;
        }
        if (Float.isNaN(this.f197283l)) {
            return;
        }
        b(view, false);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(this.f197283l);
        view.setScaleY(this.f197283l);
        view.setTranslationX(this.f197279h);
        view.setTranslationY(this.f197280i);
        i2 i2Var = i2.EASE_IN_OUT;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/tools/ImagePreviewAnimation", "runEnterAnimation", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/ui/tools/ImagePreviewAnimation$ICallback;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/ui/tools/ImagePreviewAnimation", "runEnterAnimation", "(Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/ui/tools/ImagePreviewAnimation$ICallback;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (i3Var instanceof j3) {
                this.f197294w = 250;
                decelerateInterpolator = j2.a(i2Var);
            } else {
                decelerateInterpolator = new DecelerateInterpolator(1.2f);
            }
            f16 = 1.0f;
            view2.animate().setDuration(this.f197294w).setInterpolator(decelerateInterpolator).alpha(1.0f).setListener(new x2(this, view2));
        } else {
            f16 = 1.0f;
        }
        view.animate().setDuration(this.f197294w).setInterpolator(i3Var instanceof j3 ? j2.a(i2Var) : new DecelerateInterpolator(1.2f)).scaleX(f16).scaleY(f16).translationX(0.0f).translationY(0.0f).setUpdateListener(new z2(this, i3Var)).setListener(new y2(this, i3Var, view));
        this.f197297z.postDelayed(new a3(this, view), 10);
    }

    public void d(View view, View view2, boolean z16, i3 i3Var, g3 g3Var) {
        int i16;
        if (view == null || (i16 = this.f197296y) == 2 || i16 == 4 || i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "ExitAnimation not run! animationState: %s , gallery:%s", Integer.valueOf(this.f197296y), view);
            return;
        }
        if (z16) {
            this.f197295x = this.f197294w;
        } else {
            this.f197295x = 200;
            b(view, true);
        }
        if (view2 != null) {
            view2.animate().setDuration(this.f197295x).setInterpolator(new AccelerateDecelerateInterpolator()).alpha(0.0f).setListener(new b3(this, view2));
        }
        AnimationSet animationSet = new AnimationSet(true);
        if (!z16) {
            float f16 = this.f197283l;
            c3 c3Var = new c3(this, 1.0f, f16, 1.0f, f16, view, g3Var);
            c3Var.setDuration(this.f197295x);
            c3Var.setInterpolator(new DecelerateInterpolator(1.2f));
            animationSet.addAnimation(c3Var);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f197279h, 0.0f, this.f197280i);
            translateAnimation.setDuration(this.f197295x);
            translateAnimation.setInterpolator(new DecelerateInterpolator(1.2f));
            animationSet.addAnimation(translateAnimation);
        }
        d3 d3Var = new d3(this, 1.0f, this.f197288q, i3Var);
        d3Var.setDuration(this.f197295x);
        if (z16) {
            d3Var.setInterpolator(j2.a(i2.EASE_IN_OUT));
        } else {
            d3Var.setInterpolator(new DecelerateInterpolator(1.2f));
        }
        animationSet.addAnimation(d3Var);
        animationSet.setFillAfter(true);
        animationSet.setAnimationListener(new e3(this, i3Var));
        view.startAnimation(animationSet);
    }

    public void e(int i16, int i17, int i18, int i19) {
        this.f197273b = i16;
        this.f197274c = i17;
        this.f197275d = i18;
        this.f197276e = i19;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "setAnimationParam: left=%d, top=%d, width=%d, height=%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
    }
}
