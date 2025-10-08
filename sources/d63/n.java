package d63;

import android.content.Context;
import android.os.Build;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import nt0.w9;
import rg0.j1;
import vn.w0;

@cv4.b
/* loaded from: classes8.dex */
public class n extends w implements c63.f {

    /* renamed from: o */
    public static e4 f208411o = null;

    /* renamed from: p */
    public static String f208412p = "";

    /* renamed from: q */
    public static String f208413q = "";

    /* renamed from: m */
    public final boolean f208420m;

    /* renamed from: d */
    public boolean f208414d = false;

    /* renamed from: e */
    public int f208415e = 0;

    /* renamed from: f */
    public int f208416f = 0;

    /* renamed from: g */
    public int f208417g = 0;

    /* renamed from: h */
    public long f208418h = 0;

    /* renamed from: i */
    public long f208419i = 60;

    /* renamed from: n */
    public final Map f208421n = new HashMap();

    public n() {
        boolean z16 = false;
        this.f208420m = false;
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29 || (i16 >= 28 && Build.VERSION.PREVIEW_SDK_INT != 0)) {
            z16 = true;
        }
        this.f208420m = z16;
    }

    public void Ba(int i16, c63.e eVar) {
        if (eVar == null) {
            return;
        }
        Map map = this.f208421n;
        if (((HashMap) map).containsKey(Integer.valueOf(i16))) {
            ((Set) ((HashMap) map).get(Integer.valueOf(i16))).remove(eVar);
        }
    }

    public void aa(int i16) {
        w9 w9Var;
        if (ya()) {
            if (this.f208418h != 0) {
                long jI1 = x8.i1();
                m2.j("MicroMsg.SimcardService", "CheckMobileSIMType scene[%d] cacheExpiredTime[%d] lastCheckMobileSIMTypeTime[%d] now[%d]", Integer.valueOf(i16), Long.valueOf(this.f208419i), Long.valueOf(this.f208418h), Long.valueOf(jI1));
                if (i16 != 2) {
                    long jB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("NetInfoCheckMobileSimTypeCacheTime", 28800);
                    long j16 = this.f208419i;
                    if (jB > j16) {
                        jB = j16;
                    }
                    if (jI1 - this.f208418h < jB) {
                        return;
                    }
                } else if (jI1 - this.f208418h < 60) {
                    return;
                }
            }
            this.f208418h = x8.i1();
            f208413q = sa();
            m2.j("MicroMsg.SimcardService", "CheckMobileSIMType start", null);
            if (this.f208420m) {
                String strN = w0.n();
                w9Var = new w9(i16, f208413q, null, null, w0.p(), strN == "" ? null : strN);
            } else {
                f208412p = w0.h();
                w9Var = new w9(i16, f208413q, w0.g(true), f208412p, null, null);
            }
            j1.d().g(w9Var);
        }
    }

    public int da(int i16) {
        if (!ya()) {
            return (w4.t(a3.f181960a) || !this.f208414d || (i16 & this.f208415e) == 0) ? 2 : 3;
        }
        aa(1);
        if (2 != this.f208417g && this.f208414d) {
            return (i16 & this.f208415e) == 0 ? 2 : 1;
        }
        return 0;
    }

    public int fa() {
        if (ya()) {
            return this.f208416f;
        }
        return 0;
    }

    public final void ga(int i16, int i17) {
        m2.j("MicroMsg.SimcardService", "NotifySimTypeChange flag[%d]", Integer.valueOf(i16));
        Map map = this.f208421n;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            int i18 = (((Integer) entry.getKey()).intValue() & i16) == 0 ? 2 : 1;
            Iterator it = ((Set) entry.getValue()).iterator();
            while (it.hasNext()) {
                ((c63.e) it.next()).a(i18, i17);
            }
        }
    }

    public void ma(int i16, c63.e eVar) {
        if (eVar == null) {
            return;
        }
        Map map = this.f208421n;
        if (!((HashMap) map).containsKey(Integer.valueOf(i16))) {
            ((HashMap) map).put(Integer.valueOf(i16), new HashSet());
        }
        ((Set) ((HashMap) map).get(Integer.valueOf(i16))).add(eVar);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        if (f208411o == null) {
            e4 e4Var = new e4(new m(this), true);
            f208411o = e4Var;
            e4Var.c(30000L, 30000L);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }

    public final String sa() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement != null) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (inetAddressNextElement != null && !inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            String name = networkInterfaceNextElement.getName();
                            if (name != null) {
                                String lowerCase = name.toLowerCase();
                                m2.j("MicroMsg.SimcardService", "getSelfIp %s, %s isUp:%b", inetAddressNextElement.getHostAddress(), lowerCase, Boolean.valueOf(networkInterfaceNextElement.isUp()));
                                if (!lowerCase.startsWith("wlan") && !lowerCase.startsWith("wifi")) {
                                }
                            }
                            m2.j("MicroMsg.SimcardService", "getSelfIp result %s, %s", inetAddressNextElement.getHostAddress(), networkInterfaceNextElement.getName());
                            return x8.K0(inetAddressNextElement.getHostAddress()) ? "127.0.0.1" : inetAddressNextElement.getHostAddress();
                        }
                    }
                }
            }
            return "127.0.0.1";
        } catch (Exception unused) {
            return "127.0.0.1";
        }
    }

    public boolean ya() {
        if (!w4.t(a3.f181960a)) {
            return false;
        }
        int iG = w4.g(a3.f181960a);
        m2.j("MicroMsg.SimcardService", "isUnicomNetwork ispcode[%d]", Integer.valueOf(iG));
        return iG == 46001 || iG == 46006 || iG == 46009;
    }
}
