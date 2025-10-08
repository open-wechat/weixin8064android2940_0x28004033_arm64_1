package ia1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class i1 implements NsdManager.DiscoveryListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f268756a;

    public i1(o1 o1Var, m1 m1Var) {
        this.f268756a = m1Var;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStarted(String str) {
        u51.y yVar = (u51.y) this.f268756a;
        yVar.f370052a.a(yVar.f370053b.get(), yVar.f370055d.o("ok"));
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onDiscoveryStarted", null);
        m2.j("MicroMsg.LocalServiceMgr", "onDiscoveryStarted " + str, null);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStopped(String str) {
        u51.y yVar = (u51.y) this.f268756a;
        yVar.getClass();
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onDiscoveryStopped", null);
        int i16 = yVar.f370054c.get();
        String strO = yVar.f370055d.o("ok");
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = yVar.f370052a;
        lVar.a(i16, strO);
        synchronized (u51.a.class) {
            u51.a.u(lVar, null, "stopScan", 0);
        }
        m2.j("MicroMsg.LocalServiceMgr", "onDiscoveryStopped " + str, null);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        n1 n1Var = new n1(nsdServiceInfo);
        u51.y yVar = (u51.y) this.f268756a;
        yVar.getClass();
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onServiceFound", null);
        o1 o1Var = o1.INSTANCE;
        u51.x xVar = new u51.x(yVar);
        o1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new k1(o1Var, n1Var, xVar), "LocalServiceMgr#resolveService");
        m2.j("MicroMsg.LocalServiceMgr", "onServicesFound " + nsdServiceInfo.getServiceType(), null);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        n1 n1Var = new n1(nsdServiceInfo);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = ((u51.y) this.f268756a).f370052a;
        synchronized (u51.a.class) {
            u51.a.u(lVar, n1Var, "lost", 0);
        }
        m2.j("MicroMsg.LocalServiceMgr", "onServiceLost " + nsdServiceInfo.getServiceType(), null);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStartDiscoveryFailed(String str, int i16) {
        u51.y yVar = (u51.y) this.f268756a;
        yVar.f370052a.a(yVar.f370053b.get(), yVar.f370055d.o("fail"));
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onStartDiscoveryFailed", null);
        m2.j("MicroMsg.LocalServiceMgr", "onStartDiscoveryFailed " + str, null);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStopDiscoveryFailed(String str, int i16) {
        u51.y yVar = (u51.y) this.f268756a;
        yVar.f370052a.a(yVar.f370054c.get(), yVar.f370055d.o("fail"));
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onStopDiscoveryFailed", null);
        m2.j("MicroMsg.LocalServiceMgr", "onStopDiscoveryFailed " + str, null);
    }
}
