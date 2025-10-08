package a72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f1473d;

    public b(di5.a aVar) {
        this.f1473d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/util/FinderLiveAnchorMilestoneUIUtil$insertMilestoneCards$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f1473d;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/util/FinderLiveAnchorMilestoneUIUtil$insertMilestoneCards$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
