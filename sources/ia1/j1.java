package ia1;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes14.dex */
public class j1 implements NsdManager.ResolveListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f268763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f268764b;

    public j1(k1 k1Var, CountDownLatch countDownLatch) {
        this.f268764b = k1Var;
        this.f268763a = countDownLatch;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i16) {
        l1 l1Var = this.f268764b.f268774e;
        n1 n1Var = new n1(nsdServiceInfo);
        u51.x xVar = (u51.x) l1Var;
        xVar.getClass();
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onResolveFailed", null);
        u51.a.u(xVar.f370051a.f370052a, n1Var, "resolveFail", i16);
        this.f268763a.countDown();
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        l1 l1Var = this.f268764b.f268774e;
        n1 n1Var = new n1(nsdServiceInfo);
        u51.x xVar = (u51.x) l1Var;
        xVar.getClass();
        m2.j("MicroMsg.JsApiOperateLocalServicesScan", "onServiceResolved", null);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = xVar.f370051a.f370052a;
        synchronized (u51.a.class) {
            u51.a.u(lVar, n1Var, "found", 0);
        }
        this.f268763a.countDown();
    }
}
