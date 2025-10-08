package ck1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.SearchOrRecommendBizUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.q7;

/* loaded from: classes12.dex */
public class j2 implements q7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchOrRecommendBizUI f24489a;

    public j2(SearchOrRecommendBizUI searchOrRecommendBizUI) {
        this.f24489a = searchOrRecommendBizUI;
    }

    public void a(String str) {
        boolean zK0 = x8.K0(str);
        SearchOrRecommendBizUI searchOrRecommendBizUI = this.f24489a;
        if (zK0) {
            tw4.e1.S(searchOrRecommendBizUI.getContext(), searchOrRecommendBizUI.getString(R.string.bkb));
        } else {
            searchOrRecommendBizUI.hideVKB();
            searchOrRecommendBizUI.f88610h.a(str, 0);
        }
    }
}
