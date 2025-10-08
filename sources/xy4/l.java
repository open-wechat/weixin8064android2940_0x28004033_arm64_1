package xy4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f428433d;

    public l(n nVar) {
        this.f428433d = nVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiNormalResultAdapter$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        n nVar = this.f428433d;
        nVar.f428437f.K0(view, iIntValue, nVar.f428436e.getItem(iIntValue));
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/search/multi/adapter/FTSMultiNormalResultAdapter$onCreateViewHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
