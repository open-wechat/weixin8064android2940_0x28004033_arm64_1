package com.tencent.mapsdk.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import com.tencent.map.tools.net.NetStatusListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class lp extends ConnectivityManager.NetworkCallback {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference<ConnectivityManager> f31777b;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f31779d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference<WifiManager> f31780e;

    /* renamed from: a, reason: collision with root package name */
    public final Map<NetStatusListener, Boolean> f31776a = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f31778c = new Runnable() { // from class: com.tencent.mapsdk.internal.lp.1
        @Override // java.lang.Runnable
        public final void run() {
            lp.this.a();
            lp.this.f31779d.postDelayed(this, 1000L);
        }
    };

    public lp(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f31777b = new WeakReference<>(connectivityManager);
        this.f31780e = new WeakReference<>(wifiManager);
        this.f31779d = new Handler(context.getMainLooper());
    }

    private void b(NetStatusListener netStatusListener) {
        if (Boolean.TRUE.equals(this.f31776a.remove(netStatusListener)) && this.f31776a.isEmpty()) {
            try {
                ConnectivityManager connectivityManager = this.f31777b.get();
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(this);
                }
            } catch (Exception unused) {
            } catch (Throwable th6) {
                this.f31779d.removeCallbacks(this.f31778c);
                throw th6;
            }
            this.f31779d.removeCallbacks(this.f31778c);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ConnectivityManager connectivityManager;
        int type;
        WifiManager wifiManager;
        super.onAvailable(network);
        this.f31779d.removeCallbacks(this.f31778c);
        if (this.f31776a.isEmpty() || (connectivityManager = this.f31777b.get()) == null) {
            return;
        }
        int iCalculateSignalLevel = 0;
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            type = activeNetworkInfo.getType();
            if (networkCapabilities != null) {
                try {
                    int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
                    if (linkDownstreamBandwidthKbps > 1000) {
                        iCalculateSignalLevel = 6;
                    } else if (linkDownstreamBandwidthKbps > 800) {
                        iCalculateSignalLevel = 5;
                    } else if (linkDownstreamBandwidthKbps > 600) {
                        iCalculateSignalLevel = 4;
                    } else if (linkDownstreamBandwidthKbps > 400) {
                        iCalculateSignalLevel = 3;
                    } else if (linkDownstreamBandwidthKbps > 100) {
                        iCalculateSignalLevel = 2;
                    } else if (linkDownstreamBandwidthKbps > 10) {
                        iCalculateSignalLevel = 1;
                    }
                } catch (Exception unused) {
                }
            }
            if (type == 1 && (wifiManager = this.f31780e.get()) != null) {
                iCalculateSignalLevel = WifiManager.calculateSignalLevel(wifiManager.getConnectionInfo().getRssi(), 6);
            }
        } catch (Exception unused2) {
            type = -1;
        }
        for (NetStatusListener netStatusListener : this.f31776a.keySet()) {
            if (netStatusListener != null) {
                netStatusListener.onConnect(type, iCalculateSignalLevel);
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLosing(Network network, int i16) {
        super.onLosing(network, i16);
        if (this.f31776a.isEmpty()) {
            return;
        }
        for (NetStatusListener netStatusListener : this.f31776a.keySet()) {
            if (netStatusListener != null) {
                netStatusListener.onLost(1);
            }
        }
        this.f31779d.removeCallbacks(this.f31778c);
        this.f31779d.post(this.f31778c);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        if (this.f31776a.isEmpty()) {
            return;
        }
        for (NetStatusListener netStatusListener : this.f31776a.keySet()) {
            if (netStatusListener != null) {
                netStatusListener.onLost(0);
            }
        }
        this.f31779d.removeCallbacks(this.f31778c);
        this.f31779d.post(this.f31778c);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        super.onUnavailable();
        if (this.f31776a.isEmpty()) {
            return;
        }
        for (NetStatusListener netStatusListener : this.f31776a.keySet()) {
            if (netStatusListener != null) {
                netStatusListener.onLost(2);
            }
        }
        this.f31779d.removeCallbacks(this.f31778c);
        this.f31779d.post(this.f31778c);
    }

    private void a(NetStatusListener netStatusListener) {
        if (this.f31776a.containsKey(netStatusListener)) {
            return;
        }
        this.f31776a.put(netStatusListener, Boolean.TRUE);
        if (this.f31776a.size() == 1) {
            a();
        }
    }

    public final void a() {
        ConnectivityManager connectivityManager;
        if (this.f31776a.isEmpty() || (connectivityManager = this.f31777b.get()) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this);
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(15).build();
            if (Build.VERSION.SDK_INT >= 26) {
                connectivityManager.requestNetwork(networkRequestBuild, this, 1000);
            } else {
                connectivityManager.requestNetwork(networkRequestBuild, this);
            }
        } catch (Exception unused) {
        }
    }
}
