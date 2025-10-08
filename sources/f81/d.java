package f81;

import android.content.Context;
import android.net.ConnectivityManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f227184a;

    /* renamed from: b, reason: collision with root package name */
    public static b f227185b;

    public static void a(c cVar) {
        m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "addListener", null);
        b bVar = f227185b;
        if (bVar != null) {
            ((CopyOnWriteArrayList) bVar.f227183b).add(cVar);
        } else {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "addListener, receiver is null", null);
        }
    }

    public static void b(Context context) {
        m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "disable", null);
        if (!f227184a) {
            m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "disable, not enable", null);
            return;
        }
        Context contextA = com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(context);
        f227184a = false;
        b bVar = f227185b;
        if (bVar == null) {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "enable, receiver is null", null);
            return;
        }
        bVar.getClass();
        try {
            contextA.unregisterReceiver(bVar);
        } catch (IllegalArgumentException unused) {
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) contextA.getSystemService("connectivity");
        if (connectivityManager == null) {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "disable, connectivityManager is null", null);
        } else {
            try {
                connectivityManager.unregisterNetworkCallback(bVar.f227182a);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrand.ConnectWifiEvents", e16, "unregisterNetworkCallback failure", new Object[0]);
            }
        }
        f227185b = null;
    }

    public static void c(c cVar) {
        m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "removeListener", null);
        b bVar = f227185b;
        if (bVar != null) {
            ((CopyOnWriteArrayList) bVar.f227183b).remove(cVar);
        } else {
            m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "removeListener, receiver is null", null);
        }
    }
}
