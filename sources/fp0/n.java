package fp0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.f0;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f232543d;

    public n(u uVar) {
        this.f232543d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel$initListeners$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u filterPanel = this.f232543d;
        i iVar = filterPanel.U;
        if (iVar != null) {
            gp0.k filterInfo = filterPanel.f232553J;
            h hVar = (h) iVar;
            kotlin.jvm.internal.o.g(filterPanel, "filterPanel");
            kotlin.jvm.internal.o.g(filterInfo, "filterInfo");
            f0 f0Var = new f0(hVar.f232535a);
            f0Var.d(R.string.lkp);
            f0Var.f(R.string.lkq);
            f0Var.f198396b.E = new g(filterPanel, hVar, filterInfo);
            f0Var.e(R.string.apj);
            f0Var.h();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel$initListeners$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
