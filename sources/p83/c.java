package p83;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import m83.b1;
import m83.z0;

/* loaded from: classes13.dex */
public abstract class c extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f325791d;

    public c(LinearLayoutManager linearLayoutManager) {
        this.f325791d = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = this.f325791d;
        o.d(linearLayoutManager);
        int childCount = linearLayoutManager.getChildCount();
        o.d(linearLayoutManager);
        int itemCount = linearLayoutManager.getItemCount();
        o.d(linearLayoutManager);
        int iW = linearLayoutManager.w();
        b1 b1Var = ((z0) this).f303563e;
        if (!b1Var.f303392p && !b1Var.f303393q && childCount + iW >= itemCount && iW >= 0) {
            b1Var.f303392p = true;
            b1Var.f303394r++;
            b1Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/recyclerview/ScreenProjectThumbScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
