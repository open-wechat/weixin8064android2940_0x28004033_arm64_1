package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u6 f318519d;

    /* renamed from: e */
    public final /* synthetic */ rc2.n2 f318520e;

    public r6(u6 u6Var, rc2.n2 n2Var) {
        this.f318519d = u6Var;
        this.f318520e = n2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f318519d.f318616d.invoke(this.f318520e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLivePromoteSubListAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
