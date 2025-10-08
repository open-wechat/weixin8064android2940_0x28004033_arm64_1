package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f215925d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215926e;

    public y(a0 a0Var, rs.b bVar) {
        this.f215925d = a0Var;
        this.f215926e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderProductItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215925d.getClass();
        kotlinx.coroutines.l.d(us4.m.a(view), null, null, new z(view, this.f215926e, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderProductItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
