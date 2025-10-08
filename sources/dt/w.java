package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f215917d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215918e;

    public w(x xVar, rs.b bVar) {
        this.f215917d = xVar;
        this.f215918e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderNameCardItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215917d.o(view, this.f215918e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderNameCardItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
