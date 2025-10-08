package p62;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class z implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ a0 f325250d;

    /* renamed from: e */
    public final /* synthetic */ String f325251e;

    public z(a0 a0Var, String str) {
        this.f325250d = a0Var;
        this.f325251e = str;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#onAnimationCancel view=" + mMPAGView, null);
        View view = this.f325250d.f324601d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$showPagView$1$1", "onAnimationCancel", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$showPagView$1$1", "onAnimationCancel", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#onAnimationStart view=" + mMPAGView, null);
        a0 a0Var = this.f325250d;
        FrameLayout frameLayout = a0Var.f324605h;
        if (frameLayout != null) {
            kotlinx.coroutines.q2 q2Var = a0Var.f324604g;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            a0Var.f324604g = kotlinx.coroutines.l.d(a0Var.f324603f, null, null, new x(a0Var, frameLayout, this.f325251e, null), 3, null);
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#onAnimationEnd view=" + mMPAGView, null);
        View view = this.f325250d.f324601d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$showPagView$1$1", "onAnimationEnd", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$showPagView$1$1", "onAnimationEnd", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#onAnimationRepeat view=" + mMPAGView, null);
    }
}
