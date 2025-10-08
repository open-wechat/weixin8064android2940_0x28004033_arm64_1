package jw1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements ie0.c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ie0.c
    public Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) throws PackageManager.NameNotFoundException, ClassNotFoundException {
        Context applicationContext = a3.f181960a.getApplicationContext();
        i iVar = j.f284419a;
        o.d(applicationContext);
        if (i.a(iVar, applicationContext)) {
            yh.a.c("wifi", str, str2, str3, str4, str5, obj, objArr);
        }
        o.e(obj, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) obj;
        if (str4 != null) {
            switch (str4.hashCode()) {
                case -2129330689:
                    if (str4.equals("startScan")) {
                        if (!i.a(iVar, applicationContext)) {
                            m2.e("MicroMsg.SensitiveApiCallPatch", "no permission granted call " + str4 + " from " + str + '#' + str2, null);
                            break;
                        } else {
                            return Boolean.valueOf(wifiManager.startScan());
                        }
                    }
                    break;
                case -1437827709:
                    if (str4.equals("getScanResults")) {
                        if (!i.a(iVar, applicationContext)) {
                            m2.e("MicroMsg.SensitiveApiCallPatch", "no permission granted call " + str4 + " from " + str + '#' + str2, null);
                            break;
                        } else {
                            return wifiManager.getScanResults();
                        }
                    }
                    break;
                case -703033767:
                    if (str4.equals("getConfiguredNetworks")) {
                        if (!i.a(iVar, applicationContext)) {
                            m2.e("MicroMsg.SensitiveApiCallPatch", "no permission granted call " + str4 + " from " + str + '#' + str2, null);
                            break;
                        } else {
                            return wifiManager.getConfiguredNetworks();
                        }
                    }
                    break;
                case 977831330:
                    if (str4.equals("getConnectionInfo")) {
                        if (!i.a(iVar, applicationContext)) {
                            m2.e("MicroMsg.SensitiveApiCallPatch", "no permission granted call " + str4 + " from " + str + '#' + str2, null);
                            break;
                        } else {
                            return wifiManager.getConnectionInfo();
                        }
                    }
                    break;
            }
        }
        return null;
    }
}
