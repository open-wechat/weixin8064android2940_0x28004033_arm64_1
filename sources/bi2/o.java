package bi2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f16326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16328f;

    public o(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        this.f16326d = layoutManager;
        this.f16327e = i16;
        this.f16328f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f16326d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f16328f));
        arrayList.add(Integer.valueOf(this.f16327e));
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/fragment/LiveThemeFragmentViewCallback$loadCacheData$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/ui/special/fragment/LiveThemeFragmentViewCallback$loadCacheData$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
