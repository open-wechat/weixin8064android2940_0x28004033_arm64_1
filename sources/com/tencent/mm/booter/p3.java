package com.tencent.mm.booter;

import android.os.Build;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.n8;

/* loaded from: classes10.dex */
public class p3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TrafficStatsReceiver f60642d;

    public p3(TrafficStatsReceiver trafficStatsReceiver) {
        this.f60642d = trafficStatsReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (Build.VERSION.SDK_INT >= 28) {
            n8.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        } else {
            n8.d();
        }
        TrafficStatsReceiver trafficStatsReceiver = this.f60642d;
        long j16 = trafficStatsReceiver.f60381a;
        if (j16 >= 0) {
            long j17 = jElapsedRealtime - j16;
            long j18 = n8.f182371l;
            if (j18 <= 0) {
                j18 = 0;
            }
            long j19 = n8.f182370k;
            if (j19 <= 0) {
                j19 = 0;
            }
            long j26 = j18 + j19;
            long j27 = n8.f182373n;
            if (j27 <= 0) {
                j27 = 0;
            }
            long j28 = n8.f182372m;
            if (j28 <= 0) {
                j28 = 0;
            }
            long j29 = j27 + j28;
            long jB = n8.b(0L);
            long j36 = n8.f182374o;
            if (j36 <= 0) {
                j36 = 0;
            }
            long j37 = jB + j36;
            long jB2 = n8.b(0L);
            long j38 = n8.f182374o;
            double d16 = j17 / 1000;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrafficStats", "Time: %d ms, System - [Mobile: %d, Wifi: %d, Speed: %.2f], WeChat - [Mobile: %d, Wifi: %d, Speed: %.2f]", Long.valueOf(j17), Long.valueOf(j26), Long.valueOf(j29), Double.valueOf((j26 + j29) / d16), Long.valueOf(j37), Long.valueOf(jB2 + (j38 > 0 ? j38 : 0L)), Double.valueOf((j37 + r14) / d16));
        }
        trafficStatsReceiver.f60381a = jElapsedRealtime;
    }
}
