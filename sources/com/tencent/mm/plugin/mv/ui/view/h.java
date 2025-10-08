package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class h extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ i f143031d;

    public h(i iVar) {
        this.f143031d = iVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/CenterPagerSnapHelper$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        StringBuilder sb6 = new StringBuilder("onScrollStateChanged:");
        sb6.append(i16);
        sb6.append(", snapPosition:");
        i iVar = this.f143031d;
        sb6.append(iVar.f143051m);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CenterPagerSnapHelper", sb6.toString(), null);
        if (i16 == 0) {
            iVar.f143048j = false;
            iVar.n();
        }
        if (i16 == 1) {
            iVar.f143048j = true;
            c cVar = iVar.f143054p;
            if (cVar != null) {
                int i17 = iVar.f143051m;
                MusicMvMainUIC musicMvMainUIC = ((com.tencent.mm.plugin.mv.ui.uic.m2) cVar).f142475a;
                String str = musicMvMainUIC.f142159d;
                StringBuilder sb7 = new StringBuilder("onPageStartChange:");
                sb7.append(i17);
                sb7.append(", dataList.size:");
                ArrayList arrayList2 = musicMvMainUIC.f142162g;
                sb7.append(arrayList2.size());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                if (i17 < arrayList2.size() && i17 >= 0) {
                    if (arrayList2.size() > 1) {
                        musicMvMainUIC.L3(i17);
                    }
                    musicMvMainUIC.f142175w = true;
                    d74.c cVar2 = musicMvMainUIC.f142168p;
                    if (cVar2 != null) {
                        com.tencent.mm.plugin.mv.ui.uic.l2 l2Var = new com.tencent.mm.plugin.mv.ui.uic.l2(musicMvMainUIC, i17);
                        u64.r rVar = ((MultiMediaEffectVideoLayout) cVar2).f164571f;
                        rVar.getClass();
                        rVar.f370353h.h(new u64.i(l2Var));
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/CenterPagerSnapHelper$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/CenterPagerSnapHelper$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/CenterPagerSnapHelper$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
