package hg3;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import java.util.List;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileDataFetcher f261490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f261491e;

    public n(BizProfileDataFetcher bizProfileDataFetcher, List list) {
        this.f261490d = bizProfileDataFetcher;
        this.f261491e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f261490d.f145199q.setValue(new g(this.f261491e));
    }
}
