package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f215846d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215847e;

    public b1(c1 c1Var, rs.b bVar) {
        this.f215846d = c1Var;
        this.f215847e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailTingListItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215846d.o(view, this.f215847e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailTingListItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
