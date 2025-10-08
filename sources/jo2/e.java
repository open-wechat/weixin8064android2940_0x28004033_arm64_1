package jo2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdStackLayoutManager f281625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f281626e;

    public e(AdStackLayoutManager adStackLayoutManager, RecyclerView recyclerView) {
        this.f281625d = adStackLayoutManager;
        this.f281626e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        AdStackLayoutManager adStackLayoutManager = this.f281625d;
        adStackLayoutManager.getClass();
        if (i16 != 0) {
            if (i16 == 1) {
                adStackLayoutManager.f124626p = false;
                adStackLayoutManager.f124627q = true;
            }
        } else if (adStackLayoutManager.f124626p) {
            adStackLayoutManager.f124626p = false;
        } else {
            adStackLayoutManager.f124626p = true;
            AdStackLayoutManager.m(adStackLayoutManager, this.f281626e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
