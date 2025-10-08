package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f392833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f392835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f392836g;

    public c3(b4 b4Var, qd2.m0 m0Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f392833d = b4Var;
        this.f392834e = m0Var;
        this.f392835f = eVar;
        this.f392836g = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4.j(this.f392833d, this.f392834e, this.f392835f, this.f392836g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder$setUpCartBtn$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
