package u83;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import bv4.n0;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class t {

    /* renamed from: a */
    public final View f371536a;

    /* renamed from: b */
    public Animator f371537b;

    /* renamed from: c */
    public Animator f371538c;

    public t(View view) {
        this.f371536a = view;
    }

    public final Animator a(int i16, AnimatorListenerAdapter animatorListenerAdapter) {
        AnimatorSet animatorSet = new AnimatorSet();
        float alpha = 1.0f;
        View view = this.f371536a;
        if (view != null && view.getVisibility() == 0) {
            alpha = view.getAlpha();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", alpha, 0.0f);
        kotlin.jvm.internal.o.f(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(lw4.h.f301234a.a());
        animatorSet.playTogether(objectAnimatorOfFloat);
        if (animatorListenerAdapter != null) {
            animatorSet.addListener(animatorListenerAdapter);
        }
        m2.j("MicroMsg.FloatBallViewAnimationHandler", "anim hide beginAlpha: %s, endAlpha: %s", Float.valueOf(alpha), Float.valueOf(0.0f));
        return animatorSet;
    }

    public final Animator b(k75.a aVar, float f16, float f17) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f371536a, "alpha", f16, f17);
        kotlin.jvm.internal.o.f(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(lw4.h.f301234a.a());
        animatorSet.playTogether(objectAnimatorOfFloat);
        if (aVar != null) {
            animatorSet.addListener(aVar);
        }
        m2.j("MicroMsg.FloatBallViewAnimationHandler", "anim show beginAlpha: %s, endAlpha: %s", Float.valueOf(f16), Float.valueOf(f17));
        return animatorSet;
    }

    public final Animator c(boolean z16, int i16, boolean z17, k75.a aVar) {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f371536a;
        ObjectAnimator objectAnimatorOfFloat = z16 ? z17 ? ObjectAnimator.ofFloat(view, "translationX", -i16, 0.0f) : ObjectAnimator.ofFloat(view, "translationX", i16, 0.0f) : z17 ? ObjectAnimator.ofFloat(view, "translationX", 0.0f, -i16) : ObjectAnimator.ofFloat(view, "translationX", 0.0f, i16);
        objectAnimatorOfFloat.setDuration(800L);
        animatorSet.playTogether(objectAnimatorOfFloat);
        if (aVar != null) {
            animatorSet.addListener(aVar);
        }
        return animatorSet;
    }

    public final boolean d() {
        Animator animator = this.f371538c;
        if (animator != null) {
            return animator.isRunning();
        }
        return false;
    }

    public final boolean e() {
        Animator animator = this.f371537b;
        if (animator != null) {
            return animator.isRunning();
        }
        return false;
    }

    public final void f(int i16, boolean z16, boolean z17, k75.a aVar) {
        View view = this.f371536a;
        if (view == null) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (d()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingHide", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (e()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel show animator", null);
            if (aVar != null) {
                aVar.a(null);
            }
            Animator animator = this.f371537b;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (z16) {
            r rVar = new r(view, aVar);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -i16);
            kotlin.jvm.internal.o.f(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            animatorSet.playTogether(objectAnimatorOfFloat);
            animatorSet.addListener(rVar);
            this.f371538c = animatorSet;
        } else if (z17) {
            this.f371538c = a(i16, new r(view, aVar));
        } else {
            r rVar2 = new r(view, aVar);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.addListener(rVar2);
            this.f371538c = animatorSet2;
        }
        Animator animator2 = this.f371538c;
        if (animator2 != null) {
            animator2.start();
        }
    }

    public final void g(int i16, boolean z16, k75.a aVar) {
        View view = this.f371536a;
        if (view == null) {
            return;
        }
        if (d()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingHide", null);
            return;
        }
        if (e()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel show animator", null);
            Animator animator = this.f371537b;
            if (animator != null) {
                animator.cancel();
            }
        }
        Animator animatorC = c(false, i16, z16, new r(view, aVar));
        this.f371538c = animatorC;
        animatorC.start();
    }

    public final void h(boolean z16, k75.a aVar, float f16, float f17) {
        Animator animatorB;
        View view = this.f371536a;
        if (view == null) {
            return;
        }
        if (e()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingShow", null);
            return;
        }
        if (d()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel hide animator", null);
            Animator animator = this.f371538c;
            if (animator != null) {
                animator.cancel();
            }
        }
        if (!((i1) n0.c(i1.class)).ga()) {
            s sVar = new s(view, aVar);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            kotlin.jvm.internal.o.f(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(300L);
            animatorSet.playTogether(objectAnimatorOfFloat);
            animatorSet.addListener(sVar);
            animatorB = animatorSet;
        } else if (z16) {
            animatorB = b(new s(view, aVar), f16, f17);
        } else {
            s sVar2 = new s(view, aVar);
            float fC = ((p1) ((l0) n0.c(l0.class))).ma().c();
            float f18 = view.getVisibility() == 8 ? 0.0f : fC;
            if (!(view.getVisibility() == 8) || fC <= 0.0f) {
                fC = 1.0f;
            }
            animatorB = b(sVar2, f18, fC);
        }
        this.f371537b = animatorB;
        animatorB.start();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowAnimInner", "(ZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowAnimInner", "(ZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;FF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void i(int i16, boolean z16, k75.a aVar) {
        View view = this.f371536a;
        if (view == null) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (e()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingShow", null);
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (d()) {
            m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel hide animator", null);
            Animator animator = this.f371538c;
            if (animator != null) {
                animator.cancel();
            }
        }
        Animator animatorC = c(true, i16, z16, new s(view, aVar));
        this.f371537b = animatorC;
        animatorC.start();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowTranslateAnimation", "(IZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowTranslateAnimation", "(IZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowTranslateAnimation", "(IZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBViewAnimationHandler", "playShowTranslateAnimation", "(IZLcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
