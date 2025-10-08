package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l1 f215879d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215880e;

    public k1(l1 l1Var, rs.b bVar) {
        this.f215879d = l1Var;
        this.f215880e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailVideoItemConvert$onBindContainerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215879d.o(view, this.f215880e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailVideoItemConvert$onBindContainerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
