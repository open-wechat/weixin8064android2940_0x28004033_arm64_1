package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f215862d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215863e;

    public g0(h0 h0Var, rs.b bVar) {
        this.f215862d = h0Var;
        this.f215863e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailNoteItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215862d.o(view, this.f215863e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailNoteItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
