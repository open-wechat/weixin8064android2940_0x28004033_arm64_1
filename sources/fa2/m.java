package fa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f227621d;

    public m(n nVar) {
        this.f227621d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicHeaderConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da2.a aVar = this.f227621d.f227622e;
        if (aVar != null) {
            aVar.g();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicHeaderConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
