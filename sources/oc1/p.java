package oc1;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionVerticalSortList;

/* loaded from: classes8.dex */
public final class p implements q55.o {

    /* renamed from: a */
    public final /* synthetic */ AppBrandCollectionVerticalSortList f317817a;

    public p(AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList) {
        this.f317817a = appBrandCollectionVerticalSortList;
    }

    @Override // q55.o
    public final void a(int i16, int i17) {
        x xVar;
        AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList = this.f317817a;
        x xVar2 = appBrandCollectionVerticalSortList.f84417i;
        if (xVar2 != null) {
            LocalUsageInfo localUsageInfo = (LocalUsageInfo) xVar2.getItem(i16);
            xVar2.remove(localUsageInfo);
            if (localUsageInfo == null || (xVar = appBrandCollectionVerticalSortList.f84417i) == null) {
                return;
            }
            xVar.insert(localUsageInfo, i17);
        }
    }
}
