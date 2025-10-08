package com.tencent.thumbplayer.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes11.dex */
public class TPNetworkChangeMonitor extends BroadcastReceiver {
    private static final String DETAIL_WIFI_NETTYPE = "wifi";
    public static final int NETSTATUS_INAVAILABLE = 1;
    public static final int NETSTATUS_MOBILE = 3;
    public static final int NETSTATUS_NONE = 0;
    public static final int NETSTATUS_WIFI = 2;
    public static final int NETWORK_SUBTYPE_2G = 2;
    public static final int NETWORK_SUBTYPE_3G = 3;
    public static final int NETWORK_SUBTYPE_4G = 4;
    public static final int NETWORK_SUBTYPE_UNKNOWN = 0;
    public static final int NETWORK_SUBTYPE_WIFI = 1;
    private static final String TAG = "TPNetworkChangeMonitor";
    private static final String UNKNOWN_STR = "unknown";
    private static int lastNetStatus = 0;
    private static String mDetailNetworkType = "unknown";
    private static String mLastDetailNetType;
    private static int mNetStatus;
    private static int mobileNetSubType;
    private ArrayList<OnNetStatusChangeListener> mListeners;
    private HandlerThread mNetworkChangeInformThread;

    public static class InstanceHolder {
        private static TPNetworkChangeMonitor instance = new TPNetworkChangeMonitor();

        private InstanceHolder() {
        }
    }

    public interface OnNetStatusChangeListener {
        void onStatusChanged(int i16, int i17, int i18, int i19);
    }

    private void dumpNetworkInfo() {
        TPLogUtil.d(TAG, "-->updateNetStatus(), mNetStatus=" + mNetStatus + "[wifi: 2, mobile: 3], lastNetStatus=" + lastNetStatus + ", mDetailNetworkType=" + mDetailNetworkType + ", mobileNetSubType=" + mobileNetSubType + "[2G:2 3G:3 4G:4], currentDetailNetType=" + mDetailNetworkType + ", lastDetailNetType=" + mLastDetailNetType);
    }

    public static int getDetailNetSubType() {
        return mobileNetSubType;
    }

    private String getDetailNetworkType(NetworkInfo networkInfo) {
        String typeName = networkInfo != null ? networkInfo.getTypeName() : null;
        TPLogUtil.d(TAG, "getDetailNetworkType, typeName: " + typeName);
        if (typeName == null) {
            return "unknown";
        }
        String str = "wifi";
        if (!typeName.toLowerCase(Locale.getDefault()).equals("wifi")) {
            String extraInfo = networkInfo.getExtraInfo();
            String lowerCase = extraInfo != null ? extraInfo.toLowerCase(Locale.getDefault()) : null;
            if (lowerCase == null) {
                return "unknown";
            }
            String str2 = "cmwap";
            if (!lowerCase.startsWith("cmwap")) {
                str2 = "cmnet";
                if (!lowerCase.startsWith("cmnet") && !lowerCase.startsWith("epc.tmobile.com")) {
                    str2 = "uniwap";
                    if (!lowerCase.startsWith("uniwap")) {
                        str2 = "uninet";
                        if (!lowerCase.startsWith("uninet")) {
                            str2 = "wap";
                            if (!lowerCase.startsWith("wap")) {
                                str2 = "net";
                                if (!lowerCase.startsWith("net")) {
                                    str2 = "ctwap";
                                    if (!lowerCase.startsWith("ctwap")) {
                                        if (lowerCase.startsWith("ctnet")) {
                                            return "ctnet";
                                        }
                                        str = "3gwap";
                                        if (!lowerCase.startsWith("3gwap")) {
                                            str = "3gnet";
                                            if (!lowerCase.startsWith("3gnet")) {
                                                if (!lowerCase.startsWith("#777")) {
                                                    return "unknown";
                                                }
                                                String defaultHost = Proxy.getDefaultHost();
                                                if (defaultHost == null || defaultHost.length() <= 0) {
                                                    str2 = "ctnet";
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return str2;
        }
        return str;
    }

    public static TPNetworkChangeMonitor getInstance() {
        return InstanceHolder.instance;
    }

    private static int getMobileNetworkSubType(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return 0;
        }
        switch (networkInfo.getSubtype()) {
        }
        return 0;
    }

    public static int getNetworkStatus() {
        return mNetStatus;
    }

    public static String getSimpleNetTypeDesc() {
        if (TextUtils.isEmpty(mDetailNetworkType)) {
            return "unknown";
        }
        if (TextUtils.equals(mDetailNetworkType, "wifi")) {
            return "wifi";
        }
        if ("unknown".equals(mDetailNetworkType)) {
            return "unknown";
        }
        int i16 = mobileNetSubType;
        return i16 == 2 ? "2G" : i16 == 3 ? "3G" : i16 == 4 ? "4G" : "unknown";
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean isMobileNetwork() {
        return mNetStatus == 3;
    }

    public static boolean isNetStatusInited() {
        return mNetStatus != 0;
    }

    private boolean isNetworkActive(NetworkInfo networkInfo) {
        return networkInfo != null && (networkInfo.isConnected() || networkInfo.isConnectedOrConnecting());
    }

    public static boolean isNetworkAvailable() {
        return mNetStatus != 1;
    }

    public static boolean isNetworkNoneStatus(int i16) {
        return i16 == 0;
    }

    private boolean isTheSameNet(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        return (networkInfo == null || networkInfo2 == null || (networkInfo != networkInfo2 && ((!networkInfo.isConnected() && !networkInfo.isConnectedOrConnecting()) || (!networkInfo2.isConnected() && !networkInfo2.isConnectedOrConnecting())))) ? false : true;
    }

    public static boolean isWifiNetwork() {
        return mNetStatus == 2;
    }

    private synchronized void notifyIfNetChanged() {
        boolean z16 = (mNetStatus == lastNetStatus && TextUtils.equals(mDetailNetworkType, mLastDetailNetType)) ? false : true;
        TPLogUtil.i(TAG, "notifyIfNetChanged, isNetChanged: " + z16 + ",  mListeners:  " + this.mListeners);
        TPLogUtil.i(TAG, "onNetworkStatusChanged oldNetStatus: " + lastNetStatus + ", netStatus: " + mNetStatus + ", mobileNetSubType" + mobileNetSubType);
        if (z16) {
            Iterator<OnNetStatusChangeListener> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().onStatusChanged(lastNetStatus, mNetStatus, 0, mobileNetSubType);
            }
            lastNetStatus = mNetStatus;
            mLastDetailNetType = mDetailNetworkType;
        }
    }

    private synchronized void registerReceiver(Context context, Handler handler) {
        if (context != null) {
            context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), null, handler);
        }
    }

    private synchronized void unregisterReceiver(Context context) {
        if (context != null) {
            try {
                context.unregisterReceiver(this);
            } catch (Exception unused) {
                TPLogUtil.e(TAG, "unregister receiver may throw illegal state exception ...");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:3:0x0002, B:6:0x000e, B:8:0x0020, B:10:0x0026, B:24:0x004b, B:32:0x0060, B:34:0x006a, B:35:0x0070, B:29:0x0054, B:30:0x005b, B:31:0x005e, B:11:0x0029, B:13:0x002f, B:14:0x0033, B:15:0x0036, B:17:0x003c, B:21:0x0045, B:22:0x0048), top: B:38:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:3:0x0002, B:6:0x000e, B:8:0x0020, B:10:0x0026, B:24:0x004b, B:32:0x0060, B:34:0x006a, B:35:0x0070, B:29:0x0054, B:30:0x005b, B:31:0x005e, B:11:0x0029, B:13:0x002f, B:14:0x0033, B:15:0x0036, B:17:0x003c, B:21:0x0045, B:22:0x0048), top: B:38:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void updateNetStatus(android.content.Context r8) {
        /*
            r7 = this;
            if (r8 == 0) goto Lb
            java.lang.String r0 = "connectivity"
            java.lang.Object r8 = r8.getSystemService(r0)     // Catch: java.lang.Exception -> L76
            android.net.ConnectivityManager r8 = (android.net.ConnectivityManager) r8     // Catch: java.lang.Exception -> L76
            goto Lc
        Lb:
            r8 = 0
        Lc:
            if (r8 == 0) goto L76
            r0 = 0
            android.net.NetworkInfo r1 = r8.getNetworkInfo(r0)     // Catch: java.lang.Exception -> L76
            r2 = 1
            android.net.NetworkInfo r3 = r8.getNetworkInfo(r2)     // Catch: java.lang.Exception -> L76
            android.net.NetworkInfo r8 = r8.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L76
            r4 = 2
            r5 = 3
            if (r8 != 0) goto L36
            boolean r6 = r7.isNetworkActive(r1)     // Catch: java.lang.Exception -> L76
            if (r6 == 0) goto L29
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus = r5     // Catch: java.lang.Exception -> L76
            goto L4b
        L29:
            boolean r1 = r7.isNetworkActive(r3)     // Catch: java.lang.Exception -> L76
            if (r1 == 0) goto L33
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus = r4     // Catch: java.lang.Exception -> L76
            r1 = r3
            goto L4b
        L33:
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus = r2     // Catch: java.lang.Exception -> L76
            goto L4a
        L36:
            boolean r3 = r7.isNetworkActive(r8)     // Catch: java.lang.Exception -> L76
            if (r3 == 0) goto L48
            boolean r1 = r7.isNetworkActive(r1)     // Catch: java.lang.Exception -> L76
            if (r1 == 0) goto L44
            r1 = r5
            goto L45
        L44:
            r1 = r4
        L45:
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus = r1     // Catch: java.lang.Exception -> L76
            goto L4a
        L48:
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus = r2     // Catch: java.lang.Exception -> L76
        L4a:
            r1 = r8
        L4b:
            int r8 = com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus     // Catch: java.lang.Exception -> L76
            if (r8 == r2) goto L5e
            if (r8 == r4) goto L5b
            if (r8 == r5) goto L54
            goto L60
        L54:
            int r8 = getMobileNetworkSubType(r1)     // Catch: java.lang.Exception -> L76
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mobileNetSubType = r8     // Catch: java.lang.Exception -> L76
            goto L60
        L5b:
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mobileNetSubType = r2     // Catch: java.lang.Exception -> L76
            goto L60
        L5e:
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mobileNetSubType = r0     // Catch: java.lang.Exception -> L76
        L60:
            java.lang.String r8 = r7.getDetailNetworkType(r1)     // Catch: java.lang.Exception -> L76
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mDetailNetworkType = r8     // Catch: java.lang.Exception -> L76
            int r0 = com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.lastNetStatus     // Catch: java.lang.Exception -> L76
            if (r0 != 0) goto L70
            int r0 = com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mNetStatus     // Catch: java.lang.Exception -> L76
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.lastNetStatus = r0     // Catch: java.lang.Exception -> L76
            com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.mLastDetailNetType = r8     // Catch: java.lang.Exception -> L76
        L70:
            r7.dumpNetworkInfo()     // Catch: java.lang.Exception -> L76
            r7.notifyIfNetChanged()     // Catch: java.lang.Exception -> L76
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.updateNetStatus(android.content.Context):void");
    }

    public synchronized void addOnNetStatusChangeListener(OnNetStatusChangeListener onNetStatusChangeListener) {
        ArrayList<OnNetStatusChangeListener> arrayList = this.mListeners;
        if (arrayList != null && !arrayList.contains(onNetStatusChangeListener)) {
            this.mListeners.add(onNetStatusChangeListener);
            TPLogUtil.d(TAG, "add onNetStatus change listener: " + onNetStatusChangeListener + ", mListeners: " + this.mListeners.size());
        }
    }

    public synchronized void init(Context context) {
        TPCommonUtils.requireNotNull(context, "context can not be null!");
        if (this.mNetworkChangeInformThread == null) {
            this.mNetworkChangeInformThread = TPThreadPool.getInstance().obtainShareThread();
        }
        registerReceiver(context, new Handler(this.mNetworkChangeInformThread.getLooper()));
        updateNetStatus(context);
    }

    public boolean isCurrentUnicomWap() {
        return "3gwap".equals(mDetailNetworkType) || "uniwap".equals(mDetailNetworkType);
    }

    public boolean isNonUnicomMobileNetwork() {
        return "cmnet".equals(mDetailNetworkType) || "cmwap".equals(mDetailNetworkType) || "ctnet".equals(mDetailNetworkType) || "ctwap".equals(mDetailNetworkType);
    }

    public boolean isUnicomMobileNetwork() {
        return "3gnet".equals(mDetailNetworkType) || "cmnet".equals(mDetailNetworkType);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        StringBuilder sb6 = new StringBuilder("onReceive broadcast action and update net status,onReceive broadcast in ");
        sb6.append(isMainThread() ? FlattProperty.PROC_MM : "work");
        sb6.append(" thread.");
        TPLogUtil.d(TAG, sb6.toString());
        updateNetStatus(context);
    }

    public synchronized void release(Context context) {
        TPCommonUtils.requireNotNull(context, "context can not be null!");
        unregisterReceiver(context);
        TPThreadPool.getInstance().recycle(this.mNetworkChangeInformThread, null);
        this.mNetworkChangeInformThread = null;
    }

    public synchronized void removeOnNetStatusChangeListener(OnNetStatusChangeListener onNetStatusChangeListener) {
        ArrayList<OnNetStatusChangeListener> arrayList = this.mListeners;
        if (arrayList != null) {
            arrayList.remove(onNetStatusChangeListener);
            TPLogUtil.d(TAG, "remove netStatusChangeListener, listener: " + onNetStatusChangeListener + ", mListeners: " + this.mListeners.size());
        }
    }

    private TPNetworkChangeMonitor() {
        this.mListeners = null;
        this.mListeners = new ArrayList<>();
    }

    public static String getDetailNetworkType() {
        return mDetailNetworkType;
    }
}
