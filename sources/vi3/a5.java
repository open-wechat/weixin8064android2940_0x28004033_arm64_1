package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f382474d;

    public a5(i5 i5Var) {
        this.f382474d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initRatioBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimatorSet animatorSet = new AnimatorSet();
        i5 i5Var = this.f382474d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i5Var.b(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i5Var.b(), "alpha", 1.0f, 0.0f);
        i5Var.b().setPivotX(i5Var.f382585v);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new z4(i5Var));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initRatioBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
