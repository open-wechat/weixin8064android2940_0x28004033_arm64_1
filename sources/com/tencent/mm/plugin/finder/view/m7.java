package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class m7 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderContactSortView f124610d;

    public m7(FinderContactSortView finderContactSortView) {
        this.f124610d = finderContactSortView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderContactSortView$init$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (j16 >= 0) {
            FinderContactSortView finderContactSortView = this.f124610d;
            if (j16 < finderContactSortView.getDatas().size()) {
                Intent intent = new Intent();
                Object obj = finderContactSortView.getDatas().get((int) j16).f387048b;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.api.LocalFinderContact");
                intent.putExtra("finder_username", ((b32.s1) obj).O0());
                fz fzVar = jz.f126821y1;
                Context context = finderContactSortView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                fzVar.c(context, intent);
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                Context context2 = finderContactSortView.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                j0Var.pe(context2, intent);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderContactSortView$init$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
