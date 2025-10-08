package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class z8 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ r9 f95972d;

    public z8(r9 r9Var) {
        this.f95972d = r9Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initOnItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (view.getTag() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initOnItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavBaseListItem.FavBaseHolder");
        w02.g gVar = (w02.g) tag;
        r9 r9Var = this.f95972d;
        if (!r9Var.f95732w) {
            com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            cVar.onItemClick(adapterView, view, i16, j16);
            if (gVar.f388165a != null) {
                ((rd5.t0) rd5.t0.f344539d).p(new y8(gVar, this.f95972d, i16));
            }
        } else {
            if (gVar.f388165a == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initOnItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            vz1.x3 x3Var = (vz1.x3) bv4.n0.c(vz1.x3.class);
            Activity context = this.f95972d.getContext();
            r9 r9Var2 = this.f95972d;
            ((b12.z) x3Var).aa(context, r9Var2.f95730u, gVar.f388165a, R.string.ya, false, new x8(r9Var2, gVar));
        }
        if (qo4.v.a(this.f95972d.f95735z)) {
            com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f95972d.f95722m;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            cVar2.c();
            com.tencent.mm.plugin.fav.ui.adapter.c cVar3 = this.f95972d.f95722m;
            if (cVar3 == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            cVar3.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC$initOnItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
