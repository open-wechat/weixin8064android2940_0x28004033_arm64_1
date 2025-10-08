package xj2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayViewCallback f424231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f424232e;

    public s1(FinderLiveReplayViewCallback finderLiveReplayViewCallback, int i16) {
        this.f424231d = finderLiveReplayViewCallback;
        this.f424232e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveRecyclerView finderLiveRecyclerView = this.f424231d.f117987h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f424232e));
        Collections.reverse(arrayList);
        ie0.a.d(finderLiveRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$onLoadMoreResult$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        finderLiveRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderLiveRecyclerView, "com/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback$onLoadMoreResult$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
