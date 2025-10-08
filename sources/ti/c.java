package ti;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes11.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f364643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f364644e;

    public c(d dVar, View view) {
        this.f364644e = dVar;
        this.f364643d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        d dVar = this.f364644e;
        i iVar = dVar.f364650i;
        if (iVar.f364662c) {
            iVar.f364661b.x = ((Integer) valueAnimator.getAnimatedValue("trans")).intValue();
            i iVar2 = dVar.f364650i;
            iVar2.f364660a.updateViewLayout(this.f364643d, iVar2.f364661b);
        }
    }
}
