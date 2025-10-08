package oi2;

import android.view.View;
import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes10.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f319962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f319963e;

    public d(int i16, i iVar) {
        this.f319962d = i16;
        this.f319963e = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = g.f319966a;
        g.f319967b.getList(0).remove(this.f319962d);
        gVar.a();
        ((t0) t0.f344539d).g(f.f319965d);
        this.f319963e.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/search/FinderOrderSearchHistoryLogic$HistoryAdapter$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
