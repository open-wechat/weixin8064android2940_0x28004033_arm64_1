package k15;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285690d;

    public p0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        this.f285690d = mPWebSearchHomeHalfScreen;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285690d;
        View view2 = (View) ((oh5.n) mPWebSearchHomeHalfScreen.F).getValue();
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/halfscreen/custom/MPWebSearchHomeHalfScreen$onViewCreated$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/ui/halfscreen/custom/MPWebSearchHomeHalfScreen$onViewCreated$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (((Boolean) ((oh5.n) mPWebSearchHomeHalfScreen.C).getValue()).booleanValue() || (view = (View) ((oh5.n) mPWebSearchHomeHalfScreen.F).getValue()) == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.3f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.start();
    }
}
