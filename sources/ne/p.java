package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310626e;

    public p(AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        this.f310625d = appServiceSkylineExtensionImpl;
        this.f310626e = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f310625d.d(this.f310626e, true);
    }
}
