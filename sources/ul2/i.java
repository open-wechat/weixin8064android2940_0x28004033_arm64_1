package ul2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f373992d;

    public i(n nVar) {
        this.f373992d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f373992d;
        n.b(nVar);
        nVar.c();
        di5.a aVar = nVar.f374008l;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
