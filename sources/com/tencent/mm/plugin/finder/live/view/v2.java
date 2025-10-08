package com.tencent.mm.plugin.finder.live.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class v2 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ LinearLayoutManager f110323d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110324e;

    public v2(LinearLayoutManager linearLayoutManager, FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        this.f110323d = linearLayoutManager;
        this.f110324e = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        vi0.h hVarA;
        List list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0 || i16 == 1) {
            int iW = this.f110323d.w();
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110324e;
            vi0.i iVar = (vi0.i) ph5.n0.Y(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), iW + 2);
            if (iVar == null) {
                iVar = (vi0.i) ph5.n0.Y(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), iW + 1);
            }
            if (iVar == null) {
                iVar = (vi0.i) ph5.n0.Y(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), iW);
            }
            if (iVar != null) {
                vi0.j jVar = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109435v.f110043d;
                Object obj = null;
                String str = jVar != null ? jVar.f382037a : null;
                String str2 = iVar.f382009g;
                if (!kotlin.jvm.internal.o.b(str2, str)) {
                    vi0.d0 d0Var = vi0.d0.f381965a;
                    vi0.k kVar = vi0.d0.f381967c;
                    if (kVar != null && (hVarA = kVar.a(qb2.d.f334249a.c())) != null && (list = hVarA.f381995f) != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (kotlin.jvm.internal.o.b(((vi0.j) next).f382037a, str2)) {
                                obj = next;
                                break;
                            }
                        }
                        vi0.j jVar2 = (vi0.j) obj;
                        if (jVar2 != null) {
                            finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109435v.v(jVar2);
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
