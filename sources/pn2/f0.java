package pn2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.storage.y2;
import nt0.w1;
import oe2.o1;
import oe2.p1;
import rg0.j1;

/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f329013a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static ValueAnimator f329014b;

    /* renamed from: c, reason: collision with root package name */
    public static di5.a f329015c;

    public static void e(f0 f0Var, View view, long j16, long j17, float f16, di5.a aVar, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 2) != 0) {
            j16 = 150;
        }
        if ((i16 & 4) != 0) {
            j17 = 150;
        }
        if ((i16 & 8) != 0) {
            f16 = view.getContext().getResources().getDimension(R.dimen.f36550dv);
        }
        if ((i16 & 16) != 0) {
            aVar = null;
        }
        f0Var.getClass();
        float f17 = -f16;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, f17);
        objectAnimatorOfFloat.setDuration(j16);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f17, 0.0f);
        objectAnimatorOfFloat2.setDuration(j17);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat2.addUpdateListener(new h(aVar));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public static AnimatorSet h(f0 f0Var, View view, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            j16 = 500;
        }
        f0Var.getClass();
        kotlin.jvm.internal.o.g(view, "view");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.addUpdateListener(new l(view));
        valueAnimatorOfFloat.addListener(new i(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setStartDelay(300L);
        valueAnimatorOfFloat2.addUpdateListener(new m(view));
        valueAnimatorOfFloat2.addListener(new j(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    public static void m(f0 f0Var, View view, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            j16 = 500;
        }
        f0Var.getClass();
        kotlin.jvm.internal.o.g(view, "view");
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scale", 1.0f, 1.05f, 1.0f, 0.95f, 1.0f));
        valueAnimatorOfPropertyValuesHolder.setDuration(j16).addUpdateListener(new b0(view));
        valueAnimatorOfPropertyValuesHolder.start();
    }

    public static void n(f0 f0Var, View view, float f16, MotionEvent motionEvent, boolean z16, float f17, long j16, int i16, Object obj) {
        float f18 = (i16 & 2) != 0 ? 1.0f : f16;
        MotionEvent motionEvent2 = (i16 & 4) != 0 ? null : motionEvent;
        boolean z17 = (i16 & 8) != 0 ? false : z16;
        float f19 = (i16 & 16) != 0 ? 0.0f : f17;
        long j17 = (i16 & 32) != 0 ? 500L : j16;
        f0Var.getClass();
        kotlin.jvm.internal.o.g(view, "view");
        if (view.getVisibility() == 0) {
            return;
        }
        view.post(new e0(view, f18, motionEvent2, z17, f19, j17));
    }

    public final void a(View view, String str, float f16, float f17, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, f16, f17);
        objectAnimatorOfFloat.setDuration(250L);
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        } else {
            objectAnimatorOfFloat.addListener(new b(view));
        }
        objectAnimatorOfFloat.start();
    }

    public final void b(View view, long j16, long j17) {
        float f16 = -view.getContext().getResources().getDimension(R.dimen.f36550dv);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, f16);
        objectAnimatorOfFloat.setDuration(j16);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", f16, 0.0f);
        objectAnimatorOfFloat2.setDuration(j17);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "rotation", 0.0f, -5.0f);
        objectAnimatorOfFloat3.setDuration(j16);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "rotation", -5.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(j17);
        objectAnimatorOfFloat4.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSet, animatorSet2);
        animatorSet3.start();
    }

    public final void d(View view) {
        view.getGlobalVisibleRect(new Rect());
        Path path = new Path();
        float f16 = -view.getContext().getResources().getDimension(R.dimen.f36462bl);
        path.moveTo(f16, 0.0f);
        path.quadTo(view.getContext().getResources().getDimension(R.dimen.f36459bj) + f16, 0.0f - view.getContext().getResources().getDimension(R.dimen.f36462bl), f16 + view.getContext().getResources().getDimension(R.dimen.f36462bl), 0.0f);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new f(pathMeasure, new float[2], view));
        valueAnimatorOfFloat.addListener(new g(view));
        valueAnimatorOfFloat.start();
    }

    public final AnimatorSet f(View view, float f16, MotionEvent motionEvent, boolean z16, float f17, long j16) {
        kotlin.jvm.internal.o.g(view, "view");
        Animator animatorJ = j(view, f16, motionEvent, f17, j16);
        Animator animatorK = k(view, z16);
        AnimatorSet animatorSet = new AnimatorSet();
        o oVar = new o(z16, view);
        animatorSet.addListener(new k(oVar, oVar));
        animatorSet.playSequentially(animatorJ, animatorK);
        return animatorSet;
    }

    public final int i() {
        if (j1.u().d().o(y2.USERINFO_FINDER_LIKE_ANIMATION_SVR_DISABLE_BOOLEAN_SYNC, false)) {
            return 0;
        }
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119036g6).getValue()).p()).intValue();
    }

    public final Animator j(View view, float f16, MotionEvent motionEvent, float f17, long j16) {
        kotlin.jvm.internal.o.g(view, "view");
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scale", 0.5f * f16, 1.75f * f16, 1.25f * f16, f16 * 1.5f), PropertyValuesHolder.ofFloat("alpha", 0.7f, 0.5f, 0.8f, 1.0f));
        valueAnimatorOfPropertyValuesHolder.setDuration(j16).addUpdateListener(new q(view));
        valueAnimatorOfPropertyValuesHolder.addListener(new p(view, motionEvent, f17));
        return valueAnimatorOfPropertyValuesHolder;
    }

    public final Animator k(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new s(view));
        valueAnimatorOfFloat.setStartDelay(300L);
        valueAnimatorOfFloat.addListener(new r(view, z16, z16, view));
        return valueAnimatorOfFloat;
    }

    public final void l(FinderCommentInfo finderCommentInfo, ImageView imageView) {
        imageView.setImageDrawable(null);
        boolean zB = kotlin.jvm.internal.o.b(finderCommentInfo.getUsername(), w1.s());
        p1 p1Var = p1.f319052a;
        if (!zB) {
            p1Var.i().c(new oe2.w(finderCommentInfo.getHeadUrl(), null, 2, null), imageView, p1Var.h(o1.f319032n));
            return;
        }
        p1Var.i().c(new oe2.w("", null, 2, null), imageView, p1Var.h(o1.f319032n));
        if (((Number) a20.f118939a.U0().p()).intValue() == 1) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(imageView, w1.s());
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).ma(imageView, w1.s(), 0.0f);
        }
    }

    public final void o(s0 s0Var) {
        Object systemService = s0Var.f20431e.getSystemService("vibrator");
        if (systemService instanceof Vibrator) {
            if (Build.VERSION.SDK_INT >= 26) {
                ((Vibrator) systemService).vibrate(VibrationEffect.createOneShot(10L, 255));
            } else {
                ((Vibrator) systemService).vibrate(10L);
            }
        }
    }
}
