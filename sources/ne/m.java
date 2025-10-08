package ne;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310615d;

    public m(com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        this.f310615d = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f310615d;
        xVar.i0("onSkylineGlobalReady", "", xVar.hashCode(), 0);
    }
}
