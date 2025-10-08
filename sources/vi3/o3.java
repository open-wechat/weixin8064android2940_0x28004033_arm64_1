package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y3 f382660d;

    public o3(y3 y3Var) {
        this.f382660d = y3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimatorSet animatorSet = new AnimatorSet();
        y3 y3Var = this.f382660d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(y3Var.c(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(y3Var.c(), "alpha", 1.0f, 0.0f);
        y3Var.c().setPivotX(y3Var.C);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new n3(y3Var));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuCountDownPlugin$initSecondBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
