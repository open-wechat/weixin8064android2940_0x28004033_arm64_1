package fq0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f232796d;

    public u(a0 a0Var) {
        this.f232796d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f232796d;
        View recommendTitleView = a0Var.getRecommendTitleView();
        kotlin.jvm.internal.o.f(recommendTitleView, "access$getRecommendTitleView(...)");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recommendTitleView, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel$appearView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recommendTitleView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recommendTitleView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel$appearView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View recommendTitleView2 = a0Var.getRecommendTitleView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(recommendTitleView2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel$appearView$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        recommendTitleView2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(recommendTitleView2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel$appearView$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
