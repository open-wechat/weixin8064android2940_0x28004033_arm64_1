package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f215889d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215890e;

    public n(p pVar, rs.b bVar) {
        this.f215889d = pVar;
        this.f215890e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailCardItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215889d.o(view, this.f215890e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailCardItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
