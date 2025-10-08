package b82;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class a implements Animator.AnimatorListener {

    /* renamed from: d */
    public final Context f13021d;

    /* renamed from: e */
    public final String f13022e;

    /* renamed from: f */
    public final int f13023f;

    /* renamed from: g */
    public final int f13024g;

    /* renamed from: h */
    public Rect f13025h;

    /* renamed from: i */
    public Rect f13026i;

    /* renamed from: m */
    public di5.a f13027m;

    /* renamed from: n */
    public View f13028n;

    /* renamed from: o */
    public AnimatorSet f13029o;

    public a(Context context) {
        o.g(context, "context");
        this.f13021d = context;
        this.f13022e = "Finder." + r();
        g82.a aVar = g82.a.f236748a;
        this.f13023f = g82.a.f236749b;
        this.f13024g = g82.a.f236750c;
    }

    public void j(z72.b builder) {
        o.g(builder, "builder");
        Rect rectQ = q();
        Rect rectS = s();
        float fWidth = (rectS.width() * 1.0f) / rectQ.width();
        float fHeight = (rectS.height() * 1.0f) / rectQ.height();
        float fCenterX = rectS.centerX() - rectQ.centerX();
        float fCenterY = rectS.centerY() - rectQ.centerY();
        m2.j(this.f13022e, "setTransitionAnimator sourceRect: " + rectQ + "  targetRect: " + rectS + " scaleRatioX: " + fWidth + "  scaleRatioY: " + fHeight + "  translationX: " + fCenterX + "  translationY: " + fCenterY + ' ', null);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f13028n, "scaleX", 1.0f, fWidth);
        o.f(objectAnimatorOfFloat, "ofFloat(...)");
        builder.a(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f13028n, "scaleY", 1.0f, fHeight);
        o.f(objectAnimatorOfFloat2, "ofFloat(...)");
        builder.a(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f13028n, "translationX", 0.0f, fCenterX);
        o.f(objectAnimatorOfFloat3, "ofFloat(...)");
        builder.a(objectAnimatorOfFloat3);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f13028n, "translationY", 0.0f, fCenterY);
        o.f(objectAnimatorOfFloat4, "ofFloat(...)");
        builder.a(objectAnimatorOfFloat4);
    }

    public abstract void k();

    public void l() {
        this.f13025h = n();
        this.f13026i = m();
        String str = "targetRect = " + s();
        String str2 = this.f13022e;
        m2.j(str2, str, null);
        m2.j(str2, "sourceRect = " + q(), null);
        this.f13028n = o();
        k();
    }

    public abstract Rect m();

    public abstract Rect n();

    public abstract View o();

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        o.g(p06, "p0");
        m2.j(this.f13022e, "onAnimationEnd", null);
        di5.a aVar = this.f13027m;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f13027m = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        o.g(p06, "p0");
    }

    public abstract void p();

    public Rect q() {
        Rect rect = this.f13026i;
        if (rect != null) {
            return rect;
        }
        o.o("sourceRect");
        throw null;
    }

    public abstract String r();

    public Rect s() {
        Rect rect = this.f13025h;
        if (rect != null) {
            return rect;
        }
        o.o("targetRect");
        throw null;
    }

    public long t() {
        return 240L;
    }

    public void u(di5.a onAnimationEndCallback) {
        o.g(onAnimationEndCallback, "onAnimationEndCallback");
        this.f13027m = onAnimationEndCallback;
        z72.b bVar = new z72.b();
        j(bVar);
        ArrayList animatorList = bVar.f442322a;
        o.g(animatorList, "animatorList");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(t());
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(animatorList);
        this.f13029o = animatorSet;
        animatorSet.addListener(this);
        animatorSet.start();
    }
}
