package ue;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import vn.p1;

/* loaded from: classes8.dex */
public abstract class t {
    public static String a() {
        int iA;
        try {
            iA = p1.a();
        } catch (Exception e16) {
            m2.e("Luggage.LuggageNetUtil", "getSelfIp, call NetworkDetailInfo.getNetType(), exp = %s", e16);
            iA = 0;
        }
        if (iA == 0) {
            return "127.0.0.1";
        }
        if (iA == 1) {
            return b();
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement != null) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (inetAddressNextElement != null && !inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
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

    public static String b() {
        int iG = v0.f182545a.g(false);
        return iG == 0 ? "127.0.0.1" : String.format("%d.%d.%d.%d", Integer.valueOf(iG & 255), Integer.valueOf((iG >> 8) & 255), Integer.valueOf((iG >> 16) & 255), Integer.valueOf((iG >> 24) & 255));
    }
}
