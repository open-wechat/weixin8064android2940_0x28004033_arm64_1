package oh1;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f319566d;

    /* renamed from: e */
    public final /* synthetic */ q f319567e;

    public o(ArrayList arrayList, q qVar) {
        this.f319566d = arrayList;
        this.f319567e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f319566d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.f319567e;
            if (!zHasNext) {
                arrayList.clear();
                qVar.f319578n.remove(arrayList);
                return;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            c cVar = (c) next;
            qVar.getClass();
            h3 h3Var = cVar.f319524a;
            View view = h3Var != null ? h3Var.itemView : null;
            h3 h3Var2 = cVar.f319525b;
            View view2 = h3Var2 != null ? h3Var2.itemView : null;
            ArrayList arrayList2 = qVar.f319582r;
            oh5.l lVar = cVar.f319530g;
            if (view != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                long j16 = 2;
                objectAnimatorOfFloat.setDuration(qVar.f7812f / j16);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).after(qVar.f7812f / j16);
                if (lVar != null) {
                    Number number = (Number) lVar.f319907d;
                    int iIntValue = number.intValue();
                    Number number2 = (Number) lVar.f319908e;
                    if (iIntValue > number2.intValue()) {
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(number.intValue(), number2.intValue());
                        valueAnimatorOfInt.addUpdateListener(new f(view));
                        valueAnimatorOfInt.addListener(new g(view));
                        valueAnimatorOfInt.setDuration(qVar.f7812f);
                        animatorSet.play(valueAnimatorOfInt);
                    }
                }
                ViewPropertyAnimator duration = view.animate().setDuration(qVar.f7812f);
                kotlin.jvm.internal.o.f(duration, "setDuration(...)");
                arrayList2.add(cVar.f319524a);
                duration.translationX(cVar.f319528e - cVar.f319526c);
                duration.translationY(cVar.f319529f - cVar.f319527d);
                duration.setListener(new h(qVar, cVar, duration, animatorSet, view)).start();
                animatorSet.start();
            }
            if (view2 != null) {
                h0 h0Var = new h0();
                if (lVar != null) {
                    Number number3 = (Number) lVar.f319907d;
                    int iIntValue2 = number3.intValue();
                    Number number4 = (Number) lVar.f319908e;
                    if (iIntValue2 < number4.intValue()) {
                        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(number3.intValue(), number4.intValue());
                        h0Var.f292782d = valueAnimatorOfInt2;
                        valueAnimatorOfInt2.addUpdateListener(new i(view2));
                        ((ValueAnimator) h0Var.f292782d).addListener(new j(view2));
                        ((ValueAnimator) h0Var.f292782d).setDuration(qVar.f7812f);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList3);
                View view3 = view2;
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateChangeImpl", "(Lcom/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$ChangeInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateChangeImpl", "(Lcom/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$ChangeInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
                arrayList2.add(cVar.f319525b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(qVar.f7812f).alpha(1.0f).setListener(new k(qVar, cVar, viewPropertyAnimatorAnimate, h0Var, view3)).start();
                ValueAnimator valueAnimator = (ValueAnimator) h0Var.f292782d;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            }
        }
    }
}
