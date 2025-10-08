package x61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public class s implements v {

    /* renamed from: a, reason: collision with root package name */
    public final Future f420968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f420969b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f420970c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f420971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f420972e;

    public s(z zVar, Map map, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f420972e = zVar;
        this.f420969b = map;
        this.f420970c = lVar;
        this.f420971d = i16;
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: x61.s$$a
            @Override // java.lang.Runnable
            public final void run() {
                s sVar = this.f420973d;
                sVar.getClass();
                m2.j("MicroMsg.JsApiGetNetworkType", "getMobileSignalStrength, timeout", null);
                sVar.b(Integer.MAX_VALUE);
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f420968a = t0Var.z(runnable, 3000L, false);
    }

    @Override // x61.v
    public void a(int i16) {
        Future future = this.f420968a;
        if (future.isDone()) {
            m2.s("MicroMsg.JsApiGetNetworkType", "onGetSignalStrength, dbm: %d, fallbackFuture done too early", Integer.valueOf(i16));
        } else {
            future.cancel(false);
            b(i16);
        }
    }

    public final void b(int i16) {
        m2.j("MicroMsg.JsApiGetNetworkType", "onGetSignalStrengthInternal, dbm: " + i16, null);
        Map map = this.f420969b;
        if (Integer.MAX_VALUE != i16) {
            map.put("signalStrength", Integer.valueOf(i16));
        }
        this.f420970c.a(this.f420971d, this.f420972e.r("ok", map));
    }
}
