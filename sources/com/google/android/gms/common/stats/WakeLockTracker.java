package com.google.android.gms.common.stats;

import android.content.AbstractThreadedSyncAdapter;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.DeviceStateUtils;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public class WakeLockTracker {
    private static Boolean zzza;
    private static WakeLockTracker zzyz = new WakeLockTracker();
    private static boolean zzyh = false;

    public static WakeLockTracker getInstance() {
        return zzyz;
    }

    public void registerAcquireEvent(Context context, Intent intent, String str, String str2, String str3, int i16, String str4) {
        registerAcquireEvent(context, intent, str, str2, str3, i16, Arrays.asList(str4));
    }

    public void registerEvent(Context context, String str, int i16, String str2, String str3, String str4, int i17, List<String> list) {
        registerEvent(context, str, i16, str2, str3, str4, i17, list, 0L);
    }

    public void registerReleaseEvent(Context context, Intent intent) {
        registerEvent(context, intent.getStringExtra(LoggingConstants.EXTRA_WAKE_LOCK_KEY), 8, null, null, null, 0, null);
    }

    public void registerSyncEnd(Context context, AbstractThreadedSyncAdapter abstractThreadedSyncAdapter, String str, String str2, boolean z16) {
        registerEvent(context, StatsUtils.getEventKey(abstractThreadedSyncAdapter, str), 11, str, str2, null, 0, null);
    }

    public void registerSyncStart(Context context, AbstractThreadedSyncAdapter abstractThreadedSyncAdapter, String str, String str2) {
        registerEvent(context, StatsUtils.getEventKey(abstractThreadedSyncAdapter, str), 10, str, str2, null, 0, null);
    }

    public void registerAcquireEvent(Context context, Intent intent, String str, String str2, String str3, int i16, List<String> list) {
        registerEvent(context, intent.getStringExtra(LoggingConstants.EXTRA_WAKE_LOCK_KEY), 7, str, str2, str3, i16, list);
    }

    public void registerEvent(Context context, String str, int i16, String str2, String str3, String str4, int i17, List<String> list, long j16) {
        List<String> list2 = list;
        if (zzza == null) {
            zzza = Boolean.FALSE;
        }
        if (zzza.booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                String strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    "missing wakeLock key. ".concat(strValueOf);
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (7 == i16 || 8 == i16 || 10 == i16 || 11 == i16) {
                if (list2 != null && list.size() == 1 && "com.google.android.gms".equals(list2.get(0))) {
                    list2 = null;
                }
                List<String> list3 = list2;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int deviceState = DeviceStateUtils.getDeviceState(context);
                String packageName = context.getPackageName();
                try {
                    context.startService(new Intent().setComponent(LoggingConstants.STATS_SERVICE_COMPONENT_NAME).putExtra(LoggingConstants.EXTRA_LOG_EVENT, new WakeLockEvent(jCurrentTimeMillis, i16, str2, i17, list3, str, jElapsedRealtime, deviceState, str3, "com.google.android.gms".equals(packageName) ? null : packageName, DeviceStateUtils.getPowerPercentage(context), j16, str4)));
                } catch (Exception e16) {
                    Log.wtf("WakeLockTracker", e16);
                }
            }
        }
    }
}
