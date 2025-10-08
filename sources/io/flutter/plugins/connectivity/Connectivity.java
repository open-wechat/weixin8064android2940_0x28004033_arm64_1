package io.flutter.plugins.connectivity;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class Connectivity {
    private ConnectivityManager connectivityManager;

    public Connectivity(ConnectivityManager connectivityManager) {
        this.connectivityManager = connectivityManager;
    }

    private String getNetworkTypeLegacy() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        int type = activeNetworkInfo.getType();
        return type != 0 ? type != 1 ? (type == 4 || type == 5) ? "mobile" : (type == 6 || type == 9) ? "wifi" : LiteAppCenter.FRAMEWORK_TYPE_NONE : "wifi" : "mobile";
    }

    public ConnectivityManager getConnectivityManager() {
        return this.connectivityManager;
    }

    public String getNetworkType() {
        NetworkCapabilities networkCapabilities;
        try {
            networkCapabilities = this.connectivityManager.getNetworkCapabilities(this.connectivityManager.getActiveNetwork());
        } catch (Exception unused) {
            networkCapabilities = null;
        }
        return networkCapabilities == null ? LiteAppCenter.FRAMEWORK_TYPE_NONE : (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) ? "wifi" : networkCapabilities.hasTransport(0) ? "mobile" : getNetworkTypeLegacy();
    }
}
