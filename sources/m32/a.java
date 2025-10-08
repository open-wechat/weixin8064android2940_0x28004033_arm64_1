package m32;

import android.view.View;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f302193d;

    public a(b bVar) {
        this.f302193d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/component/FinderPostAccountSwitchDrawerBuilder$onBuildDrawerHeader$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecyclerViewDrawer.o(this.f302193d.n(), false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/component/FinderPostAccountSwitchDrawerBuilder$onBuildDrawerHeader$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
