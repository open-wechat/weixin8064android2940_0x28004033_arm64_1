package com.tencent.mm.sdk.platformtools;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.RemoteException;
import java.io.BufferedReader;
import java.text.SimpleDateFormat;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class n8 {

    /* renamed from: b, reason: collision with root package name */
    public static long f182361b;

    /* renamed from: c, reason: collision with root package name */
    public static long f182362c;

    /* renamed from: d, reason: collision with root package name */
    public static long f182363d;

    /* renamed from: e, reason: collision with root package name */
    public static long f182364e;

    /* renamed from: f, reason: collision with root package name */
    public static long f182365f;

    /* renamed from: g, reason: collision with root package name */
    public static long f182366g;

    /* renamed from: h, reason: collision with root package name */
    public static long f182367h;

    /* renamed from: i, reason: collision with root package name */
    public static long f182368i;

    /* renamed from: j, reason: collision with root package name */
    public static long f182369j;

    /* renamed from: k, reason: collision with root package name */
    public static long f182370k;

    /* renamed from: l, reason: collision with root package name */
    public static long f182371l;

    /* renamed from: m, reason: collision with root package name */
    public static long f182372m;

    /* renamed from: n, reason: collision with root package name */
    public static long f182373n;

    /* renamed from: o, reason: collision with root package name */
    public static long f182374o;

    /* renamed from: p, reason: collision with root package name */
    public static long f182375p;

    /* renamed from: q, reason: collision with root package name */
    public static long f182376q;

    /* renamed from: r, reason: collision with root package name */
    public static long f182377r;

    /* renamed from: t, reason: collision with root package name */
    public static long f182379t;

    /* renamed from: u, reason: collision with root package name */
    public static final com.tencent.mm.vfs.r6 f182380u;

    /* renamed from: v, reason: collision with root package name */
    public static final com.tencent.mm.vfs.r6 f182381v;

    /* renamed from: w, reason: collision with root package name */
    public static volatile boolean f182382w;

    /* renamed from: a, reason: collision with root package name */
    public static final long f182360a = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(3);

    /* renamed from: s, reason: collision with root package name */
    public static long f182378s = -1;

    static {
        new ConcurrentLinkedQueue();
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        try {
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6("/proc/" + Process.myPid() + "/net/dev");
            if (!r6Var.x()) {
                r6Var = null;
            }
            f182380u = r6Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.TrafficStats", e16, "Failed init NET_DEV_FILE.", new Object[0]);
        }
        try {
            com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a("/proc/net/xt_qtaguid/stats"));
            f182381v = r6Var2.x() ? r6Var2 : null;
        } catch (Exception e17) {
            m2.n("MicroMsg.SDK.TrafficStats", e17, "Failed init XT_STATS_FILE.", new Object[0]);
        }
        f182361b = System.currentTimeMillis();
        if (f182382w) {
            return;
        }
        c();
        f182382w = true;
    }

    public static synchronized boolean a() {
        if (System.currentTimeMillis() - f182361b < 30000) {
            return true;
        }
        f182361b = System.currentTimeMillis();
        return false;
    }

    public static long b(long j16) {
        long j17 = f182375p;
        return j17 > j16 ? j17 : j16;
    }

    public static void c() {
        f182362c = -1L;
        f182363d = -1L;
        f182364e = -1L;
        f182365f = -1L;
        f182367h = -1L;
        f182366g = -1L;
        f182369j = -1L;
        f182368i = -1L;
    }

    public static void d() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        int iMyUid;
        BufferedReader bufferedReader4;
        if (a()) {
            m2.j("MicroMsg.SDK.TrafficStats", "updateFile frequently just return", null);
            return;
        }
        int i16 = 0;
        try {
            com.tencent.mm.vfs.r6 r6Var = f182380u;
            if (r6Var != null) {
                try {
                    bufferedReader2 = new BufferedReader(new com.tencent.mm.vfs.z6(r6Var));
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                }
                try {
                    bufferedReader2.readLine();
                    bufferedReader2.readLine();
                    long j16 = 0;
                    long j17 = 0;
                    long j18 = 0;
                    long j19 = 0;
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split("[ :\t]+");
                        int i17 = strArrSplit[i16].length() == 0 ? 1 : i16;
                        int i18 = i17 + 0;
                        if (!strArrSplit[i18].equals("lo")) {
                            if (strArrSplit[i18].startsWith("rmnet") || strArrSplit[i18].startsWith("ccmni")) {
                                j16 += Long.parseLong(strArrSplit[i17 + 9]);
                                j17 += Long.parseLong(strArrSplit[i17 + 1]);
                            } else {
                                j18 += Long.parseLong(strArrSplit[i17 + 9]);
                                j19 += Long.parseLong(strArrSplit[i17 + 1]);
                            }
                        }
                        i16 = 0;
                    }
                    if (f182362c < 0) {
                        f182362c = j16;
                    }
                    if (f182363d < 0) {
                        f182363d = j17;
                    }
                    if (f182364e < 0) {
                        f182364e = j18;
                    }
                    if (f182365f < 0) {
                        f182365f = j19;
                    }
                    long j26 = f182365f;
                    long j27 = f182364e;
                    long j28 = f182362c;
                    f182370k = j16 >= j28 ? j16 - j28 : j16;
                    long j29 = f182363d;
                    f182371l = j17 >= j29 ? j17 - j29 : j17;
                    f182372m = j18 >= j27 ? j18 - j27 : j18;
                    f182373n = j19 >= j26 ? j19 - j26 : j19;
                    f182362c = j16;
                    f182363d = j17;
                    f182364e = j18;
                    f182365f = j19;
                    x8.v1(bufferedReader2);
                } catch (Throwable th7) {
                    th = th7;
                    bufferedReader = bufferedReader2;
                    x8.v1(bufferedReader);
                    throw th;
                }
            }
            com.tencent.mm.vfs.r6 r6Var2 = f182381v;
            if (r6Var2 != null) {
                try {
                    iMyUid = Process.myUid();
                    bufferedReader4 = new BufferedReader(new com.tencent.mm.vfs.z6(r6Var2));
                } catch (Throwable th8) {
                    th = th8;
                    bufferedReader3 = null;
                }
                try {
                    bufferedReader4.readLine();
                    long j36 = 0;
                    long j37 = 0;
                    long j38 = 0;
                    long j39 = 0;
                    while (true) {
                        String line2 = bufferedReader4.readLine();
                        if (line2 == null) {
                            break;
                        }
                        String[] strArrSplit2 = line2.split("[ :\\t]+");
                        if (Integer.parseInt(strArrSplit2[3]) == iMyUid) {
                            String str = strArrSplit2[1];
                            long j46 = Long.parseLong(strArrSplit2[5]);
                            long j47 = Long.parseLong(strArrSplit2[7]);
                            if (str.startsWith("rmnet") || str.startsWith("ccmni")) {
                                j36 += j46;
                                j37 += j47;
                            } else if (!str.equals("lo")) {
                                j38 += j46;
                                j39 += j47;
                            }
                        }
                    }
                    if (f182367h < 0) {
                        f182367h = j36;
                    }
                    if (f182366g < 0) {
                        f182366g = j37;
                    }
                    if (f182369j < 0) {
                        f182369j = j38;
                    }
                    if (f182368i < 0) {
                        f182368i = j39;
                    }
                    long j48 = f182366g;
                    f182374o = j37 >= j48 ? j37 - j48 : j37;
                    long j49 = f182367h;
                    f182375p = j36 >= j49 ? j36 - j49 : j36;
                    long j56 = f182368i;
                    f182376q = j39 >= j56 ? j39 - j56 : j39;
                    long j57 = f182369j;
                    f182377r = j38 >= j57 ? j38 - j57 : j38;
                    f182366g = j37;
                    f182367h = j36;
                    f182368i = j39;
                    f182369j = j38;
                    x8.v1(bufferedReader4);
                } catch (Throwable th9) {
                    th = th9;
                    bufferedReader3 = bufferedReader4;
                    x8.v1(bufferedReader3);
                    throw th;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.TrafficStats", e16, "Failed retrieving TrafficStats.", new Object[0]);
        }
        m2.j("MicroMsg.SDK.TrafficStats", "updateFile current system traffic: wifi rx/tx=%d/%d, mobile rx/tx=%d/%d, wxWifi rx/tx=%d/%d wxMobile rx/tx=%d/%d", Long.valueOf(f182373n), Long.valueOf(f182372m), Long.valueOf(f182371l), Long.valueOf(f182370k), Long.valueOf(f182377r), Long.valueOf(f182376q), Long.valueOf(f182375p), Long.valueOf(f182374o));
    }

    public static void e(Context context) {
        if (a()) {
            m2.i("MicroMsg.SDK.TrafficStats", "updateNsm frequently just return");
            return;
        }
        NetworkStatsManager networkStatsManager = (NetworkStatsManager) context.getSystemService("netstats");
        if (networkStatsManager == null) {
            return;
        }
        NetworkStats.Bucket bucket = new NetworkStats.Bucket();
        try {
            NetworkStats networkStatsQuerySummary = networkStatsManager.querySummary(1, null, f182360a, System.currentTimeMillis());
            long rxBytes = 0;
            long txBytes = 0;
            while (networkStatsQuerySummary.hasNextBucket()) {
                networkStatsQuerySummary.getNextBucket(bucket);
                if (bucket.getUid() == Process.myUid()) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            }
            long j16 = 0 + rxBytes;
            long j17 = 0 + txBytes;
            networkStatsQuerySummary.close();
            StringBuilder sb6 = new StringBuilder("updateNSm traffic bucket detail: ");
            NetworkStats networkStatsQuerySummary2 = networkStatsManager.querySummary(0, null, f182360a, System.currentTimeMillis());
            if ((f182366g > 0 || f182367h > 0) && (networkStatsQuerySummary2 == null || !networkStatsQuerySummary2.hasNextBucket())) {
                throw new IllegalStateException("no bucket, mobileNetworkStats = " + networkStatsQuerySummary2);
            }
            int i16 = 0;
            long rxBytes2 = 0;
            long txBytes2 = 0;
            while (networkStatsQuerySummary2.hasNextBucket()) {
                networkStatsQuerySummary2.getNextBucket(bucket);
                if (bucket.getUid() == Process.myUid()) {
                    rxBytes2 += bucket.getRxBytes();
                    txBytes2 += bucket.getTxBytes();
                    sb6.append(String.format("[bucket %02d] Rx/Tx=%d/%d, ", Integer.valueOf(i16), Long.valueOf(bucket.getRxBytes()), Long.valueOf(bucket.getTxBytes())));
                    i16++;
                }
            }
            m2.i("MicroMsg.SDK.TrafficStats", sb6.toString());
            networkStatsQuerySummary2.close();
            long totalRxBytes = TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
            long totalTxBytes = TrafficStats.getTotalTxBytes() - TrafficStats.getMobileTxBytes();
            long mobileRxBytes = TrafficStats.getMobileRxBytes();
            long mobileTxBytes = TrafficStats.getMobileTxBytes();
            if (f182362c < 0) {
                f182362c = mobileTxBytes;
            }
            if (f182363d < 0) {
                f182363d = mobileRxBytes;
            }
            if (f182364e < 0) {
                f182364e = totalTxBytes;
            }
            if (f182365f < 0) {
                f182365f = totalRxBytes;
            }
            int i17 = ((totalRxBytes - f182365f) > 0L ? 1 : ((totalRxBytes - f182365f) == 0L ? 0 : -1));
            int i18 = ((totalTxBytes - f182364e) > 0L ? 1 : ((totalTxBytes - f182364e) == 0L ? 0 : -1));
            long j18 = f182362c;
            f182370k = mobileTxBytes >= j18 ? mobileTxBytes - j18 : 0L;
            long j19 = f182363d;
            f182371l = mobileRxBytes >= j19 ? mobileRxBytes - j19 : 0L;
            long j26 = f182364e;
            f182372m = totalTxBytes >= j26 ? totalTxBytes - j26 : 0L;
            long j27 = f182365f;
            f182373n = totalRxBytes >= j27 ? totalRxBytes - j27 : 0L;
            m2.i("MicroMsg.SDK.TrafficStats", String.format("updateNSm device traffic detail: lastWifi Tx/Rx=%d/%d, lastMobile Tx/Rx=%d/%d, newWifi Tx/Rx=%d/%d, newMobile Tx/Rx=%d/%d, wifi Tx/Rx=%d/%d, mobile Tx/Rx=%d/%d", Long.valueOf(j26), Long.valueOf(f182365f), Long.valueOf(f182362c), Long.valueOf(f182363d), Long.valueOf(totalTxBytes), Long.valueOf(totalRxBytes), Long.valueOf(mobileTxBytes), Long.valueOf(mobileRxBytes), Long.valueOf(f182372m), Long.valueOf(f182373n), Long.valueOf(f182370k), Long.valueOf(f182371l)));
            f182362c = mobileTxBytes;
            f182363d = mobileRxBytes;
            f182364e = totalTxBytes;
            f182365f = totalRxBytes;
            if (f182367h < 0) {
                f182367h = rxBytes2;
            }
            if (f182366g < 0) {
                f182366g = txBytes2;
            }
            if (f182369j < 0) {
                f182369j = j16;
            }
            if (f182368i < 0) {
                f182368i = j17;
            }
            long j28 = f182366g;
            f182374o = txBytes2 >= j28 ? txBytes2 - j28 : 0L;
            long j29 = f182367h;
            f182375p = rxBytes2 >= j29 ? rxBytes2 - j29 : 0L;
            long j36 = f182368i;
            f182376q = j17 >= j36 ? j17 - j36 : 0L;
            long j37 = f182369j;
            f182377r = j16 >= j37 ? j16 - j37 : 0L;
            m2.i("MicroMsg.SDK.TrafficStats", String.format("updateNSm wechat traffic detail: lastWxWifi Tx/Rx=%d/%d, lastWxMobile Tx/Rx=%d/%d, newWxWifi Tx/Rx=%d/%d, newWxMobile Tx/Rx=%d/%d, wxWifi Tx/Rx=%d/%d, wxMobile Tx/Rx=%d/%d", Long.valueOf(j36), Long.valueOf(f182369j), Long.valueOf(f182366g), Long.valueOf(f182367h), Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(txBytes2), Long.valueOf(rxBytes2), Long.valueOf(f182376q), Long.valueOf(f182377r), Long.valueOf(f182374o), Long.valueOf(f182375p)));
            f182366g = txBytes2;
            f182367h = rxBytes2;
            f182368i = j17;
            f182369j = j16;
            f182379t = f182379t + f182375p + f182377r;
            m2.j("MicroMsg.SDK.TrafficStats", "updateNSm lastUpdateTime=%d, currentTime=%d", Long.valueOf(f182378s), Long.valueOf(System.currentTimeMillis()));
            m2.j("MicroMsg.SDK.TrafficStats", "updateNSm current system traffic: wifi rx/tx=%d/%d, mobile rx/tx=%d/%d, wxWifi rx/tx=%d/%d wxMobile rx/tx=%d/%d totalWxRx:=%d", Long.valueOf(f182373n), Long.valueOf(f182372m), Long.valueOf(f182371l), Long.valueOf(f182370k), Long.valueOf(f182377r), Long.valueOf(f182376q), Long.valueOf(f182375p), Long.valueOf(f182374o), Long.valueOf(f182379t));
            f182378s = System.currentTimeMillis();
        } catch (RemoteException e16) {
            e = e16;
            m2.n("MicroMsg.SDK.TrafficStats", e, "Failed retrieving NsmTrafficStats.", new Object[0]);
            c();
        } catch (IllegalStateException e17) {
            e = e17;
            m2.n("MicroMsg.SDK.TrafficStats", e, "Failed retrieving NsmTrafficStats.", new Object[0]);
            c();
        } catch (NullPointerException e18) {
            m2.n("MicroMsg.SDK.TrafficStats", e18, "!!!Failed retrieving NsmTrafficStats.", new Object[0]);
            c();
        } catch (SecurityException e19) {
            e = e19;
            m2.n("MicroMsg.SDK.TrafficStats", e, "Failed retrieving NsmTrafficStats.", new Object[0]);
            c();
        } catch (Throwable th6) {
            m2.n("MicroMsg.SDK.TrafficStats", th6, "!!! critical error.", new Object[0]);
            c();
        }
    }
}
