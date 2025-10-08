package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e3 f382731d;

    public u2(e3 e3Var) {
        this.f382731d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimatorSet animatorSet = new AnimatorSet();
        e3 e3Var = this.f382731d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(e3Var.c(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(e3Var.c(), "alpha", 1.0f, 0.0f);
        e3Var.c().setPivotX(e3Var.f382529x);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new t2(e3Var));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initBeautyBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
