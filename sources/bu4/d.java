package bu4;

import android.os.Build;
import cu4.f;
import cu4.g;
import cu4.h;
import cu4.k;
import cu4.l;
import cu4.m;
import cu4.n;
import cu4.o;
import cu4.p;
import cu4.q;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f18160a;

    static {
        cu4.d dVar = new cu4.d();
        cu4.e eVar = new cu4.e();
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        n nVar = new n();
        o oVar = new o();
        m mVar = new m();
        l lVar = new l();
        q qVar = new q();
        cu4.a aVar = new cu4.a();
        p pVar = new p();
        k kVar = new k();
        HashMap map = new HashMap();
        map.put("getConnectionInfo", dVar);
        map.put("getInstalledPackages", hVar);
        map.put("getDeviceId", eVar);
        map.put("getSubscriberId", nVar);
        map.put("getDeviceIdWithFeature", fVar);
        map.put("getImeiForSlot", gVar);
        map.put("getSubscriberIdForSubscriber", oVar);
        map.put("getSerialForPackage", mVar);
        map.put("getSerial", lVar);
        map.put("queryIntentActivities", qVar);
        map.put("addPrimaryClipChangedListener", aVar);
        map.put("listenForSubscriber", pVar);
        if (Build.VERSION.SDK_INT >= 29) {
            map.put("getScanResults", kVar);
        }
        f18160a = map;
    }
}
