package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class z2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ e3 f382811d;

    public z2(e3 e3Var) {
        this.f382811d = e3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.d dVar = (li3.d) obj;
        int i16 = dVar.f298299b;
        e3 e3Var = this.f382811d;
        if (i16 != 0) {
            View viewC = e3Var.c();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewC2 = e3Var.c();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewC2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewC2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$1", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(e3Var.c(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(e3Var.c(), "alpha", 0.0f, 1.0f);
        Bundle bundle = dVar.f298300c;
        Float fValueOf = bundle != null ? Float.valueOf(bundle.getFloat("PARAM_1_FLOAT")) : null;
        e3Var.f382529x = fValueOf != null ? fValueOf.floatValue() : e3Var.c().getWidth() / 2.0f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuBeautyPlugin", "BEAUTY_UNFOLD_BAR >> " + fValueOf + ", " + e3Var.f382529x, null);
        e3Var.c().setPivotX(e3Var.f382529x);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
