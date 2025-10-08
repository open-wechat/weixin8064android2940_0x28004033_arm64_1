package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f215852d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215853e;

    public d1(e1 e1Var, rs.b bVar) {
        this.f215852d = e1Var;
        this.f215853e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailTingMusicItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215852d.q(view, this.f215853e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailTingMusicItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
