package gw4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class d implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g f256644d;

    public d(g gVar) {
        this.f256644d = gVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        g gVar = this.f256644d;
        Animator.AnimatorListener animatorListener = gVar.f256657n;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animator);
        }
        HashMap map = gVar.f256639b;
        if (map != null) {
            map.remove(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        g gVar = this.f256644d;
        Animator.AnimatorListener animatorListener = gVar.f256657n;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
        HashMap map = gVar.f256639b;
        if (map != null) {
            Runnable runnable = (Runnable) map.get(animator);
            if (runnable != null) {
                runnable.run();
            }
            gVar.f256639b.remove(animator);
        }
        gVar.f256661r.remove(animator);
        if (gVar.f256661r.isEmpty()) {
            gVar.f256657n = null;
        }
        gVar.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f256644d.f256657n;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        g gVar = this.f256644d;
        Animator.AnimatorListener animatorListener = gVar.f256657n;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animator);
        }
        HashMap map = gVar.f256638a;
        if (map != null) {
            Runnable runnable = (Runnable) map.get(animator);
            if (runnable != null) {
                runnable.run();
            }
            gVar.f256638a.remove(animator);
        }
        gVar.getClass();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        g gVar = this.f256644d;
        a aVar = gVar.f256642e;
        if (aVar != null) {
            aVar.a(animatedFraction);
        }
        f fVar = (f) gVar.f256661r.get(valueAnimator);
        if ((fVar.f256648a & 511) != 0 && (view = (View) gVar.f256650g.get()) != null) {
            view.invalidate();
        }
        ArrayList arrayList = fVar.f256649b;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                e eVar = (e) arrayList.get(i16);
                float f16 = eVar.f256646b + (eVar.f256647c * animatedFraction);
                View view2 = (View) gVar.f256650g.get();
                if (view2 != null) {
                    int i17 = eVar.f256645a;
                    if (i17 == 1) {
                        view2.setTranslationX(f16);
                    } else if (i17 == 2) {
                        view2.setTranslationY(f16);
                    } else if (i17 == 4) {
                        view2.setScaleX(f16);
                    } else if (i17 == 8) {
                        view2.setScaleY(f16);
                    } else if (i17 == 16) {
                        view2.setRotation(f16);
                    } else if (i17 == 32) {
                        view2.setRotationX(f16);
                    } else if (i17 == 64) {
                        view2.setRotationY(f16);
                    } else if (i17 == 128) {
                        view2.setX(f16);
                    } else if (i17 == 256) {
                        view2.setY(f16);
                    } else if (i17 == 512) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Float.valueOf(f16));
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/anim/animator/ViewPropertyAnimatorHC", "setValue", "(IF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                        ie0.a.f(view2, "com/tencent/mm/ui/anim/animator/ViewPropertyAnimatorHC", "setValue", "(IF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                }
            }
        }
        View view3 = (View) gVar.f256650g.get();
        if (view3 != null) {
            view3.invalidate();
        }
    }
}
