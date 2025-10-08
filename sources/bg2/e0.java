package bg2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f15502d;

    /* renamed from: e */
    public final /* synthetic */ int f15503e;

    /* renamed from: f */
    public final /* synthetic */ RecyclerView f15504f;

    public e0(v0 v0Var, int i16, RecyclerView recyclerView) {
        this.f15502d = v0Var;
        this.f15503e = i16;
        this.f15504f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q1 q1Var = (q1) this.f15502d.x();
        c2 adapter = q1Var.j().getAdapter();
        z0 z0Var = adapter instanceof z0 ? (z0) adapter : null;
        int i16 = this.f15503e;
        if (z0Var != null) {
            z0Var.f15672e = i16;
        }
        c2 adapter2 = q1Var.j().getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        RecyclerView.LayoutManager layoutManager = this.f15504f.getLayoutManager();
        if (layoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(layoutManager, "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
    }
}
