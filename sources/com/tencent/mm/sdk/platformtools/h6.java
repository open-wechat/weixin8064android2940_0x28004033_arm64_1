package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class h6 {

    /* renamed from: a */
    public static final h6 f182120a = new h6();

    /* renamed from: b */
    public static final HashMap f182121b = new HashMap();

    /* renamed from: c */
    public static long f182122c = 200;

    /* renamed from: d */
    public static long f182123d = 1000;

    /* renamed from: e */
    public static boolean f182124e = true;

    /* JADX WARN: Removed duplicated region for block: B:49:0x0040 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(com.tencent.mm.sdk.platformtools.h6 r6, int r7) {
        /*
            monitor-enter(r6)
            boolean r0 = com.tencent.mm.sdk.platformtools.h6.f182124e     // Catch: java.lang.Throwable -> L42
            r1 = 0
            if (r0 != 0) goto L8
            monitor-exit(r6)
            goto L41
        L8:
            java.util.HashMap r0 = com.tencent.mm.sdk.platformtools.h6.f182121b     // Catch: java.lang.Throwable -> L42
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L42
            boolean r2 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L40
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r7 = r0.get(r7)     // Catch: java.lang.Throwable -> L42
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L42
            if (r7 != 0) goto L26
            r2 = -1
            java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L42
        L26:
            long r2 = r7.longValue()     // Catch: java.lang.Throwable -> L42
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L40
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L42
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L42
            long r4 = r4 - r2
            long r2 = com.tencent.mm.sdk.platformtools.h6.f182122c     // Catch: java.lang.Throwable -> L42
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 > 0) goto L3e
            r1 = 1
        L3e:
            monitor-exit(r6)
            goto L41
        L40:
            monitor-exit(r6)
        L41:
            return r1
        L42:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.h6.a(com.tencent.mm.sdk.platformtools.h6, int):boolean");
    }

    public static final void b(h6 h6Var, int i16) {
        synchronized (h6Var) {
            if (f182124e) {
                m2.j("MicroMsg.PlaySoundNew", "updateAssetPlayTime:" + i16, null);
                Integer numValueOf = Integer.valueOf(i16);
                HashMap map = f182121b;
                boolean z16 = x8.f182599a;
                map.put(numValueOf, Long.valueOf(SystemClock.elapsedRealtime()));
                h6Var.c();
            }
        }
    }

    public static final void d(Context context, int i16, b6 speakeron, boolean z16, a6 a6Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(speakeron, "speakeron");
        e(context, i16, speakeron, -1, z16, a6Var);
    }

    public static final void e(Context context, int i16, b6 speakeron, int i17, boolean z16, a6 a6Var) {
        kotlin.jvm.internal.o.g(speakeron, "speakeron");
        if (context == null) {
            m2.e("MicroMsg.PlaySoundNew", "play Err context:%s pathId:%d speekeron:%s looping:%b listener:%s", context, Integer.valueOf(i16), speakeron, Boolean.valueOf(z16), a6Var);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new g6(context, i16, speakeron, i17, z16, a6Var));
    }

    public final void c() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = f182121b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (jElapsedRealtime - ((Number) entry.getValue()).longValue() >= f182123d) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        if (!setKeySet.isEmpty()) {
            Iterator it5 = setKeySet.iterator();
            while (it5.hasNext()) {
                int iIntValue = ((Number) it5.next()).intValue();
                m2.j("MicroMsg.PlaySoundNew", "evictOutDateRateControlInfo:" + iIntValue, null);
                map.remove(Integer.valueOf(iIntValue));
            }
        }
    }
}
