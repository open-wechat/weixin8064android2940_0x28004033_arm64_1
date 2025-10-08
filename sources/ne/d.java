package ne;

import android.os.Process;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.IWindowReadyCallback;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class d implements IWindowReadyCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f310534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310535b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310536c;

    public d(int i16, AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        this.f310534a = i16;
        this.f310535b = appServiceSkylineExtensionImpl;
        this.f310536c = xVar;
    }

    @Override // com.tencent.skyline.IWindowReadyCallback
    public void onWindowReady(int i16) {
        Object objRemove;
        m2.j("AppServiceSkylineExtensionImpl", this.f310534a + " onWindowReady id:" + i16, null);
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310535b;
        synchronized (appServiceSkylineExtensionImpl.f29232n) {
            appServiceSkylineExtensionImpl.f29231m.add(Integer.valueOf(i16));
        }
        ke.d1 d1Var = ke.d1.f288582a;
        Long l16 = (Long) ke.d1.f288584c.get(Integer.valueOf(i16));
        if (l16 == null) {
            l16 = 0L;
        }
        Object obj = ke.d1.f288583b.get(Long.valueOf(l16.longValue()));
        if (obj == null) {
            m2.e("SkylineManager", "notifyFlutterReady id:" + i16 + " fail", null);
        } else {
            ke.b1 b1Var = (ke.b1) obj;
            if (b1Var.f288567e == i16) {
                ke.c1 c1Var = b1Var.f288564b;
                c1Var.getClass();
                c1Var.f288575b = System.currentTimeMillis();
            } else {
                ke.c1 c1Var2 = (ke.c1) b1Var.f288565c.get(Integer.valueOf(i16));
                if (c1Var2 != null) {
                    c1Var2.f288575b = System.currentTimeMillis();
                }
            }
            synchronized (d1Var) {
                ((ke.b1) obj).f288569g.add(Integer.valueOf(i16));
            }
            m2.j("SkylineManager", "Thread.currentThread().priority:" + Thread.currentThread().getPriority() + " Process.priority:" + Process.getThreadPriority(Process.myTid()), null);
            StringBuilder sb6 = new StringBuilder("notifyFlutterReady id:");
            sb6.append(i16);
            sb6.append(" size:");
            HashMap map = ke.d1.f288585d;
            sb6.append(map.size());
            m2.j("SkylineManager", sb6.toString(), null);
            synchronized (d1Var) {
                objRemove = map.remove(Integer.valueOf(i16));
            }
            di5.l lVar = (di5.l) objRemove;
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        }
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl2 = this.f310535b;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f310536c;
        appServiceSkylineExtensionImpl2.d(xVar, false);
        appServiceSkylineExtensionImpl2.e(new o(xVar, i16));
    }
}
