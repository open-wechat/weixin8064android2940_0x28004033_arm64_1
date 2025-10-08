package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;

/* loaded from: classes8.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f317807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f317808f;

    public i(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList, boolean z16, di5.a aVar) {
        this.f317806d = appBrandCollectionDisplayVerticalList;
        this.f317807e = z16;
        this.f317808f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = AppBrandCollectionDisplayVerticalList.f84404t;
        AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317806d;
        appBrandCollectionDisplayVerticalList.S(new h(appBrandCollectionDisplayVerticalList.V(), appBrandCollectionDisplayVerticalList, this.f317807e, this.f317808f));
    }
}
