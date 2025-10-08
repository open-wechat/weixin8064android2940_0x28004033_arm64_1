package o35;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import g4.u1;
import java.util.ArrayList;
import vk5.d0;

/* loaded from: classes10.dex */
public final class n extends t2 {

    /* renamed from: d */
    public int f316400d;

    /* renamed from: e */
    public int f316401e;

    /* renamed from: f */
    public final /* synthetic */ o f316402f;

    public n(o oVar) {
        this.f316402f = oVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/recyclerview/DynamicViewCacheExtension$AsyncBindWorker$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/recyclerview/DynamicViewCacheExtension$AsyncBindWorker$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/recyclerview/DynamicViewCacheExtension$AsyncBindWorker$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f316400d += i17;
        if (this.f316401e == 0) {
            View view = (View) d0.k(d0.u(new u1(recyclerView), new m()));
            int height = view != null ? view.getHeight() : 0;
            if (20 >= height) {
                height = 20;
            }
            this.f316401e = height;
        }
        if (Math.abs(this.f316400d) >= this.f316401e) {
            o.b(this.f316402f, i17 > 0, "onScrolled", 0L, 4, null);
            this.f316400d = 0;
        }
        ie0.a.h(this, "com/tencent/mm/ui/recyclerview/DynamicViewCacheExtension$AsyncBindWorker$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
