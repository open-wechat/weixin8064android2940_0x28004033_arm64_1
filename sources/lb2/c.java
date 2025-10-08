package lb2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f297350d;

    public c(d dVar) {
        this.f297350d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/micintercom/widget/LiveMicBottomGuideSheet$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f297350d;
        dVar.a();
        dVar.f297351h.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/micintercom/widget/LiveMicBottomGuideSheet$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
