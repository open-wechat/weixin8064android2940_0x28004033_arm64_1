package ne;

import gl.d4;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f310621e;

    public o(com.tencent.luggage.sdk.jsapi.component.service.x xVar, int i16) {
        this.f310620d = xVar;
        this.f310621e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        lf0.g gVar = new lf0.g();
        gVar.o(d4.COL_ID, this.f310621e);
        this.f310620d.i0("onSkylineWindowReady", gVar.toString(), 0, 0);
    }
}
