package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f215909d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215910e;

    public t(u uVar, rs.b bVar) {
        this.f215909d = uVar;
        this.f215910e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderFeedItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215909d.o(view, this.f215910e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFinderFeedItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
