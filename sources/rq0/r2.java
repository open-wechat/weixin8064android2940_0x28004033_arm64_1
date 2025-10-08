package rq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348301d;

    public r2(c5 c5Var) {
        this.f348301d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c5 c5Var = this.f348301d;
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q qVar = (com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q) c5Var.k4().f438117b.j();
        if (!((qVar == null ? false : qVar instanceof com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.r) && com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(qVar))) {
            yo0.e.b((yo0.e) ((oh5.n) c5Var.B).getValue(), false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MainComposingUIC$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
