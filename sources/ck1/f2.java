package ck1;

import com.tencent.mm.plugin.brandservice.ui.BizSearchResultItemContainer;
import com.tencent.mm.plugin.brandservice.ui.SearchOrRecommendBizUI;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class f2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchOrRecommendBizUI f24469d;

    public f2(SearchOrRecommendBizUI searchOrRecommendBizUI) {
        this.f24469d = searchOrRecommendBizUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.SearchOrRecommendBizUI", "NetScene is null.", null);
            return;
        }
        if (n1Var.getType() != 456) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.SearchOrRecommendBizUI", "The NetScene is not a RecommendGroupNetScene.", null);
            return;
        }
        rg0.j1.d().s(456, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandService.SearchOrRecommendBizUI", "errType(%d) , errCode(%d) , errMsg(%s)", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            LinkedList linkedListK = bk1.c0.K();
            BizSearchResultItemContainer bizSearchResultItemContainer = this.f24469d.f88610h;
            d2 d2Var = bizSearchResultItemContainer != null ? (d2) bizSearchResultItemContainer.getAdapter() : null;
            if (d2Var == null || linkedListK == null || linkedListK.size() <= 0) {
                return;
            }
            boolean z16 = d2Var.getCount() == 0;
            d2Var.f24449t = linkedListK;
            if (z16) {
                x3.h(new e2(this, d2Var));
            }
        }
    }
}
