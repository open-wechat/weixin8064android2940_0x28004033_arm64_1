package rq0;

import android.view.View;
import android.widget.HorizontalScrollView;

/* loaded from: classes9.dex */
public final class g implements View.OnScrollChangeListener {

    /* renamed from: a */
    public final /* synthetic */ h f347945a;

    /* renamed from: b */
    public final /* synthetic */ View f347946b;

    public g(h hVar, View view) {
        this.f347945a = hVar;
        this.f347946b = view;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC$onViewCreated$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        HorizontalScrollView horizontalScrollView = view instanceof HorizontalScrollView ? (HorizontalScrollView) view : null;
        if (horizontalScrollView != null) {
            View view2 = this.f347946b;
            kotlin.jvm.internal.o.d(view2);
            h.O3(this.f347945a, view2, horizontalScrollView.canScrollHorizontally(1));
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC$onViewCreated$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
