package fk2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.al2;
import wq4.hu;
import wq4.nk2;

/* loaded from: classes15.dex */
public final class p1 {

    /* renamed from: b */
    public static long f230544b;

    /* renamed from: c */
    public static boolean f230545c;

    /* renamed from: d */
    public static ra f230546d;

    /* renamed from: a */
    public static final p1 f230543a = new p1();

    /* renamed from: e */
    public static final ConcurrentHashMap f230547e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentHashMap f230548f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ConcurrentHashMap f230549g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final HashSet f230550h = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    public static void o(p1 p1Var, int i16, boolean z16, al2 al2Var, boolean z17, long j16, boolean z18, int i17, Object obj) {
        nk2 nk2Var;
        if ((i17 & 4) != 0) {
            al2Var = null;
        }
        ?? r102 = z17;
        if ((i17 & 8) != 0) {
            r102 = 0;
        }
        long integer = 0;
        if ((i17 & 16) != 0) {
            j16 = 0;
        }
        if ((i17 & 32) != 0) {
            z18 = true;
        }
        l1 l1VarE = p1Var.e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (al2Var != null) {
                    String string = al2Var.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    l1VarE.C = string;
                    String string2 = al2Var.getString(2);
                    if (string2 == null) {
                        string2 = "";
                    }
                    l1VarE.D = string2;
                    l1VarE.E = al2Var.getInteger(5);
                }
                if (z16) {
                    if (l1VarE.f230425f <= 0 || l1VarE.f230432i0 != 1) {
                        long jC = kc.c();
                        l1VarE.f230425f = jC;
                        if (l1VarE.f230414J > 0) {
                            long j17 = l1VarE.f230423e;
                            if (j17 > 0) {
                                integer = jC - j17;
                            }
                        }
                        l1VarE.f230434j0 = integer;
                        return;
                    }
                    long jC2 = kc.c();
                    l1VarE.f230427g = jC2;
                    if (l1VarE.f230414J > 0) {
                        long j18 = l1VarE.f230423e;
                        if (j18 > 0) {
                            integer = jC2 - j18;
                        }
                    }
                    l1VarE.f230434j0 = integer;
                    return;
                }
                l1VarE.f230417b = true;
                l1VarE.f230439m = kc.c();
                l1VarE.G = 1L;
                l1VarE.T = r102;
                l1VarE.f230442n0 = j16;
                if (l1VarE.f230422d0 == 0) {
                    l1VarE.f230422d0 = 1;
                    l1VarE.f230424e0 = 1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "notifyLoadingStatus: loading end, tabType=" + i16 + ", pullType=" + l1VarE.H + ", commentScene=" + l1VarE.E + ", cgiType=" + l1VarE.F + ", firstVideoFeedId=" + ah0.v.t(j16) + ", firstFeedIsPhoto=" + ((boolean) r102) + ", needRecordVideoPlay=" + z18, null);
                p1 p1Var2 = f230543a;
                if ((i16 == 4 || i16 == 3 || i16 == 1 || i16 == 35) && z18 && r102 == 0) {
                    ConcurrentHashMap concurrentHashMap = f230549g;
                    l1 l1Var = (l1) concurrentHashMap.get(Integer.valueOf(i16));
                    if (l1Var != null) {
                        if (p1Var2.g(l1Var.F) && l1Var.f230448s == 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "cacheLateReportData: abnormal report, cgiType=5", null);
                            l1Var.f230448s = kc.c();
                        }
                        p1Var2.u(l1Var, i16);
                    }
                    concurrentHashMap.put(Integer.valueOf(i16), l1VarE);
                    return;
                }
                if (l1VarE.X == 1 || p1Var2.g(l1VarE.F)) {
                    long j19 = f230544b;
                    if (j19 > 0) {
                        l1VarE.f230421d = j19;
                        long jC3 = kc.c();
                        l1VarE.f230423e = jC3;
                        f230544b = 0L;
                        l1VarE.f230414J = jC3 - l1VarE.f230421d;
                        boolean z19 = f230545c;
                        l1VarE.U = z19 ? 1 : 0;
                        if (z19) {
                            ra raVar = f230546d;
                            l1VarE.f230416a0 = raVar != null ? raVar.field_ctrType : 0L;
                            String str = raVar != null ? raVar.field_tipsId : null;
                            l1VarE.Z = str != null ? str : "";
                            if (raVar != null && (nk2Var = raVar.N) != null) {
                                integer = nk2Var.getInteger(22);
                            }
                            l1VarE.f230418b0 = integer;
                        }
                        f230546d = null;
                        f230545c = false;
                    }
                }
                p1Var2.u(l1VarE, i16);
            }
        }
    }

    public static void t(p1 p1Var, int i16, int i17, al2 al2Var, long j16, boolean z16, int i18, Object obj) {
        long j17 = (i18 & 8) != 0 ? 0L : j16;
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        p1Var.getClass();
        oh5.f0 f0Var = null;
        if (!(i17 == 0 || i17 == 1 || i17 == 2) || al2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "prepare: not support to report tabType = " + i16 + ", contextObj = " + al2Var, null);
            return;
        }
        l1 l1VarE = p1Var.e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (l1VarE.f230432i0 == 1 && !l1VarE.f230419c && i17 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "prepare: remove duplicate enter report", null);
                    return;
                }
                l1 l1Var = (l1VarE.f230437l > 0L ? 1 : (l1VarE.f230437l == 0L ? 0 : -1)) == 0 && (l1VarE.G > 2L ? 1 : (l1VarE.G == 2L ? 0 : -1)) == 0 ? l1VarE : null;
                p1 p1Var2 = f230543a;
                if (l1Var != null) {
                    p1Var2.h(i16, false);
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    l1VarE.f230417b = true;
                    p1Var2.u(l1VarE, i16);
                }
            }
        }
        l1 l1VarE2 = p1Var.e(i16);
        if (l1VarE2 != null) {
            l1VarE2.f230415a = true;
            l1VarE2.H = i17;
            String string = al2Var.getString(0);
            if (string == null) {
                string = "";
            }
            l1VarE2.C = string;
            String string2 = al2Var.getString(2);
            l1VarE2.D = string2 != null ? string2 : "";
            l1VarE2.E = al2Var.getInteger(5);
            l1VarE2.F = j17;
            l1VarE2.B = z17;
        }
    }

    public final void a(int i16, int i17) {
        l1 l1VarE;
        if (i17 > 0 && (l1VarE = e(i16)) != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                l1VarE.Y += i17;
            }
        }
    }

    public final void b(int i16) {
        nk2 nk2Var;
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            long j16 = f230544b;
            long integer = 0;
            if (j16 > 0) {
                l1VarE.f230421d = j16;
                Long l16 = (Long) f230548f.get(Integer.valueOf(i16));
                long jLongValue = l16 == null ? 0L : l16.longValue();
                l1VarE.f230423e = jLongValue;
                f230544b = 0L;
                l1VarE.f230414J = jLongValue > 0 ? jLongValue - l1VarE.f230421d : 0L;
                boolean z16 = f230545c;
                l1VarE.U = z16 ? 1 : 0;
                if (z16) {
                    ra raVar = f230546d;
                    l1VarE.f230416a0 = raVar != null ? raVar.field_ctrType : 0L;
                    String str = raVar != null ? raVar.field_tipsId : null;
                    if (str == null) {
                        str = "";
                    }
                    l1VarE.Z = str;
                    ra raVar2 = f230546d;
                    if (raVar2 != null && (nk2Var = raVar2.N) != null) {
                        integer = nk2Var.getInteger(22);
                    }
                    l1VarE.f230418b0 = integer;
                }
                f230546d = null;
                f230545c = false;
            }
        }
    }

    public final void c() {
        f230544b = 0L;
        f230545c = false;
        f230546d = null;
    }

    public final void d() {
        f230544b = kc.c();
        ((v00.u) ((y00.o0) bv4.n0.c(y00.o0.class))).f377693d = System.currentTimeMillis();
    }

    public final l1 e(int i16) {
        boolean z16 = true;
        if (i16 != 4 && i16 != 3 && i16 != 1 && i16 != 35 && i16 != 2 && i16 != 6 && i16 != 5 && i16 != 7 && i16 != 8 && i16 != 9) {
            z16 = false;
        }
        if (!z16) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = f230547e;
        l1 l1Var = (l1) concurrentHashMap.get(Integer.valueOf(i16));
        if (l1Var != null && !l1Var.f230417b) {
            return l1Var;
        }
        l1 l1Var2 = new l1();
        l1Var2.I = i16;
        concurrentHashMap.put(Integer.valueOf(i16), l1Var2);
        return l1Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ac A[Catch: all -> 0x0371, TryCatch #0 {, blocks: (B:100:0x0008, B:101:0x000c, B:103:0x0012, B:107:0x0026, B:111:0x0052, B:113:0x0060, B:119:0x0070, B:122:0x0075, B:128:0x0085, B:129:0x0087, B:131:0x0099, B:133:0x009f, B:137:0x00a9, B:142:0x00b5, B:151:0x00cf, B:155:0x00d9, B:169:0x0109, B:156:0x00de, B:158:0x00e2, B:160:0x00e8, B:162:0x00ee, B:166:0x0101, B:145:0x00c3, B:138:0x00ac, B:170:0x0110, B:172:0x0184, B:177:0x01b9, B:179:0x01be, B:180:0x0274, B:174:0x0188, B:176:0x0198, B:110:0x004f, B:181:0x036a), top: B:187:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00de A[Catch: all -> 0x0371, TryCatch #0 {, blocks: (B:100:0x0008, B:101:0x000c, B:103:0x0012, B:107:0x0026, B:111:0x0052, B:113:0x0060, B:119:0x0070, B:122:0x0075, B:128:0x0085, B:129:0x0087, B:131:0x0099, B:133:0x009f, B:137:0x00a9, B:142:0x00b5, B:151:0x00cf, B:155:0x00d9, B:169:0x0109, B:156:0x00de, B:158:0x00e2, B:160:0x00e8, B:162:0x00ee, B:166:0x0101, B:145:0x00c3, B:138:0x00ac, B:170:0x0110, B:172:0x0184, B:177:0x01b9, B:179:0x01be, B:180:0x0274, B:174:0x0188, B:176:0x0198, B:110:0x004f, B:181:0x036a), top: B:187:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f() {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.p1.f():java.util.List");
    }

    public final boolean g(long j16) {
        return j16 == 5 || j16 == 6;
    }

    public final void h(int i16, boolean z16) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (z16) {
                    l1VarE.f230437l = 0L;
                    return;
                }
                if (l1VarE.f230437l <= 0 || l1VarE.f230432i0 != 1) {
                    l1VarE.f230437l = kc.c();
                    if (l1VarE.G == 2) {
                        l1VarE.f230417b = true;
                        l1VarE.f230419c = false;
                        f230543a.u(l1VarE, i16);
                    }
                }
            }
        }
    }

    public final void i(int i16, String tag, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        l1 l1Var = (l1) f230549g.get(Integer.valueOf(i16));
        if (l1Var != null) {
            long j17 = l1Var.f230442n0;
            if (!(j17 == 0 || j17 == j16 || l1Var.f230445p == 0)) {
                l1Var = null;
            }
            if (l1Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "notifyDecodeStart: " + tag + ", feedId=" + ah0.v.t(j16) + ", checkVideoPreload=" + z16 + ", usePreloadCache=" + l1Var.W + ", cgiType=" + l1Var.F + ", videoDecodeStart=" + l1Var.f230446q, null);
                if (!z16 || ((l1Var.W == 1 && l1Var.f230446q == 0) || (f230543a.g(l1Var.F) && l1Var.f230446q == 0))) {
                    l1Var.f230446q = kc.c();
                }
            }
        }
    }

    public final void j(int i16, boolean z16) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE == null || l1VarE.f230422d0 != 0) {
                return;
            }
            l1VarE.f230422d0 = z16 ? 3 : 4;
            l1VarE.f230424e0 = 4;
            if (l1VarE.f230428g0 == 0) {
                l1VarE.f230428g0 = l1VarE.f230426f0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "notifyFinishScene " + i16 + ' ' + z16 + " switchCommentScene:" + l1VarE.f230428g0, null);
        }
    }

    public final void k(int i16) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                l1VarE.f230453x = kc.c();
            }
        }
    }

    public final void l(int i16, boolean z16, boolean z17, boolean z18) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            int i17 = 1;
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (!z16) {
                    l1VarE.f230450u = kc.c();
                    return;
                }
                l1VarE.f230449t = kc.c();
                if (z17 && z18) {
                    i17 = 3;
                } else if (!z17) {
                    i17 = 2;
                }
                l1VarE.f230420c0 = i17;
            }
        }
    }

    public final void m(int i16, boolean z16) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (z16) {
                    l1VarE.f230451v = kc.c();
                } else {
                    l1VarE.f230452w = kc.c();
                }
            }
        }
    }

    public final void n(int i16, boolean z16) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (!z16) {
                    l1VarE.f230435k = kc.c();
                } else {
                    l1VarE.f230433j = kc.c();
                    l1VarE.F = l1VarE.F == 0 ? 2L : 3L;
                }
            }
        }
    }

    public final void p(int i16, boolean z16, com.tencent.mm.protobuf.g gVar, hu huVar) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (z16) {
                    l1VarE.f230429h = kc.c();
                    l1VarE.F = 1L;
                } else {
                    l1VarE.f230431i = kc.c();
                    l1VarE.f230444o0 = huVar;
                    l1VarE.A = gVar;
                }
            }
        }
    }

    public final void q(int i16, int i17) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE == null || l1VarE.f230426f0 != 0) {
                return;
            }
            l1VarE.f230426f0 = i17;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "notifySwitchPageSceneOnNoFinish " + i16 + ' ' + i17, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(int r16, com.tencent.mm.protobuf.g r17, java.lang.String r18, wq4.hu r19, boolean r20, boolean r21) {
        /*
            r15 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            java.lang.String r0 = "preloadMediaId"
            kotlin.jvm.internal.o.g(r7, r0)
            fk2.l1 r0 = r15.e(r16)
            if (r0 == 0) goto Lc5
            boolean r1 = r0.f230415a
            r11 = 0
            r12 = 1
            if (r1 == 0) goto L23
            boolean r1 = r0.f230417b
            if (r1 != 0) goto L23
            int r1 = r0.f230432i0
            if (r1 != 0) goto L23
            r1 = r12
            goto L24
        L23:
            r1 = r11
        L24:
            r13 = 0
            if (r1 == 0) goto L29
            r14 = r0
            goto L2a
        L29:
            r14 = r13
        L2a:
            if (r14 == 0) goto Lc5
            long r0 = r14.F
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L3e
            long r0 = nt0.kc.c()
            r14.f230431i = r0
            r0 = 2
            r14.W = r0
            goto L84
        L3e:
            r14.W = r12
            if (r9 != 0) goto L84
            int r0 = r18.length()
            if (r0 <= 0) goto L4a
            r0 = r12
            goto L4b
        L4a:
            r0 = r11
        L4b:
            if (r0 == 0) goto L84
            java.lang.Class<dz0.pa> r0 = dz0.pa.class
            bv4.m r0 = bv4.n0.c(r0)
            dz0.pa r0 = (dz0.pa) r0
            dz0.d2 r0 = (dz0.d2) r0
            r0.getClass()
            dl2.w r0 = dl2.w.f214876a
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 14
            r6 = 0
            r1 = r18
            sf2.d3 r0 = dl2.w.c(r0, r1, r2, r3, r4, r5, r6)
            boolean r0 = r0.L0()
            if (r0 != 0) goto L7e
            oe2.p4 r0 = cj2.f.f24071c
            if (r0 == 0) goto L77
            java.lang.String r0 = r0.m()
            goto L78
        L77:
            r0 = r13
        L78:
            boolean r0 = kotlin.jvm.internal.o.b(r7, r0)
            if (r0 == 0) goto L7f
        L7e:
            r11 = r12
        L7f:
            if (r11 != 0) goto L84
            r0 = 3
            r14.W = r0
        L84:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "notifyUsePreloadCache: usePreloadCache="
            r0.<init>(r1)
            int r1 = r14.W
            r0.append(r1)
            java.lang.String r1 = ", tabType="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ", preloadMediaId="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", isFirstFeedPhoto="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", showCacheWithoutRefresh="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.FinderLoadingTimeReporter"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r13)
            r0 = r17
            r14.A = r0
            if (r8 == 0) goto Lc3
            r14.f230444o0 = r8
        Lc3:
            r14.X = r10
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.p1.r(int, com.tencent.mm.protobuf.g, java.lang.String, wq4.hu, boolean, boolean):void");
    }

    public final void s(int i16) {
        nk2 nk2Var;
        Integer numValueOf = Integer.valueOf(i16);
        ConcurrentHashMap concurrentHashMap = f230548f;
        concurrentHashMap.put(numValueOf, Long.valueOf(kc.c()));
        l1 l1Var = (l1) f230549g.get(Integer.valueOf(i16));
        if (l1Var != null) {
            if (l1Var.X == 1 || f230543a.g(l1Var.F)) {
                long j16 = f230544b;
                long integer = 0;
                if (j16 > 0) {
                    l1Var.f230421d = j16;
                    Long l16 = (Long) concurrentHashMap.get(Integer.valueOf(i16));
                    long jLongValue = l16 == null ? 0L : l16.longValue();
                    l1Var.f230423e = jLongValue;
                    f230544b = 0L;
                    l1Var.f230414J = jLongValue > 0 ? jLongValue - l1Var.f230421d : 0L;
                    boolean z16 = f230545c;
                    l1Var.U = z16 ? 1 : 0;
                    if (z16) {
                        ra raVar = f230546d;
                        l1Var.f230416a0 = raVar != null ? raVar.field_ctrType : 0L;
                        String str = raVar != null ? raVar.field_tipsId : null;
                        if (str == null) {
                            str = "";
                        }
                        l1Var.Z = str;
                        ra raVar2 = f230546d;
                        if (raVar2 != null && (nk2Var = raVar2.N) != null) {
                            integer = nk2Var.getInteger(22);
                        }
                        l1Var.f230418b0 = integer;
                    }
                    f230546d = null;
                    f230545c = false;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:418:0x0312, code lost:
    
        if ((r6 == null || r6.length() == 0) != false) goto L542;
     */
    /* JADX WARN: Removed duplicated region for block: B:308:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x00c1 A[PHI: r11
  0x00c1: PHI (r11v41 long) = (r11v37 long), (r11v36 long) binds: [B:325:0x00bf, B:320:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(fk2.l1 r34, int r35) {
        /*
            Method dump skipped, instructions count: 1791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.p1.u(fk2.l1, int):void");
    }

    public final void v(int i16) {
        p1 p1Var = f230543a;
        ConcurrentHashMap concurrentHashMap = f230549g;
        if (i16 != -1) {
            l1 l1Var = (l1) concurrentHashMap.get(Integer.valueOf(i16));
            if (l1Var != null) {
                p1Var.u(l1Var, i16);
            }
            concurrentHashMap.remove(Integer.valueOf(i16));
            return;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            p1Var.u((l1) entry.getValue(), ((Number) entry.getKey()).intValue());
        }
        concurrentHashMap.clear();
    }

    public final void w(int i16, al2 al2Var) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (al2Var != null) {
                    String string = al2Var.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    l1VarE.C = string;
                    String string2 = al2Var.getString(2);
                    l1VarE.D = string2 != null ? string2 : "";
                    l1VarE.E = al2Var.getInteger(5);
                }
                l1VarE.f230417b = true;
                long jC = kc.c();
                l1VarE.f230439m = jC;
                if (l1VarE.f230429h > 0 && l1VarE.f230431i == 0) {
                    l1VarE.f230431i = jC;
                }
                if (l1VarE.f230433j > 0 && l1VarE.f230435k == 0) {
                    l1VarE.f230435k = jC;
                }
                l1VarE.G = 3L;
                l1VarE.f230424e0 = 3;
                f230543a.u(l1VarE, i16);
            }
        }
    }

    public final void x(int i16, al2 al2Var) {
        l1 l1VarE = e(i16);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                if (al2Var != null) {
                    String string = al2Var.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    l1VarE.C = string;
                    String string2 = al2Var.getString(2);
                    l1VarE.D = string2 != null ? string2 : "";
                    l1VarE.E = al2Var.getInteger(5);
                }
                if (l1VarE.G != 0) {
                    return;
                }
                long jC = kc.c();
                l1VarE.f230439m = jC;
                l1VarE.S = 3;
                if (l1VarE.f230429h > 0 && l1VarE.f230431i == 0) {
                    l1VarE.f230431i = jC;
                    l1VarE.S = 1;
                }
                if (l1VarE.f230433j > 0 && l1VarE.f230435k == 0) {
                    l1VarE.f230435k = jC;
                    l1VarE.S = 2;
                }
                l1VarE.f230422d0 = 2;
                l1VarE.f230424e0 = 2;
                l1VarE.G = 2L;
                l1VarE.f230417b = true;
                f230543a.u(l1VarE, i16);
            }
        }
    }
}
