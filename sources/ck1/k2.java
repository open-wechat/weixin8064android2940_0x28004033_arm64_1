package ck1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.ui.BizSearchResultItemContainer;
import com.tencent.mm.plugin.brandservice.ui.SearchOrRecommendBizUI;

/* loaded from: classes12.dex */
public class k2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchOrRecommendBizUI f24500d;

    public k2(SearchOrRecommendBizUI searchOrRecommendBizUI) {
        this.f24500d = searchOrRecommendBizUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        BizSearchResultItemContainer bizSearchResultItemContainer = this.f24500d.f88610h;
        bizSearchResultItemContainer.getClass();
        rg0.j1.d().d(bizSearchResultItemContainer.f88551i);
        bizSearchResultItemContainer.f88549g.f24536e = false;
    }
}
