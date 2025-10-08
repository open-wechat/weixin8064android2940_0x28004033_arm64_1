package l12;

import android.view.View;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f295089d;

    public c(d dVar) {
        this.f295089d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawerBuilder$onBuildDrawerFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecyclerViewDrawer.o(this.f295089d.n(), false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/account/api/component/FinderAccountSwitchDrawerBuilder$onBuildDrawerFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
