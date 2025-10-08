package com.tencent.mm.sdk.platformtools;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class f5 {

    /* renamed from: a */
    public final boolean f182066a;

    /* renamed from: b */
    public final boolean f182067b;

    /* renamed from: c */
    public final boolean f182068c;

    /* renamed from: d */
    public final boolean[] f182069d;

    /* renamed from: e */
    public final String f182070e;

    /* renamed from: f */
    public SharedPreferences f182071f;

    /* renamed from: g */
    public final Map f182072g;

    /* renamed from: h */
    public final long f182073h;

    /* renamed from: i */
    public final byte[] f182074i;

    /* renamed from: j */
    public volatile boolean f182075j;

    public f5(String str, long j16, boolean z16, boolean z17) {
        this(str, j16, z16, z17, false);
    }

    public final synchronized void a() {
        if (this.f182071f != null) {
            return;
        }
        try {
            this.f182071f = r4.L(this.f182070e);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PeriodRecorder", th6, "exception happened.", new Object[0]);
            try {
                this.f182071f = a3.f181960a.getSharedPreferences(this.f182070e, 4);
            } catch (Throwable th7) {
                m2.n("MicroMsg.PeriodRecorder", th7, "fail to get sharedpreferences, disable PeriodRecorder.", new Object[0]);
                this.f182071f = null;
            }
        }
        SharedPreferences sharedPreferences = this.f182071f;
        if (sharedPreferences != null && this.f182068c && sharedPreferences.getInt("ik_last_client_version", 0) != z.f182623h) {
            m2.j("MicroMsg.PeriodRecorder", "Client version changed, reset all keys in '%s'", this.f182070e);
            synchronized (this.f182069d) {
                if (!this.f182069d[0]) {
                    this.f182071f.edit().clear().putInt("ik_last_client_version", z.f182623h).apply();
                    this.f182069d[0] = true;
                }
            }
        }
    }

    public synchronized boolean b(String str) {
        a();
        boolean z16 = false;
        if (this.f182071f == null) {
            m2.s("MicroMsg.PeriodRecorder", "PeriodRecorder is disabled.", null);
            return false;
        }
        if (str == null) {
            throw new IllegalArgumentException("key is null.");
        }
        c();
        long jCurrentTimeMillis = this.f182066a ? System.currentTimeMillis() : SystemClock.elapsedRealtime();
        String strConcat = "ek_".concat(str);
        if (!((ConcurrentHashMap) this.f182072g).containsKey(strConcat)) {
            ((ConcurrentHashMap) this.f182072g).put(strConcat, Long.valueOf(jCurrentTimeMillis));
            this.f182071f.edit().putLong(strConcat, jCurrentTimeMillis).apply();
            return this.f182067b;
        }
        long jLongValue = ((Long) ((ConcurrentHashMap) this.f182072g).get(strConcat)).longValue();
        if (jCurrentTimeMillis < jLongValue) {
            if (this.f182066a) {
                ((ConcurrentHashMap) this.f182072g).put(strConcat, Long.valueOf(jCurrentTimeMillis));
                this.f182071f.edit().putLong(strConcat, jCurrentTimeMillis).apply();
            } else {
                long j16 = this.f182073h;
                if ((jLongValue % j16) + jCurrentTimeMillis > j16) {
                    z16 = true;
                }
            }
        } else if (jCurrentTimeMillis - jLongValue > this.f182073h) {
            z16 = true;
        }
        if (z16) {
            ((ConcurrentHashMap) this.f182072g).put(strConcat, Long.valueOf(jCurrentTimeMillis));
            this.f182071f.edit().putLong(strConcat, jCurrentTimeMillis).apply();
        }
        return z16;
    }

    public final void c() {
        SharedPreferences sharedPreferences;
        synchronized (this.f182074i) {
            if (!this.f182075j && (sharedPreferences = this.f182071f) != null) {
                if (sharedPreferences instanceof r4) {
                    String[] strArrB = ((r4) sharedPreferences).b();
                    if (strArrB == null) {
                        return;
                    }
                    for (String str : strArrB) {
                        if (str.startsWith("ek_")) {
                            try {
                                long j16 = this.f182071f.getLong(str, 0L);
                                if (j16 != 0) {
                                    ((ConcurrentHashMap) this.f182072g).put(str, Long.valueOf(j16));
                                }
                            } catch (Throwable th6) {
                                m2.n("MicroMsg.PeriodRecorder", th6, "exception occurred.", new Object[0]);
                            }
                        }
                    }
                } else {
                    Map<String, ?> all = sharedPreferences.getAll();
                    if (all == null) {
                        return;
                    }
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        if (key.startsWith("ek_")) {
                            Object value = entry.getValue();
                            if (value instanceof Long) {
                                ((ConcurrentHashMap) this.f182072g).put(key, (Long) value);
                            }
                        }
                    }
                }
                this.f182075j = true;
            }
        }
    }

    public f5(String str, long j16, boolean z16, boolean z17, boolean z18) {
        this.f182069d = new boolean[]{false};
        this.f182073h = 0L;
        this.f182074i = new byte[0];
        this.f182075j = false;
        if (str == null) {
            throw new IllegalArgumentException("scene is null.");
        }
        this.f182066a = z16;
        StringBuilder sb6 = new StringBuilder("prm_");
        sb6.append(str);
        sb6.append("_");
        sb6.append(j16);
        sb6.append(z16 ? "_c" : "");
        this.f182070e = sb6.toString();
        this.f182072g = new ConcurrentHashMap(20);
        this.f182073h = j16;
        this.f182067b = z17;
        this.f182068c = z18;
    }
}
