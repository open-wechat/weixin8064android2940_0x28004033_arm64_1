package qe2;

import android.view.View;
import java.util.ArrayList;
import wq4.ur1;

/* loaded from: classes.dex */
public final class c1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f336102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur1 f336103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f336104f;

    public c1(j1 j1Var, ur1 ur1Var, int i16) {
        this.f336102d = j1Var;
        this.f336103e = ur1Var;
        this.f336104f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.q qVar = this.f336102d.f336195g;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            qVar.invoke(this.f336103e, view, Integer.valueOf(this.f336104f));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryPanelListAdapter$onBindViewHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
