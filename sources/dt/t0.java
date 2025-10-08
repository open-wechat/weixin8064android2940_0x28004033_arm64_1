package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f215911d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215912e;

    public t0(u0 u0Var, rs.b bVar) {
        this.f215911d = u0Var;
        this.f215912e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailRecordItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215911d.o(view, this.f215912e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailRecordItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
