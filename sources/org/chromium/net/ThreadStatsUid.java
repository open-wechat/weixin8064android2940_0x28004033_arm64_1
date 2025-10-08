package org.chromium.net;

import android.net.TrafficStats;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class ThreadStatsUid {
    private static final Method sClearThreadStatsUid;
    private static final Method sSetThreadStatsUid;

    static {
        try {
            sSetThreadStatsUid = TrafficStats.class.getMethod("setThreadStatsUid", Integer.TYPE);
            sClearThreadStatsUid = TrafficStats.class.getMethod("clearThreadStatsUid", new Class[0]);
        } catch (NoSuchMethodException | SecurityException e16) {
            throw new RuntimeException("Unable to get TrafficStats methods", e16);
        }
    }

    public static void clear() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            sClearThreadStatsUid.invoke(null, new Object[0]);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e16);
        } catch (InvocationTargetException e17) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", e17);
        }
    }

    public static void set(int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            sSetThreadStatsUid.invoke(null, Integer.valueOf(i16));
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e16);
        } catch (InvocationTargetException e17) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", e17);
        }
    }
}
