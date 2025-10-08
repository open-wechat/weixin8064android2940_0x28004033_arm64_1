package uc1;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoadMoreRecyclerView f372050d;

    public f(LoadMoreRecyclerView loadMoreRecyclerView) {
        this.f372050d = loadMoreRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoadMoreRecyclerView loadMoreRecyclerView = this.f372050d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(loadMoreRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/AppBrandPrivacyUseRecordPage$initContentArea$onFirstTimesFetched$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        loadMoreRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(loadMoreRecyclerView, "com/tencent/mm/plugin/appbrand/ui/privacy/use_record/AppBrandPrivacyUseRecordPage$initContentArea$onFirstTimesFetched$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        this.f372050d.k1(true);
    }
}
