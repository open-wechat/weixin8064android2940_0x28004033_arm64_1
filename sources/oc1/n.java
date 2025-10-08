package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317813d;

    public n(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317813d = appBrandCollectionDisplayVerticalList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.j activity = this.f317813d.getActivity();
        qc1.a aVar = activity instanceof qc1.a ? (qc1.a) activity : null;
        if (aVar != null) {
            aVar.D3(false);
        }
    }
}
