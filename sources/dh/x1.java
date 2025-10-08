package dh;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* loaded from: classes11.dex */
public abstract class x1 {
    public static v1 a(Context context) {
        try {
            v1 v1Var = new v1();
            f4.d dVarB = b(context, "WIFI");
            Object obj = dVarB.f225778a;
            long jLongValue = 0;
            v1Var.f211457a = obj == null ? 0L : ((Long) obj).longValue();
            Object obj2 = dVarB.f225779b;
            v1Var.f211458b = obj2 == null ? 0L : ((Long) obj2).longValue();
            f4.d dVarB2 = b(context, "MOBILE");
            Object obj3 = dVarB2.f225778a;
            v1Var.f211459c = obj3 == null ? 0L : ((Long) obj3).longValue();
            Object obj4 = dVarB2.f225779b;
            if (obj4 != null) {
                jLongValue = ((Long) obj4).longValue();
            }
            v1Var.f211460d = jLongValue;
            return v1Var;
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.ProcStatUtil", "getBps err: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public static f4.d b(Context context, String str) {
        long linkUpstreamBandwidthKbps;
        NetworkCapabilities networkCapabilities;
        long j16 = 0;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            long linkDownstreamBandwidthKbps = 0;
            linkUpstreamBandwidthKbps = 0;
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null && ((networkInfo.isConnected() || networkInfo.isConnectedOrConnecting()) && networkInfo.getTypeName().equalsIgnoreCase(str) && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null)) {
                    linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps() * 1024;
                    linkUpstreamBandwidthKbps = 1024 * networkCapabilities.getLinkUpstreamBandwidthKbps();
                    if (linkDownstreamBandwidthKbps > 0 || linkUpstreamBandwidthKbps > 0) {
                        break;
                    }
                }
            }
            j16 = linkDownstreamBandwidthKbps;
        } else {
            linkUpstreamBandwidthKbps = 0;
        }
        return new f4.d(Long.valueOf(j16), Long.valueOf(linkUpstreamBandwidthKbps));
    }
}
