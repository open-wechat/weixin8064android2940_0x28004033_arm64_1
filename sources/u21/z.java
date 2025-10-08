package u21;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final List f369183a = new ArrayList();

    public static String a(String str, int i16, String str2) {
        if (str2.startsWith("/")) {
            return "http://" + str + ":" + i16 + str2;
        }
        return "http://" + str + ":" + i16 + "/" + str2;
    }

    public static String b() throws SocketException {
        String str = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (true) {
                    if (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!(inetAddressNextElement instanceof Inet6Address)) {
                            String hostAddress = inetAddressNextElement.getHostAddress();
                            if (!"127.0.0.1".equals(hostAddress)) {
                                str = hostAddress;
                                break;
                            }
                        }
                    }
                }
            }
        } catch (SocketException e16) {
            Objects.toString(e16.getCause());
        }
        return str;
    }

    public static List c() throws SocketException {
        List list = f369183a;
        ((ArrayList) list).clear();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                Iterator it = Collections.list(networkInterfaces).iterator();
                while (it.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    Iterator it5 = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        if (((InetAddress) it5.next()).getHostAddress().startsWith("192.168")) {
                            ((ArrayList) list).add(networkInterface);
                            break;
                        }
                    }
                }
            }
        } catch (SocketException unused) {
        }
        return list;
    }
}
