package kg3;

import android.view.View;
import java.util.ArrayList;
import wq4.h5;

/* loaded from: classes8.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f289209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f289210e;

    public d(h5 h5Var, e eVar) {
        this.f289209d = h5Var;
        this.f289210e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/ExpandViewHolder$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f289209d.f400534i.f397929d.f395311i = true;
        this.f289210e.f289222d.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ExpandViewHolder$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
