package com.tencent.mm.booter;

import android.net.NetworkInfo;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* loaded from: classes8.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public NetworkInfo f60638a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f60639b = null;

    public final String a() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback() && networkInterfaceNextElement.getName().startsWith("wlan")) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet4Address) || (inetAddressNextElement instanceof Inet6Address)) {
                            if (!inetAddressNextElement.isLinkLocalAddress()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkChangeMgr", "getWiFiIpAddress: %s", inetAddressNextElement.getHostAddress());
                                return inetAddressNextElement.getHostAddress();
                            }
                        }
                    }
                }
            }
        } catch (SocketException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetworkChangeMgr", e16, "", new Object[0]);
        }
        return "";
    }
}
