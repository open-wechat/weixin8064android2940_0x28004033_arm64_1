package tn2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f366012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f366013e;

    public k(n nVar, di5.a aVar) {
        this.f366012d = nVar;
        this.f366013e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$showLastViewedAnchor$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f366012d;
        if (nVar.E) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$showLastViewedAnchor$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f366013e.invoke();
        nVar.E = true;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/builder/FinderTimelineDrawerBuilder$showLastViewedAnchor$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
