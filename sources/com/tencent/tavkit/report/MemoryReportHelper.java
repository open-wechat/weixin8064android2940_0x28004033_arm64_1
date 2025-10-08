package com.tencent.tavkit.report;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class MemoryReportHelper {
    public static final int MIN_TICK_INTERVAL_MS = 1000;
    private static final String TAG = "MemoryReportHelper";
    private static long lastTickTime;
    private Map<String, Consumer> consumerHashMap;
    private Context context;

    public static class Consumer {
        private final String key;
        private long totalM = 0;
        private long count = 0;
        private long maxM = 0;

        public Consumer(String str) {
            this.key = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getAvgMB() {
            long j16 = this.count;
            if (j16 == 0) {
                return 0L;
            }
            return this.totalM / j16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tick(long j16) {
            this.totalM += j16;
            this.count++;
            if (j16 > this.maxM) {
                this.maxM = j16;
            }
        }

        public long getMaxM() {
            return this.maxM;
        }
    }

    public static class Instance {
        private static final MemoryReportHelper INSTANCE = new MemoryReportHelper();

        private Instance() {
        }
    }

    public static String appendKeys(Collection<String> collection) {
        StringBuilder sb6 = new StringBuilder();
        for (String str : collection) {
            if (sb6.length() > 0) {
                sb6.append(",");
            }
            sb6.append(str);
        }
        return sb6.toString();
    }

    public static String appendReportKey(Collection<?> collection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof IReportable) {
                arrayList.add(((IReportable) obj).getReportKey());
            }
        }
        return appendKeys(arrayList);
    }

    public static MemoryReportHelper getInstance() {
        return Instance.INSTANCE;
    }

    public static boolean isInIntervalTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastTickTime < 1000) {
            return true;
        }
        lastTickTime = jCurrentTimeMillis;
        return false;
    }

    public void clear() {
        this.consumerHashMap.clear();
    }

    public Map<String, Long> getAvgMBValues() {
        HashMap map = new HashMap();
        for (Consumer consumer : this.consumerHashMap.values()) {
            if (consumer != null) {
                map.put(consumer.key, Long.valueOf(consumer.getAvgMB()));
            }
        }
        return map;
    }

    public Map<String, Long> getMaxMBValues() {
        HashMap map = new HashMap();
        for (Consumer consumer : this.consumerHashMap.values()) {
            if (consumer != null) {
                map.put(consumer.key, Long.valueOf(consumer.getMaxM()));
            }
        }
        return map;
    }

    public int getPidMemorySize(int i16, Context context) {
        Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getProcessMemoryInfo(new int[]{i16});
        processMemoryInfo[0].getTotalSharedDirty();
        return processMemoryInfo[0].getTotalPss();
    }

    public void init(Context context) {
        this.context = context;
    }

    public void tick(String str) {
        if (this.context == null) {
            return;
        }
        tick(str, getPidMemorySize(Process.myPid(), this.context) / 1024);
    }

    private MemoryReportHelper() {
        this.consumerHashMap = new HashMap();
    }

    public void tick(String str, long j16) {
        Consumer consumer = this.consumerHashMap.get(str);
        if (consumer == null) {
            consumer = new Consumer(str);
            this.consumerHashMap.put(consumer.key, consumer);
        }
        consumer.tick(j16);
    }
}
