package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class gt implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f111929d;

    /* renamed from: e */
    public final /* synthetic */ kt f111930e;

    public gt(RecyclerView recyclerView, kt ktVar) {
        this.f111929d = recyclerView;
        this.f111930e = ktVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveQcPollBottomSheetWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        androidx.recyclerview.widget.c2 adapter = this.f111929d.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.widget.FinderLiveQcPollBottomSheetWidget.RecyclerViewAdapter");
        ct ctVar = (ct) adapter;
        Set setV = ctVar.v();
        kotlin.jvm.internal.o.g(setV, "<this>");
        boolean z16 = !setV.isEmpty();
        kt ktVar = this.f111930e;
        if (z16) {
            Set setV2 = ctVar.v();
            List list = ktVar.H.f335125e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (setV2.contains(((qb2.y9) obj).f335162a)) {
                    arrayList2.add(obj);
                }
            }
            ktVar.f112354J.invoke(ktVar.H, arrayList2);
            ktVar.N = true;
        }
        d0.h(ktVar, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveQcPollBottomSheetWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
