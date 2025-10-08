package k15;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.ui.halfscreen.custom.WebSearchHomeHalfScreen;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebSearchHomeHalfScreen f285677d;

    public k1(WebSearchHomeHalfScreen webSearchHomeHalfScreen) {
        this.f285677d = webSearchHomeHalfScreen;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        WebSearchHomeHalfScreen webSearchHomeHalfScreen = this.f285677d;
        View view = (View) ((oh5.n) webSearchHomeHalfScreen.f195700v).getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/halfscreen/custom/WebSearchHomeHalfScreen$onViewCreated$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/halfscreen/custom/WebSearchHomeHalfScreen$onViewCreated$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view2 = (View) ((oh5.n) webSearchHomeHalfScreen.f195700v).getValue();
        if (view2 == null || (viewPropertyAnimatorAnimate = view2.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.3f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setInterpolator(lw4.h.f301234a.a());
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.start();
    }
}
