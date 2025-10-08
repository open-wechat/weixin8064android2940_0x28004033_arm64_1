package com.tencent.tav.report;

import com.tencent.tav.coremedia.CMTime;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class TimePrinter {
    private String TAG = "TimeDebug";
    private CMTime currentSyncTime;
    private long currentTimeUs;
    private static Map<String, TimePrinter> printerMap = new HashMap();
    private static Map<String, TimePrinter> constMap = new HashMap();

    public TimePrinter(String str) {
        this.TAG += "-" + str;
    }

    public static synchronized void print(String str, CMTime cMTime) {
        TimePrinter timePrinter = printerMap.get(str);
        if (timePrinter == null) {
            timePrinter = new TimePrinter(str);
            printerMap.put(str, timePrinter);
        }
        timePrinter.print(cMTime);
    }

    public static synchronized void printCons(String str) {
        TimePrinter timePrinter = constMap.get(str);
        if (timePrinter == null) {
            constMap.put(str, new TimePrinter(str, System.nanoTime() / 1000));
        } else {
            timePrinter.printCons();
            constMap.remove(str);
        }
    }

    public TimePrinter(String str, long j16) {
        this.TAG += "-" + str;
        this.currentTimeUs = j16;
    }

    public void print(CMTime cMTime) {
        CMTime cMTime2 = this.currentSyncTime;
        if (cMTime2 == null) {
            this.currentSyncTime = cMTime;
        } else {
            cMTime.sub(cMTime2).getTimeUs();
            this.currentSyncTime = cMTime;
        }
    }

    public void printCons() {
        long jNanoTime = System.nanoTime() / 1000;
    }
}
