package rq0;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class t3 implements yo0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f348346a;

    public t3(c5 c5Var) {
        this.f348346a = c5Var;
    }

    @Override // yo0.f
    public void a(boolean z16, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q composingPanel, yo0.d stack) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        kotlin.jvm.internal.o.g(stack, "stack");
        c5 c5Var = this.f348346a;
        c5Var.C3().a4();
        if (!stack.f438117b.isEmpty()) {
            View view = c5Var.E;
            if (view == null) {
                kotlin.jvm.internal.o.o("mcBackBtn");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$panelHiddenChanged$1", "onHiddenChange", "(ZLcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/IComposingPanel;Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/navigation/GlobalPanelStack;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$panelHiddenChanged$1", "onHiddenChange", "(ZLcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/IComposingPanel;Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/navigation/GlobalPanelStack;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup viewGroup = c5Var.F3().f348453w;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("musicTipContainer");
                throw null;
            }
        }
        View view2 = c5Var.E;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mcBackBtn");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$panelHiddenChanged$1", "onHiddenChange", "(ZLcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/IComposingPanel;Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/navigation/GlobalPanelStack;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$panelHiddenChanged$1", "onHiddenChange", "(ZLcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/IComposingPanel;Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/base/navigation/GlobalPanelStack;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewGroup viewGroup2 = c5Var.F3().f348453w;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
    }
}
