package vi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m4 f382547d;

    public g4(m4 m4Var) {
        this.f382547d = m4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initFilterBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimatorSet animatorSet = new AnimatorSet();
        m4 m4Var = this.f382547d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m4Var.a(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(m4Var.a(), "alpha", 1.0f, 0.0f);
        m4Var.a().setPivotX(m4Var.f382635p);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new f4(m4Var));
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initFilterBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
