package ck1;

import com.tencent.mm.plugin.brandservice.ui.SearchOrRecommendBizUI;

/* loaded from: classes12.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchOrRecommendBizUI f24475e;

    public g2(SearchOrRecommendBizUI searchOrRecommendBizUI, String str) {
        this.f24475e = searchOrRecommendBizUI;
        this.f24474d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SearchOrRecommendBizUI searchOrRecommendBizUI = this.f24475e;
        searchOrRecommendBizUI.f88609g.setSearchContent(this.f24474d);
        searchOrRecommendBizUI.f88609g.f196903g.performClick();
    }
}
