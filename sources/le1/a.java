package le1;

import android.view.ViewPropertyAnimator;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f297944d;

    public a(d dVar) {
        this.f297944d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f297944d;
        if (dVar.getAlpha() == 0.0f || dVar.f297951h != null) {
            return;
        }
        dVar.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = dVar.animate();
        dVar.f297951h = viewPropertyAnimatorAnimate;
        viewPropertyAnimatorAnimate.alpha(0.0f).setListener(new c(dVar)).start();
    }
}
