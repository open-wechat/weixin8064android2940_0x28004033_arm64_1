package bg2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f15496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15498f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f15499g;

    public d0(RecyclerView.LayoutManager layoutManager, int i16, int i17, v0 v0Var) {
        this.f15496d = layoutManager;
        this.f15497e = i16;
        this.f15498f = i17;
        this.f15499g = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f15496d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f15498f));
        arrayList.add(Integer.valueOf(this.f15497e));
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/live/NearbyLivePresenter$createFeedLoader$3$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        this.f15499g.e(false, "IInitDone");
    }
}
