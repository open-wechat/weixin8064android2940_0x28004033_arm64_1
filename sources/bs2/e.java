package bs2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.forcenotify.ui.view.StackLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e extends t2 {

    /* renamed from: d */
    public final /* synthetic */ StackLayoutManager f17730d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f17731e;

    public e(StackLayoutManager stackLayoutManager, RecyclerView recyclerView) {
        this.f17730d = stackLayoutManager;
        this.f17731e = recyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/view/StackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        StackLayoutManager stackLayoutManager = this.f17730d;
        if (i16 != 0) {
            if (i16 == 1) {
                stackLayoutManager.f129165n = false;
            }
        } else if (stackLayoutManager.f129165n) {
            stackLayoutManager.f129165n = false;
        } else {
            stackLayoutManager.f129165n = true;
            StackLayoutManager.m(stackLayoutManager, this.f17731e, b.f17726f);
        }
        if (i16 != 1) {
            stackLayoutManager.f129166o = false;
        } else if (!stackLayoutManager.f129166o) {
            stackLayoutManager.f129166o = true;
            stackLayoutManager.f129168q = (stackLayoutManager.f129164m / stackLayoutManager.getHeight()) * stackLayoutManager.getHeight();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/view/StackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/view/StackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/view/StackLayoutManager$onAttachedToWindow$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
