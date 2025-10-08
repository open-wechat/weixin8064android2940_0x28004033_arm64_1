package oi2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes10.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f319959d;

    public a(i iVar, j jVar) {
        this.f319959d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f319959d.f319974c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        g gVar = g.f319966a;
        g.f319967b.getList(0).clear();
        gVar.a();
        ((t0) t0.f344539d).g(f.f319965d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
