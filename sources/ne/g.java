package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310576d;

    public g(AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl) {
        this.f310576d = appServiceSkylineExtensionImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppServiceSkylineExtensionImpl.a(this.f310576d, true);
    }
}
