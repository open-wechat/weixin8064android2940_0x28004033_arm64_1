package lp;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f298952d;

    public c(f fVar) {
        this.f298952d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        f fVar = this.f298952d;
        View view = fVar.f298960e;
        if (view == null || view.getVisibility() != 0 || fVar.f298962g) {
            return;
        }
        GameGLSurfaceView gameGLSurfaceView = fVar.f298964i;
        if (gameGLSurfaceView != null) {
            gameGLSurfaceView.setVisibility(0);
        }
        fVar.f298962g = true;
        View view2 = fVar.f298960e;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo GradientColorBackgroundView do alpha animation", new Object[0]);
        View view3 = fVar.f298960e;
        if (view3 == null || (viewPropertyAnimatorAnimate = view3.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(f.f298955n)) == null || (listener = duration.setListener(new b(this))) == null) {
            return;
        }
        listener.start();
    }
}
