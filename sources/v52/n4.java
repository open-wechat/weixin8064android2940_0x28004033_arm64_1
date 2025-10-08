package v52;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class n4 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378593e;

    public n4(FinderLiveViewCallback finderLiveViewCallback, boolean z16) {
        this.f378592d = finderLiveViewCallback;
        this.f378593e = z16;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$tryShowScrollGuide$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 1) {
            FinderLiveViewCallback finderLiveViewCallback = this.f378592d;
            finderLiveViewCallback.o();
            recyclerView.U0(this);
            int i17 = FinderLiveViewCallback.N;
            boolean z16 = this.f378593e;
            if (i17 != 0) {
                if (z16) {
                    int i18 = finderLiveViewCallback.f105655t.f378680f;
                    if (i18 != 0) {
                        finderLiveViewCallback.p(i18 - 1);
                    }
                } else {
                    finderLiveViewCallback.p(finderLiveViewCallback.f105655t.f378680f + 1);
                }
            }
            finderLiveViewCallback.t(z16);
            finderLiveViewCallback.s(!z16, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$tryShowScrollGuide$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$tryShowScrollGuide$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$tryShowScrollGuide$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
