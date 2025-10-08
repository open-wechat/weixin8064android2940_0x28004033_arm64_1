package fl3;

import android.view.View;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231320d;

    public b(j jVar) {
        this.f231320d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        androidx.lifecycle.c1 c1VarA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/DemoConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(d.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(d.class);
        }
        MvvmStorage.F3(((d) c1VarA).C3(k.class), this.f231320d.f231393d, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/DemoConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
