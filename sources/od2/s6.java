package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s6 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ u6 f318544d;

    /* renamed from: e */
    public final /* synthetic */ rc2.n2 f318545e;

    public s6(u6 u6Var, rc2.n2 n2Var) {
        this.f318544d = u6Var;
        this.f318545e = n2Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.p pVar = this.f318544d.f318617e;
        kotlin.jvm.internal.o.d(view);
        pVar.invoke(view, this.f318545e);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
