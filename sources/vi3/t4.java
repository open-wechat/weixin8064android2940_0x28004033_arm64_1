package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ i5 f382726d;

    public t4(i5 i5Var) {
        this.f382726d = i5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.d dVar = (li3.d) obj;
        int i16 = dVar.f298299b;
        i5 i5Var = this.f382726d;
        if (i16 != 0) {
            View viewB = i5Var.b();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewB2 = i5Var.b();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewB2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i5Var.b(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i5Var.b(), "alpha", 0.0f, 1.0f);
        Bundle bundle = dVar.f298300c;
        Float fValueOf = bundle != null ? Float.valueOf(bundle.getFloat("PARAM_1_FLOAT")) : null;
        i5Var.f382585v = fValueOf != null ? fValueOf.floatValue() : i5Var.b().getWidth() / 2.0f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuRatioPlugin", "RATIO_UNFOLD_BAR >> " + fValueOf + ", " + i5Var.f382585v, null);
        i5Var.b().setPivotX(i5Var.f382585v);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
