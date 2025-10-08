package fa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f227618d;

    public j(l lVar) {
        this.f227618d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicFooterConvert$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da2.a aVar = this.f227618d.f227620e;
        if (aVar != null) {
            aVar.f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicFooterConvert$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
