package pi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes3.dex */
public final class q1 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327641f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f327642g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f327643h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f327644i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f327645m;

    /* renamed from: n, reason: collision with root package name */
    public qe0.z0 f327646n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f327647o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327641f = parent;
        this.f327642g = oh5.h.a(new l1(this));
        this.f327643h = oh5.h.a(new f1(this));
        this.f327644i = oh5.h.a(new k1(this));
        this.f327645m = oh5.h.a(new g1(this));
        this.f327646n = qe0.z0.f336002e;
        this.f327647o = oh5.h.a(new p1(this));
    }

    public final FrameLayout A() {
        Object value = ((oh5.n) this.f327643h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout B() {
        Object value = ((oh5.n) this.f327645m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout C() {
        Object value = ((oh5.n) this.f327644i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final qe0.u0 D() {
        return (qe0.u0) ((oh5.n) this.f327647o).getValue();
    }

    @Override // ki3.r2
    public void onAttach() {
        D().N3(5, new m1(this));
        qe0.u0 u0VarD = D();
        n1 n1Var = new n1(this);
        u0VarD.getClass();
        u0VarD.f335956h.observe(u0VarD.f335952d, n1Var);
        D().O3(1, new o1(this));
    }

    @Override // ki3.r2
    public void onDetach() {
        B().setBackground(null);
        qe0.z0 z0Var = this.f327646n;
        if (z0Var == qe0.z0.f336003f) {
            A().setScaleX(1.0f);
            A().setScaleY(1.0f);
        } else if (z0Var == qe0.z0.f336002e) {
            C().setScaleX(1.0f);
            C().setScaleY(1.0f);
        }
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        A().setOnClickListener(new h1(this));
        C().setOnClickListener(new i1(this));
        B().setOnClickListener(new j1(this));
        C().setScaleX(1.4f);
        C().setScaleY(1.4f);
    }

    public final void z(View view, float f16) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f16);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f16);
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(100L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
