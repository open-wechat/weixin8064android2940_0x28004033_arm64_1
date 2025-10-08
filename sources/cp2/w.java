package cp2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f205198d;

    public w(y yVar) {
        this.f205198d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubbleViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f205198d.f205203i;
        if (aVar != null) {
            ((u) aVar).f();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubbleViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
