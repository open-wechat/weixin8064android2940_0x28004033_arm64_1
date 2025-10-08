package du4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.matrix.lifecycle.owners.f0;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.util.HashMap;
import yt4.n1;

/* loaded from: classes8.dex */
public final class m implements n1 {

    /* renamed from: a */
    public final /* synthetic */ n1 f216179a;

    public m(n1 n1Var) {
        this.f216179a = n1Var;
    }

    @Override // yt4.n1
    public oh5.l a(Object obj, Method method, Object[] objArr) {
        Network activeNetwork;
        oh5.l lVarValue;
        String name;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            if (((method == null || (name = method.getName()) == null || !name.equals("getConnectionInfo")) ? false : true) && kotlin.jvm.internal.o.b(method.getReturnType(), WifiInfo.class)) {
                AppExplicitBackgroundOwner appExplicitBackgroundOwner = AppExplicitBackgroundOwner.INSTANCE;
                if (appExplicitBackgroundOwner.isBackground() && nl.l.a() && nl.o.h(false, 1, null)) {
                    HashMap map = new HashMap();
                    map.put("appExpFg", Boolean.FALSE);
                    OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = OverlayWindowLifecycleOwner.INSTANCE;
                    map.put("hasOverlayWindow", Boolean.valueOf(overlayWindowLifecycleOwner.hasOverlayWindow()));
                    map.put("hasVisibleWindow", Boolean.valueOf(overlayWindowLifecycleOwner.hasVisibleWindow()));
                    String str = f0.f34132a;
                    map.put("recentScene", f0.f34148q);
                    map.put("visibleScene", f0.f34153v);
                    zn.a.a(1, "errLocationAlert", new Throwable(), map, "getConnectionInfo");
                }
                if (i16 >= 31 && appExplicitBackgroundOwner.isBackground()) {
                    HashMap map2 = bu4.d.f18160a;
                    bu4.c cVar = (bu4.c) bu4.d.f18160a.get(method.getName());
                    if (cVar != null && (lVarValue = cVar.value()) != null && !((Boolean) lVarValue.f319907d).booleanValue()) {
                        Object obj2 = lVarValue.f319908e;
                        if (obj2 != null ? obj2 instanceof WifiInfo : true) {
                            return lVarValue;
                        }
                    }
                    Context context = a3.f181960a;
                    if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                        try {
                            Object systemService = context.getSystemService("connectivity");
                            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                                if ((networkCapabilities != null ? networkCapabilities.getTransportInfo() : null) instanceof WifiInfo) {
                                    m2.s("MicroMsg.HookWifiManagerProcessor", "[onServiceMethodIntercept] mapping method: WifiManager#getConnectionInfo >> NetworkCapabilities#getTransportInfo", null);
                                    Boolean bool = Boolean.FALSE;
                                    TransportInfo transportInfo = networkCapabilities.getTransportInfo();
                                    kotlin.jvm.internal.o.e(transportInfo, "null cannot be cast to non-null type android.net.wifi.WifiInfo");
                                    return new oh5.l(bool, (WifiInfo) transportInfo);
                                }
                            }
                        } catch (Throwable th6) {
                            m2.s("MicroMsg.HookWifiManagerProcessor", "getNetworkCapabilities failed: " + th6.getMessage(), null);
                        }
                    }
                }
            }
        }
        return this.f216179a.a(obj, method, objArr);
    }

    @Override // yt4.n1
    public void b(Method method, Object[] objArr) {
        this.f216179a.b(method, objArr);
    }

    @Override // yt4.n1
    public void c(Method method, Object obj) {
        this.f216179a.c(method, obj);
    }
}
