package wq1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.l;
import ql3.f;
import wq4.y14;
import xq1.g;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f394273a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f394274b = new LinkedHashMap();

    public b(int i16) {
        this.f394273a = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r6, wq4.y14 r8, int r9, boolean r10) {
        /*
            r5 = this;
            java.lang.String r0 = "repetition add item localId = ["
            xq1.g r1 = xq1.g.f426907a
            int r2 = r5.f394273a
            java.lang.String r2 = r1.d(r2, r8)
            if (r2 != 0) goto Lf
            java.lang.String r2 = ""
        Lf:
            java.lang.String r8 = r8.f414830f
            if (r8 == 0) goto L63
            int r3 = r8.hashCode()
            r4 = 3198(0xc7e, float:4.481E-42)
            if (r3 == r4) goto L53
            r4 = 1247773742(0x4a5f842e, float:3662091.5)
            if (r3 == r4) goto L43
            r4 = 1544803905(0x5c13d641, float:1.6644958E17)
            if (r3 == r4) goto L34
            r4 = 1585146952(0x5e7b6c48, float:4.5292336E18)
            if (r3 == r4) goto L2b
            goto L63
        L2b:
            java.lang.String r3 = "abnormal"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L4d
            goto L63
        L34:
            java.lang.String r3 = "default"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L3d
            goto L63
        L3d:
            r3 = 21
            r5.e(r3, r9)
            goto L63
        L43:
            java.lang.String r3 = "send_err"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L4d
            goto L63
        L4d:
            r3 = 26
            r5.e(r3, r9)
            goto L63
        L53:
            java.lang.String r3 = "db"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L5c
            goto L63
        L5c:
            if (r10 == 0) goto L63
            r3 = 31
            r5.e(r3, r9)
        L63:
            java.util.Map r9 = r5.f394274b
            monitor-enter(r9)
            java.lang.String r3 = "history"
            boolean r3 = kotlin.jvm.internal.o.b(r8, r3)     // Catch: java.lang.Throwable -> Lc4
            if (r3 != 0) goto Lc2
            if (r10 != 0) goto Lc2
            java.util.Map r10 = r5.f394274b     // Catch: java.lang.Throwable -> Lc4
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Lc4
            boolean r10 = r10.containsKey(r3)     // Catch: java.lang.Throwable -> Lc4
            if (r10 != 0) goto L96
            java.util.Map r10 = r5.f394274b     // Catch: java.lang.Throwable -> Lc4
            java.lang.Long r0 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Lc4
            wq1.a r1 = new wq1.a     // Catch: java.lang.Throwable -> Lc4
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> Lc4
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc4
            r1.f394270b = r6     // Catch: java.lang.Throwable -> Lc4
            kotlin.jvm.internal.o.d(r8)     // Catch: java.lang.Throwable -> Lc4
            r1.f394272d = r8     // Catch: java.lang.Throwable -> Lc4
            r10.put(r0, r1)     // Catch: java.lang.Throwable -> Lc4
            goto Lc2
        L96:
            ql3.f r10 = ql3.f.INSTANCE     // Catch: java.lang.Throwable -> Lc4
            r3 = 2007(0x7d7, float:2.812E-42)
            r4 = 41
            r10.s(r3, r4)     // Catch: java.lang.Throwable -> Lc4
            r10 = 6
            r1.l(r10, r2)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r10 = "MicroMsg.CgiEventObserveService"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc4
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r6 = "], dataSource = ["
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc4
            r1.append(r8)     // Catch: java.lang.Throwable -> Lc4
            r6 = 93
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> Lc4
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r10, r6, r7)     // Catch: java.lang.Throwable -> Lc4
        Lc2:
            monitor-exit(r9)
            return
        Lc4:
            r6 = move-exception
            monitor-exit(r9)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wq1.b.a(long, wq4.y14, int, boolean):void");
    }

    public void b(Long l16, c eventType, Object obj) {
        o.g(eventType, "eventType");
        f0 f0Var = null;
        f0 f0Var2 = null;
        f0 f0Var3 = null;
        switch (eventType.ordinal()) {
            case 0:
                if (l16 != null) {
                    long jLongValue = l16.longValue();
                    if ((obj instanceof l ? (l) obj : null) != null) {
                        l lVar = (l) obj;
                        a(jLongValue, (y14) lVar.f319907d, ((Number) lVar.f319908e).intValue(), false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (l16 != null) {
                    long jLongValue2 = l16.longValue();
                    if ((obj instanceof l ? (l) obj : null) != null) {
                        l lVar2 = (l) obj;
                        a(jLongValue2, (y14) lVar2.f319907d, ((Number) lVar2.f319908e).intValue(), true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (l16 != null) {
                    long jLongValue3 = l16.longValue();
                    synchronized (this.f394274b) {
                        a aVar = (a) ((LinkedHashMap) this.f394274b).get(Long.valueOf(jLongValue3));
                        if (aVar != null) {
                            if (!o.b(aVar.f394272d, "history")) {
                                aVar.f394271c = System.currentTimeMillis();
                                f0Var3 = f0.f319900a;
                            }
                        }
                        if (f0Var3 == null) {
                            f(3);
                        }
                    }
                    return;
                }
                return;
            case 3:
                if (l16 != null) {
                    long jLongValue4 = l16.longValue();
                    synchronized (this.f394274b) {
                        a aVar2 = (a) ((LinkedHashMap) this.f394274b).get(Long.valueOf(jLongValue4));
                        if (aVar2 != null) {
                            if (!o.b(aVar2.f394272d, "history")) {
                                if (aVar2.f394271c > 0) {
                                    long jCurrentTimeMillis = System.currentTimeMillis() - aVar2.f394271c;
                                    c(16, jCurrentTimeMillis, aVar2.f394269a);
                                    aVar2.f394271c = 0L;
                                    long j16 = jCurrentTimeMillis / 1000;
                                }
                                f0Var2 = f0.f319900a;
                            }
                        }
                        if (f0Var2 == null) {
                            f(4);
                        }
                    }
                    return;
                }
                return;
            case 4:
                if (l16 != null) {
                    long jLongValue5 = l16.longValue();
                    synchronized (this.f394274b) {
                        a aVar3 = (a) ((LinkedHashMap) this.f394274b).get(Long.valueOf(jLongValue5));
                        if (aVar3 != null) {
                            if (!o.b(aVar3.f394272d, "history") && aVar3.f394270b > 0) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - aVar3.f394270b;
                                c(11, jCurrentTimeMillis2, aVar3.f394269a);
                                long j17 = jCurrentTimeMillis2 / 1000;
                                aVar3.f394270b = 0L;
                            }
                            f0Var = f0.f319900a;
                        }
                        if (f0Var == null) {
                            f(5);
                        }
                    }
                    return;
                }
                return;
            case 5:
                d(39);
                return;
            case 6:
                d(40);
                return;
            case 7:
                d(38);
                return;
            case 8:
                d(103);
                return;
            case 9:
                d(102);
                return;
            case 10:
                f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 36);
                g.f426907a.l(1, "");
                return;
            case 11:
                f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 37);
                g.f426907a.l(2, "");
                return;
            case 12:
                d(101);
                return;
            case 13:
                d(104);
                return;
            case 14:
                Long l17 = obj instanceof Long ? (Long) obj : null;
                if (l17 != null) {
                    l17.longValue();
                    return;
                }
                return;
            case 15:
                d(43);
                return;
            case 16:
                d(44);
                return;
            default:
                return;
        }
    }

    public final void c(int i16, long j16, String str) {
        long j17 = j16 / 1000;
        boolean z16 = false;
        if (0 <= j17 && j17 < 2) {
            z16 = true;
        }
        if (z16) {
            i16 += 0;
        } else if (j17 == 2) {
            i16++;
        } else if (j17 == 3) {
            i16 += 2;
        } else if (j17 == 4) {
            i16 += 3;
        } else if (j17 > 4) {
            i16 += 4;
        }
        f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, i16);
        if (j17 > 4) {
            m2.j("MicroMsg.CgiEventObserveService", str + "  total time = " + j17, null);
        }
    }

    public final void d(int i16) {
        f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, i16);
    }

    public final void e(int i16, int i17) {
        boolean z16 = false;
        if (1 <= i17 && i17 < 11) {
            i16 += 0;
        } else {
            if (11 <= i17 && i17 < 21) {
                i16++;
            } else {
                if (21 <= i17 && i17 < 51) {
                    i16 += 2;
                } else {
                    if (51 <= i17 && i17 < 101) {
                        z16 = true;
                    }
                    if (z16) {
                        i16 += 3;
                    } else if (i17 > 100) {
                        i16 += 4;
                    }
                }
            }
        }
        f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, i16);
    }

    public final void f(int i16) {
        f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 42);
        g.f426907a.l(i16, "");
    }
}
