package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h3 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ y3 f382555d;

    public h3(y3 y3Var) {
        this.f382555d = y3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.d dVar = (li3.d) obj;
        int i16 = dVar.f298299b;
        y3 y3Var = this.f382555d;
        if (i16 != 0) {
            View viewC = y3Var.c();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewC2 = y3Var.c();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewC2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewC2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(y3Var.c(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(y3Var.c(), "alpha", 0.0f, 1.0f);
        Bundle bundle = dVar.f298300c;
        Float fValueOf = bundle != null ? Float.valueOf(bundle.getFloat("PARAM_1_FLOAT")) : null;
        y3Var.C = fValueOf != null ? fValueOf.floatValue() : y3Var.c().getWidth() / 2.0f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuCountDownPlugin", "COUNTDOWN_UNFOLD_BAR >> " + fValueOf + ", " + y3Var.C, null);
        y3Var.c().setPivotX(y3Var.C);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
