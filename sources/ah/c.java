package ah;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes11.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ View f3210d;

    /* renamed from: e */
    public final /* synthetic */ d f3211e;

    public c(d dVar, View view) {
        this.f3211e = dVar;
        this.f3210d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        d dVar = this.f3211e;
        View view = dVar.f3219n.f3243e;
        if (view == null || view.hashCode() != dVar.f3218m) {
            return;
        }
        dVar.f3216h.x = ((Integer) valueAnimator.getAnimatedValue("trans")).intValue();
        dVar.f3217i.updateViewLayout(this.f3210d, dVar.f3216h);
    }
}
