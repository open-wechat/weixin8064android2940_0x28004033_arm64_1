package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.IWindowDestroyCallback;
import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public final class f implements IWindowDestroyCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f310559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310560b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SkylineRuntime f310561c;

    public f(int i16, AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, SkylineRuntime skylineRuntime) {
        this.f310559a = i16;
        this.f310560b = appServiceSkylineExtensionImpl;
        this.f310561c = skylineRuntime;
    }

    @Override // com.tencent.skyline.IWindowDestroyCallback
    public void onWindowDestroy(int i16) {
        boolean zIsEmpty;
        m2.j("AppServiceSkylineExtensionImpl", this.f310559a + " onWindowDestroy id:" + i16, null);
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310560b;
        synchronized (appServiceSkylineExtensionImpl.f29232n) {
            appServiceSkylineExtensionImpl.f29231m.remove(Integer.valueOf(i16));
            zIsEmpty = appServiceSkylineExtensionImpl.f29231m.isEmpty();
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e(i16));
        if (zIsEmpty && this.f310560b.f29225g) {
            this.f310561c.clearWorkletJSBindings();
        }
    }
}
