package g81;

import android.net.wifi.WifiConfiguration;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class d implements InvocationHandler {

    /* renamed from: a */
    public final WifiConfiguration f236687a;

    public d(e eVar, WifiConfiguration wifiConfiguration) {
        this.f236687a = wifiConfiguration;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if (method.getName().compareTo("onSuccess") == 0) {
            m2.j("MicroMsg.WiFiConnector", "connectWifi use ActionListener success", null);
            return null;
        }
        if (method.getName().compareTo("onFailure") == 0) {
            m2.s("MicroMsg.WiFiConnector", "connectWifi use ActionListener fail, fallback to enableNetwork", null);
            try {
                s.f236747a.enableNetwork(this.f236687a.networkId, true);
            } catch (Throwable th6) {
                m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "enableNetwork", new Object[0]);
            }
        }
        return null;
    }
}
