package rc2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m2 f344242d;

    public k2(m2 m2Var) {
        this.f344242d = m2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveVisitorBottomFolderWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2 m2Var = this.f344242d;
        com.tencent.mm.sdk.platformtools.m2.j(m2Var.f344259f, "folder click", null);
        e72.d0 d0Var = (e72.d0) m2Var.f344258e.T0(e72.d0.class);
        if (d0Var != null) {
            if (d0Var.f219533y == null) {
                d0Var.f219533y = new e72.g(d0Var.B3(), d0Var.getStore());
            }
            e72.g gVar = d0Var.f219533y;
            if (gVar != null) {
                com.tencent.mm.plugin.finder.live.widget.d0.J(gVar, null, false, 0, 7, null);
            }
            d0Var.f219530v.postValue(Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveVisitorBottomFolderWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
