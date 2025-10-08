package oc1;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionVerticalSortList;

/* loaded from: classes8.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandCollectionVerticalSortList f317820d;

    public s(AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList) {
        this.f317820d = appBrandCollectionVerticalSortList;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        bv4.m mVarC = n0.c(com.tencent.mm.plugin.appbrand.appusage.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.appbrand.appusage.v) mVarC).requireAccountInitialized();
        com.tencent.mm.plugin.appbrand.appusage.v vVar = com.tencent.mm.plugin.appbrand.appusage.v.f72176e;
        kotlin.jvm.internal.o.d(vVar);
        AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList = this.f317820d;
        x xVar = appBrandCollectionVerticalSortList.f84417i;
        kotlin.jvm.internal.o.d(xVar);
        vVar.da(xVar.f317826d, new r(appBrandCollectionVerticalSortList), false);
        return true;
    }
}
