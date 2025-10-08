package oc1;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionVerticalSortList;

/* loaded from: classes8.dex */
public final class q implements q55.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionVerticalSortList f317818a;

    public q(AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList) {
        this.f317818a = appBrandCollectionVerticalSortList;
    }

    @Override // q55.s
    public final void remove(int i16) {
        x xVar = this.f317818a.f84417i;
        if (xVar != null) {
            xVar.remove((LocalUsageInfo) xVar.getItem(i16));
        }
    }
}
