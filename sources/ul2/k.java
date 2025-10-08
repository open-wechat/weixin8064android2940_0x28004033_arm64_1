package ul2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f373994d;

    public k(n nVar) {
        this.f373994d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n.a(this.f373994d, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
