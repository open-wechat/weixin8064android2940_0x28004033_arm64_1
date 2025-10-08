package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import ht4.o0;
import ht4.u0;

/* loaded from: classes8.dex */
public final class a implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317780d;

    public a(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317780d = appBrandCollectionDisplayVerticalList;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, u0 u0Var) {
        boolean z16 = kotlin.jvm.internal.o.b("batch", str) && 3 == u0Var.f264843b && (u0Var.f264845d instanceof Long);
        AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317780d;
        if (!z16) {
            AppBrandCollectionDisplayVerticalList.U(appBrandCollectionDisplayVerticalList);
        } else {
            int i16 = AppBrandCollectionDisplayVerticalList.f84404t;
            appBrandCollectionDisplayVerticalList.W(true, g.f317793d);
        }
    }
}
