package pi2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mi2.m f327488d;

    public i0(mi2.m mVar) {
        this.f327488d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/SpuCollapseConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327488d.f305499e.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/SpuCollapseConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
