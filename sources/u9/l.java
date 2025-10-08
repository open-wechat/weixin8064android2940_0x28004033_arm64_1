package u9;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.VisibilityAwareImageButton;
import java.util.ArrayList;
import v9.a0;

/* loaded from: classes12.dex */
public abstract class l {

    /* renamed from: b, reason: collision with root package name */
    public Animator f371569b;

    /* renamed from: c, reason: collision with root package name */
    public m9.h f371570c;

    /* renamed from: d, reason: collision with root package name */
    public m9.h f371571d;

    /* renamed from: e, reason: collision with root package name */
    public m9.h f371572e;

    /* renamed from: f, reason: collision with root package name */
    public m9.h f371573f;

    /* renamed from: g, reason: collision with root package name */
    public float f371574g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f371575h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f371576i;

    /* renamed from: j, reason: collision with root package name */
    public v9.d f371577j;

    /* renamed from: k, reason: collision with root package name */
    public Drawable f371578k;

    /* renamed from: l, reason: collision with root package name */
    public float f371579l;

    /* renamed from: m, reason: collision with root package name */
    public float f371580m;

    /* renamed from: n, reason: collision with root package name */
    public float f371581n;

    /* renamed from: o, reason: collision with root package name */
    public int f371582o;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f371584q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f371585r;

    /* renamed from: s, reason: collision with root package name */
    public final VisibilityAwareImageButton f371586s;

    /* renamed from: t, reason: collision with root package name */
    public final aa.b f371587t;

    /* renamed from: y, reason: collision with root package name */
    public ViewTreeObserver.OnPreDrawListener f371592y;

    /* renamed from: z, reason: collision with root package name */
    public static final TimeInterpolator f371567z = m9.a.f303590c;
    public static final int[] A = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] B = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] D = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] E = {R.attr.state_enabled};
    public static final int[] F = new int[0];

    /* renamed from: a, reason: collision with root package name */
    public int f371568a = 0;

    /* renamed from: p, reason: collision with root package name */
    public float f371583p = 1.0f;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f371588u = new Rect();

    /* renamed from: v, reason: collision with root package name */
    public final RectF f371589v = new RectF();

    /* renamed from: w, reason: collision with root package name */
    public final RectF f371590w = new RectF();

    /* renamed from: x, reason: collision with root package name */
    public final Matrix f371591x = new Matrix();

    public l(VisibilityAwareImageButton visibilityAwareImageButton, aa.b bVar) {
        this.f371586s = visibilityAwareImageButton;
        this.f371587t = bVar;
        a0 a0Var = new a0();
        a0Var.a(A, d(new h(this)));
        a0Var.a(B, d(new g(this)));
        a0Var.a(C, d(new g(this)));
        a0Var.a(D, d(new g(this)));
        a0Var.a(E, d(new j(this)));
        a0Var.a(F, d(new f(this)));
        this.f371574g = visibilityAwareImageButton.getRotation();
    }

    public final void a(float f16, Matrix matrix) {
        matrix.reset();
        if (this.f371586s.getDrawable() == null || this.f371582o == 0) {
            return;
        }
        RectF rectF = this.f371589v;
        RectF rectF2 = this.f371590w;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i16 = this.f371582o;
        rectF2.set(0.0f, 0.0f, i16, i16);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i17 = this.f371582o;
        matrix.postScale(f16, f16, i17 / 2.0f, i17 / 2.0f);
    }

    public final AnimatorSet b(m9.h hVar, float f16, float f17, float f18) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f16};
        VisibilityAwareImageButton visibilityAwareImageButton = this.f371586s;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) property, fArr);
        hVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) View.SCALE_X, f17);
        hVar.d("scale").a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(visibilityAwareImageButton, (Property<VisibilityAwareImageButton, Float>) View.SCALE_Y, f17);
        hVar.d("scale").a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f371591x;
        a(f18, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(visibilityAwareImageButton, new m9.f(), new m9.g(), new Matrix(matrix));
        hVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        m9.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public v9.d c(int i16, ColorStateList colorStateList) {
        Context context = this.f371586s.getContext();
        v9.d dVarH = h();
        Object obj = u3.j.f369215a;
        int iA = u3.f.a(context, com.tencent.mm.R.color.f35711jp);
        int iA2 = u3.f.a(context, com.tencent.mm.R.color.f35710jo);
        int iA3 = u3.f.a(context, com.tencent.mm.R.color.f35708jm);
        int iA4 = u3.f.a(context, com.tencent.mm.R.color.f35709jn);
        dVarH.f380269f = iA;
        dVarH.f380270g = iA2;
        dVarH.f380271h = iA3;
        dVarH.f380272i = iA4;
        float f16 = i16;
        if (dVarH.f380268e != f16) {
            dVarH.f380268e = f16;
            dVarH.f380264a.setStrokeWidth(f16 * 1.3333f);
            dVarH.f380275l = true;
            dVarH.invalidateSelf();
        }
        if (colorStateList != null) {
            dVarH.f380274k = colorStateList.getColorForState(dVarH.getState(), dVarH.f380274k);
        }
        dVarH.f380273j = colorStateList;
        dVarH.f380275l = true;
        dVarH.invalidateSelf();
        return dVarH;
    }

    public final ValueAnimator d(k kVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f371567z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(kVar);
        valueAnimator.addUpdateListener(kVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public abstract float e();

    public abstract void f(Rect rect);

    public abstract void g();

    public abstract v9.d h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f16, float f17, float f18);

    public abstract void l(Rect rect);

    public abstract void m(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i16);

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f371576i;
        if (drawable != null) {
            y3.b.h(drawable, z9.a.a(colorStateList));
        }
    }

    public final void o() {
        Rect rect = this.f371588u;
        f(rect);
        l(rect);
        int i16 = rect.left;
        int i17 = rect.top;
        int i18 = rect.right;
        int i19 = rect.bottom;
        FloatingActionButton floatingActionButton = ((b) this.f371587t).f371553a;
        floatingActionButton.f26132r.set(i16, i17, i18, i19);
        int i26 = floatingActionButton.f26129o;
        floatingActionButton.setPadding(i16 + i26, i17 + i26, i18 + i26, i19 + i26);
    }
}
