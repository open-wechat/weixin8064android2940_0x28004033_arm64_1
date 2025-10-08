package to0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f366129d;

    public l(u uVar) {
        this.f366129d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasPanelUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f366129d;
        i1 i1Var = new i1((Context) uVar.getContext(), 1, false);
        i1Var.f198461i = j.f366127d;
        i1Var.f198469q = new k(uVar);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/canvas/CanvasPanelUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
