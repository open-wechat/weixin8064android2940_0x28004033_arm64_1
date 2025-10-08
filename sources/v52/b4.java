package v52;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b4 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378421d;

    public b4(FinderLiveViewCallback finderLiveViewCallback) {
        this.f378421d = finderLiveViewCallback;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$2$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        StringBuilder sb6 = new StringBuilder("lxltest onScrollStateChanged:");
        sb6.append(i16);
        sb6.append("\uff0ccurPos=");
        FinderLiveViewCallback finderLiveViewCallback = this.f378421d;
        sb6.append(finderLiveViewCallback.f105655t.f378680f);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", sb6.toString(), null);
        if (finderLiveViewCallback.L && i16 == 0) {
            finderLiveViewCallback.L = false;
            FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
            if (finderLiveLayoutManager != null) {
                FinderLiveLayoutManager.Y(finderLiveLayoutManager, true, false, null, 6, null);
            }
        }
        d05.u uVar = d05.u.f207372a;
        Context context = finderLiveViewCallback.f105643e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (((bd2.v) uVar.b(context).a(bd2.v.class)).f14521e) {
            if (i16 == 0) {
                Context context2 = finderLiveViewCallback.f105643e.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                bd2.q qVar = ((bd2.v) uVar.b(context2).a(bd2.v.class)).f14522f;
                if (qVar != null) {
                    qVar.g(0);
                }
            } else {
                Context context3 = finderLiveViewCallback.f105643e.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                bd2.q qVar2 = ((bd2.v) uVar.b(context3).a(bd2.v.class)).f14522f;
                if (qVar2 != null) {
                    qVar2.g(8);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$2$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$2$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$2$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
