package d32;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f207752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f207753e;

    public d0(RecyclerView recyclerView, int i16) {
        this.f207752d = recyclerView;
        this.f207753e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f207752d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f207753e));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizTimelineContract$Presenter$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/biz/FinderBizTimelineContract$Presenter$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
