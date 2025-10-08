package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m4 f382556d;

    public h4(m4 m4Var) {
        this.f382556d = m4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.d dVar = (li3.d) obj;
        int i16 = dVar.f298299b;
        m4 m4Var = this.f382556d;
        if (i16 != 0) {
            View viewA = m4Var.a();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewA2 = m4Var.a();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewA2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewA2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m4Var.a(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(m4Var.a(), "alpha", 0.0f, 1.0f);
        Bundle bundle = dVar.f298300c;
        Float fValueOf = bundle != null ? Float.valueOf(bundle.getFloat("PARAM_1_FLOAT")) : null;
        m4Var.f382635p = fValueOf != null ? fValueOf.floatValue() : m4Var.a().getWidth() / 2.0f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuFilterPlugin", "FILTER_UNFOLD_BAR >> " + fValueOf + ", " + m4Var.f382635p, null);
        m4Var.a().setPivotX(m4Var.f382635p);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
