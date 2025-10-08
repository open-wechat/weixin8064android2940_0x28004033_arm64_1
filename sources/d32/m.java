package d32;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import j42.a1;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m extends t2 {

    /* renamed from: d */
    public final /* synthetic */ k f207769d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f207770e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f207771f;

    public m(k kVar, di5.p pVar, di5.a aVar) {
        this.f207769d = kVar;
        this.f207770e = pVar;
        this.f207771f = aVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$3$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$3$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$3$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int iIntValue = ((Number) a1.r(recyclerView, false).f319908e).intValue();
        if (iIntValue >= this.f207769d.f207761w) {
            this.f207770e.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue + 1));
        } else {
            this.f207771f.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment$initOnCreate$3$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
