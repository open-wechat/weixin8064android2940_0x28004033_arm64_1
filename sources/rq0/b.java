package rq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f347780d;

    public b(h hVar) {
        this.f347780d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c5 c5Var = (c5) ((oh5.n) this.f347780d.C).getValue();
        kq0.b bVar = kq0.b.f293547h;
        c5Var.getClass();
        ((la) ((oh5.n) c5Var.f8220t).getValue()).cancel();
        c5.z4(c5Var, (zp0.v0) ((oh5.n) c5Var.Q).getValue(), null, false, bVar, 6, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC$initListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
