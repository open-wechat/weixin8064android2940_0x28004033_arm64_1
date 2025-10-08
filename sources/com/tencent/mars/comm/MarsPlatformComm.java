package com.tencent.mars.comm;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class MarsPlatformComm {
    private static final String TAG = "MarsPlatformComm";
    private static Boolean mIsVpnUsed;

    public static class VpnNetworkCallback extends ConnectivityManager.NetworkCallback {
        private VpnNetworkCallback() {
        }

        private void updateVpnStatus() {
            boolean vpnStatus = MarsPlatformComm.getVpnStatus();
            if (vpnStatus != MarsPlatformComm.mIsVpnUsed.booleanValue()) {
                m2.j(MarsPlatformComm.TAG, "vpn status from [" + MarsPlatformComm.mIsVpnUsed + "] to [" + vpnStatus + "]", null);
                Boolean unused = MarsPlatformComm.mIsVpnUsed = Boolean.valueOf(vpnStatus);
                MarsPlatformComm.onVpnChanged();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            updateVpnStatus();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            updateVpnStatus();
        }
    }

    public static boolean bindSocketToCellular(int i16) {
        m2.j(TAG, "bindSocketToCellular, fd:" + i16, null);
        return MultiNetLinkWaysUtil.INSTANCE.instance().bindSocketToMobile(i16, a3.f181960a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getVpnStatus() {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        } catch (Throwable th6) {
            m2.e(TAG, "ex: " + th6, null);
            return false;
        }
    }

    public static boolean isCellularNetworkActive() {
        m2.j(TAG, "active network", null);
        return MultiNetLinkWaysUtil.INSTANCE.instance().syncActiveMobileNetwork(a3.f181960a);
    }

    public static boolean isVpnConnected() {
        Boolean bool = mIsVpnUsed;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (MarsPlatformComm.class) {
            if (mIsVpnUsed == null) {
                mIsVpnUsed = Boolean.valueOf(getVpnStatus());
                m2.j(TAG, "Vpn status init:" + mIsVpnUsed, null);
                ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
                if (connectivityManager != null && Build.VERSION.SDK_INT >= 30) {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().removeCapability(15).build(), new VpnNetworkCallback());
                    m2.j(TAG, "Register vpn event", null);
                }
            }
        }
        return mIsVpnUsed.booleanValue();
    }

    public static native void onVpnChanged();

    public static String resolveHostByCellular(final String str, int i16) {
        m2.j(TAG, "resolveHostByCellular host:" + str, null);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        Future futureSubmit = executorServiceNewFixedThreadPool.submit(new Callable<String>() { // from class: com.tencent.mars.comm.MarsPlatformComm.1
            @Override // java.util.concurrent.Callable
            public String call() {
                return MultiNetLinkWaysUtil.INSTANCE.instance().resolveHostByCellular(str, a3.f181960a);
            }
        });
        try {
            return (String) futureSubmit.get(i16, TimeUnit.MILLISECONDS);
        } catch (Throwable th6) {
            try {
                m2.e(TAG, "ex: " + th6, null);
                futureSubmit.cancel(true);
                executorServiceNewFixedThreadPool.shutdown();
                return "";
            } finally {
                executorServiceNewFixedThreadPool.shutdown();
            }
        }
    }
}
