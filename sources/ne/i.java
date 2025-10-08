package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.skyline.IBootstrapDoneCallback;

/* loaded from: classes8.dex */
public final class i implements IBootstrapDoneCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310585a;

    public i(AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl) {
        this.f310585a = appServiceSkylineExtensionImpl;
    }

    @Override // com.tencent.skyline.IBootstrapDoneCallback
    public void onDone() {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310585a;
        synchronized (appServiceSkylineExtensionImpl) {
            while (!appServiceSkylineExtensionImpl.f29220b.isEmpty()) {
                Runnable runnable = (Runnable) appServiceSkylineExtensionImpl.f29220b.pollFirst();
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }
}
