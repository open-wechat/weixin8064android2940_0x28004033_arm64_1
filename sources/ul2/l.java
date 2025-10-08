package ul2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f373995d;

    public l(n nVar) {
        this.f373995d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n.a(this.f373995d, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$9$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
