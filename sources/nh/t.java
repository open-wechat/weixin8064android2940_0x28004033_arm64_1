package nh;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class t extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public long f311335a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f4.a f311336b;

    public t(f4.a aVar) {
        this.f311336b = aVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        super.onAvailable(network);
        m2.j("Matrix.battery.LifeCycle", "network onAvailable " + network, null);
        this.f311336b.accept(Boolean.TRUE);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z16) {
        super.onBlockedStatusChanged(network, z16);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int signalStrength;
        int[] capabilities;
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (SystemClock.uptimeMillis() - this.f311335a > 1800000) {
            try {
                int i16 = Build.VERSION.SDK_INT;
                if (i16 >= 29) {
                    signalStrength = networkCapabilities.getSignalStrength();
                    m2.j("Matrix.battery.LifeCycle", "network strength: " + signalStrength, null);
                } else {
                    signalStrength = 0;
                }
                if (i16 >= 31) {
                    capabilities = networkCapabilities.getCapabilities();
                    m2.j("Matrix.battery.LifeCycle", "network capabilities: " + Arrays.toString(capabilities), null);
                } else {
                    capabilities = null;
                }
                m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_CELLULAR: " + networkCapabilities.hasTransport(0), null);
                m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_WIFI: " + networkCapabilities.hasTransport(1), null);
                m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_BLUETOOTH: " + networkCapabilities.hasTransport(2), null);
                m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_ETHERNET: " + networkCapabilities.hasTransport(3), null);
                m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_VPN: " + networkCapabilities.hasTransport(4), null);
                if (i16 >= 26) {
                    try {
                        m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_WIFI_AWARE: " + networkCapabilities.hasTransport(5), null);
                    } catch (Throwable unused) {
                    }
                }
                if (i16 >= 27) {
                    m2.j("Matrix.battery.LifeCycle", "network TRANSPORT_LOWPAN: " + networkCapabilities.hasTransport(6), null);
                }
                if (networkCapabilities.hasTransport(0) && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5) || networkCapabilities.hasTransport(3))) {
                    zn.a.a(1, "DualNetTransport", null, null, String.valueOf(signalStrength), Arrays.toString(capabilities));
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        super.onLinkPropertiesChanged(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i16) {
        super.onLosing(network, i16);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        m2.j("Matrix.battery.LifeCycle", "network onLost " + network, null);
        this.f311336b.accept(Boolean.FALSE);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        super.onUnavailable();
    }
}
