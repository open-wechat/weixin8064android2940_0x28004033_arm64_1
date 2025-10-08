package nh;

import android.content.Context;
import android.os.health.HealthStats;
import android.text.TextUtils;
import c70.y2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import fl0.r2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import yg.e3;
import yg.n3;
import yg.o2;

/* loaded from: classes11.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f311338a = true;

    /* renamed from: b, reason: collision with root package name */
    public static long f311339b;

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map a(java.lang.String r12, nh.p1 r13) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.u0.a(java.lang.String, nh.p1):java.util.Map");
    }

    public static Map b(dh.n1 n1Var, final bh.g gVar, final yg.c1 c1Var, final f4.a aVar) {
        if (c1Var != null) {
            c1Var.u(bh.g.class, new u0$$l());
        }
        final o0.a aVar2 = new o0.a() { // from class: nh.u0$$w
            @Override // o0.a
            public final Object apply(Object obj) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ((f4.a) obj).accept(linkedHashMap);
                f4.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.accept(linkedHashMap);
                }
                return linkedHashMap;
            }
        };
        return (Map) aVar2.apply(new f4.a() { // from class: nh.u0$$c0
            @Override // f4.a
            public final void accept(Object obj) {
                final String str;
                boolean z16;
                final String str2;
                final yg.c1 c1Var2 = c1Var;
                Map map = (Map) obj;
                final bh.g gVar2 = gVar;
                final double dDoubleValue = ((Double) gVar2.f15824g.f436542a).doubleValue();
                boolean z17 = dDoubleValue < 0.0d || ((Long) gVar2.f15854v.f436542a).longValue() < 0 || ((Long) gVar2.f15856w.f436542a).longValue() < 0;
                f4.a aVar3 = new f4.a() { // from class: nh.u0$$e0
                    @Override // f4.a
                    public final void accept(Object obj2) {
                        Map map2 = (Map) obj2;
                        bh.g gVar3 = gVar2;
                        map2.put("power", Double.valueOf(bh.i.p((((Long) gVar3.f15854v.f436542a).longValue() < 0 || ((Long) gVar3.f15856w.f436542a).longValue() < 0 || (((Long) gVar3.f15854v.f436542a).longValue() == 0 && ((Long) gVar3.f15856w.f436542a).longValue() == 0)) ? 0.0d : dDoubleValue, 2)));
                        map2.put("usr", gVar3.f15854v.f436542a);
                        map2.put("sys", gVar3.f15856w.f436542a);
                    }
                };
                o0.a aVar4 = aVar2;
                map.put("power-cpu", aVar4.apply(aVar3));
                final double dDoubleValue2 = ((Double) gVar2.f15850t.f436542a).doubleValue();
                if (dDoubleValue2 < 0.0d) {
                    z17 = true;
                }
                map.put("power-idle", aVar4.apply(new f4.a() { // from class: nh.u0$$h
                    @Override // f4.a
                    public final void accept(Object obj2) {
                        Map map2 = (Map) obj2;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue2, 2)));
                        bh.g gVar3 = gVar2;
                        map2.put("realMs", gVar3.f15858x.f436542a);
                        map2.put("upMs", gVar3.f15860y.f436542a);
                        map2.put("offRealMs", gVar3.f15862z.f436542a);
                        map2.put("offUpMs", gVar3.A.f436542a);
                    }
                }));
                final double dDoubleValue3 = ((Double) gVar2.f15826h.f436542a).doubleValue();
                boolean z18 = dDoubleValue3 < 0.0d ? true : z17;
                map.put("power-wakelock", aVar4.apply(new f4.a() { // from class: nh.u0$$i
                    @Override // f4.a
                    public final void accept(Object obj2) {
                        Map map2 = (Map) obj2;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue3, 2)));
                        bh.g gVar3 = gVar2;
                        map2.put("full", gVar3.f15816b0.f436542a);
                        map2.put("partial", gVar3.f15815a0.f436542a);
                        map2.put("window", gVar3.f15817c0.f436542a);
                        map2.put("draw", gVar3.f15819d0.f436542a);
                        map2.put("pidSum", gVar3.f15821e0.f436542a);
                    }
                }));
                Iterator it = Arrays.asList("power-mobile-radio", "power-mobile-controller", "power-mobile-packet", "power-mobile-statByte", "power-mobile-statPacket").iterator();
                final double d16 = 0.0d;
                while (true) {
                    if (!it.hasNext()) {
                        str = "";
                        break;
                    }
                    String str3 = (String) it.next();
                    Object obj2 = gVar2.f15822f.get(str3);
                    double dDoubleValue4 = obj2 instanceof Double ? ((Double) obj2).doubleValue() : 0.0d;
                    if (dDoubleValue4 > 0.0d) {
                        String strSubstring = str3.substring(str3.lastIndexOf("-") + 1);
                        m2.j("HealthStatsHelper", "estimate mobile: " + strSubstring, null);
                        d16 = dDoubleValue4;
                        str = strSubstring;
                        break;
                    }
                    d16 = dDoubleValue4;
                }
                map.put("power-mobile", aVar4.apply(new f4.a() { // from class: nh.u0$$j
                    @Override // f4.a
                    public final void accept(Object obj3) {
                        final Map map2 = (Map) obj3;
                        map2.put("power", Double.valueOf(bh.i.p(d16, 2)));
                        map2.put("type", str);
                        bh.g gVar3 = gVar2;
                        map2.put("radioActive", gVar3.C.f436542a);
                        map2.put("idleMs", gVar3.D.f436542a);
                        map2.put("rxMs", gVar3.E.f436542a);
                        map2.put("txMs", gVar3.F.f436542a);
                        map2.put("rxByte", gVar3.G.f436542a);
                        map2.put("txByte", gVar3.H.f436542a);
                        map2.put("rxPacket", gVar3.I.f436542a);
                        map2.put("txPacket", gVar3.f15814J.f436542a);
                        yg.c1 c1Var3 = c1Var2;
                        if (c1Var3 != null) {
                            c1Var3.u(n3.class, new dh.t0() { // from class: nh.u0$$y
                                @Override // dh.t0
                                public final void accept(Object obj4) {
                                    o2 o2Var = (o2) obj4;
                                    Number number = ((n3) o2Var.f436476c).f436464h.f436542a;
                                    Map map3 = map2;
                                    map3.put("rxByteSys", number);
                                    n3 n3Var = (n3) o2Var.f436476c;
                                    map3.put("txByteSys", n3Var.f436465i.f436542a);
                                    map3.put("rxPacketSys", n3Var.f436466j.f436542a);
                                    map3.put("txPacketSys", n3Var.f436467k.f436542a);
                                }
                            });
                        }
                    }
                }));
                Iterator it5 = Arrays.asList("power-wifi-controller", "power-wifi-packet", "power-wifi-statByte", "power-wifi-statPacket").iterator();
                final double d17 = 0.0d;
                while (true) {
                    if (!it5.hasNext()) {
                        z16 = true;
                        str2 = "";
                        break;
                    }
                    String str4 = (String) it5.next();
                    Object obj3 = gVar2.f15822f.get(str4);
                    double dDoubleValue5 = obj3 instanceof Double ? ((Double) obj3).doubleValue() : 0.0d;
                    if (dDoubleValue5 > 0.0d) {
                        z16 = true;
                        String strSubstring2 = str4.substring(str4.lastIndexOf("-") + 1);
                        m2.j("HealthStatsHelper", "estimate wifi: " + strSubstring2, null);
                        d17 = dDoubleValue5;
                        str2 = strSubstring2;
                        break;
                    }
                    d17 = dDoubleValue5;
                }
                String str5 = "power-mobile";
                map.put("power-wifi", aVar4.apply(new f4.a() { // from class: nh.u0$$k
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        final Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(d17, 2)));
                        map2.put("type", str2);
                        bh.g gVar3 = gVar2;
                        map2.put("idleMs", gVar3.L.f436542a);
                        map2.put("rxMs", gVar3.M.f436542a);
                        map2.put("txMs", gVar3.N.f436542a);
                        map2.put("runMs", gVar3.O.f436542a);
                        map2.put("lockMs", gVar3.P.f436542a);
                        map2.put("scanMs", gVar3.Q.f436542a);
                        map2.put("castMs", gVar3.R.f436542a);
                        map2.put("rxByte", gVar3.S.f436542a);
                        map2.put("txByte", gVar3.T.f436542a);
                        map2.put("rxPacket", gVar3.U.f436542a);
                        map2.put("txPacket", gVar3.V.f436542a);
                        yg.c1 c1Var3 = c1Var2;
                        if (c1Var3 != null) {
                            c1Var3.u(n3.class, new dh.t0() { // from class: nh.u0$$z
                                @Override // dh.t0
                                public final void accept(Object obj5) {
                                    o2 o2Var = (o2) obj5;
                                    Number number = ((n3) o2Var.f436476c).f436460d.f436542a;
                                    Map map3 = map2;
                                    map3.put("rxByteSys", number);
                                    n3 n3Var = (n3) o2Var.f436476c;
                                    map3.put("txByteSys", n3Var.f436461e.f436542a);
                                    map3.put("rxPacketSys", n3Var.f436462f.f436542a);
                                    map3.put("txPacketSys", n3Var.f436463g.f436542a);
                                }
                            });
                        }
                    }
                }));
                final double dDoubleValue6 = ((Double) gVar2.f15832k.f436542a).doubleValue();
                if (dDoubleValue6 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-bluetooth", aVar4.apply(new f4.a() { // from class: nh.u0$$m
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue6, 2)));
                        bh.g gVar3 = gVar2;
                        map2.put("mams", gVar3.W.f436542a);
                        map2.put("idle", gVar3.X.f436542a);
                        map2.put("rx", gVar3.Y.f436542a);
                        map2.put("tx", gVar3.Z.f436542a);
                    }
                }));
                final double dDoubleValue7 = ((Double) gVar2.f15834l.f436542a).doubleValue();
                if (dDoubleValue7 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-gps", aVar4.apply(new f4.a() { // from class: nh.u0$$n
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue7, 2)));
                        map2.put("time", gVar2.f15823f0.f436542a);
                    }
                }));
                final double dDoubleValue8 = ((Double) gVar2.f15836m.f436542a).doubleValue();
                if (dDoubleValue8 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-sensors", aVar4.apply(new f4.a() { // from class: nh.u0$$o
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue8, 2)));
                        map2.put("mams", gVar2.f15825g0.f436542a);
                    }
                }));
                final double dDoubleValue9 = ((Double) gVar2.f15838n.f436542a).doubleValue();
                if (dDoubleValue9 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-camera", aVar4.apply(new f4.a() { // from class: nh.u0$$p
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue9, 2)));
                        map2.put("time", gVar2.f15827h0.f436542a);
                    }
                }));
                final double dDoubleValue10 = ((Double) gVar2.f15840o.f436542a).doubleValue();
                if (dDoubleValue10 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-flashlight", aVar4.apply(new f4.a() { // from class: nh.u0$$q
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue10, 2)));
                        map2.put("time", gVar2.f15829i0.f436542a);
                    }
                }));
                final double dDoubleValue11 = ((Double) gVar2.f15842p.f436542a).doubleValue();
                if (dDoubleValue11 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-audio", aVar4.apply(new f4.a() { // from class: nh.u0$$f0
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue11, 2)));
                        map2.put("time", gVar2.f15831j0.f436542a);
                    }
                }));
                final double dDoubleValue12 = ((Double) gVar2.f15844q.f436542a).doubleValue();
                if (dDoubleValue12 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-video", aVar4.apply(new f4.a() { // from class: nh.u0$$g0
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue12, 2)));
                        map2.put("time", gVar2.f15833k0.f436542a);
                    }
                }));
                final double dDoubleValue13 = ((Double) gVar2.f15846r.f436542a).doubleValue();
                if (dDoubleValue13 < 0.0d) {
                    z18 = z16;
                }
                map.put("power-screen", aVar4.apply(new f4.a() { // from class: nh.u0$$h0
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(dDoubleValue13, 2)));
                        bh.g gVar3 = gVar2;
                        map2.put("topMs", gVar3.f15841o0.f436542a);
                        map2.put("fgActMs", gVar3.f15839n0.f436542a);
                        map2.put("procFgMs", gVar3.f15845q0.f436542a);
                        map2.put("procBgMs", gVar3.f15849s0.f436542a);
                    }
                }));
                final double dDoubleValue14 = ((Double) gVar2.f15848s.f436542a).doubleValue();
                final boolean z19 = dDoubleValue14 < 0.0d ? z16 : z18;
                map.put("power-sysSrv", aVar4.apply(new f4.a() { // from class: nh.u0$$i0
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        bh.g gVar3 = gVar2;
                        map2.put("power", Double.valueOf(bh.i.p((((Long) gVar3.f15835l0.f436542a).longValue() < 0 || ((Long) gVar3.f15837m0.f436542a).longValue() < 0 || (((Long) gVar3.f15835l0.f436542a).longValue() == 0 && ((Long) gVar3.f15837m0.f436542a).longValue() == 0)) ? 0.0d : dDoubleValue14, 2)));
                        map2.put("jobsMs", gVar3.f15835l0.f436542a);
                        map2.put("syncMs", gVar3.f15837m0.f436542a);
                    }
                }));
                final double d18 = gVar2.d();
                map.put("power-total", aVar4.apply(new f4.a() { // from class: nh.u0$$b
                    @Override // f4.a
                    public final void accept(Object obj4) {
                        Map map2 = (Map) obj4;
                        map2.put("power", Double.valueOf(bh.i.p(d18, 2)));
                        map2.put("negative", Boolean.valueOf(z19));
                    }
                }));
                if (gVar2.f436354b && c1Var2 != null && nl.o.f()) {
                    for (Map.Entry entry : gVar2.f15822f.entrySet()) {
                        String str6 = (String) entry.getKey();
                        Object value = entry.getValue();
                        String str7 = str5;
                        if (str6.startsWith(str7) && (value instanceof Double)) {
                            final double dDoubleValue15 = ((Double) value).doubleValue();
                            map.put(str6, aVar4.apply(new f4.a() { // from class: nh.u0$$c
                                @Override // f4.a
                                public final void accept(Object obj4) {
                                    ((Map) obj4).put("power", Double.valueOf(bh.i.p(dDoubleValue15, 2)));
                                }
                            }));
                        }
                        if (str6.startsWith("power-wifi") && (value instanceof Double)) {
                            final double dDoubleValue16 = ((Double) value).doubleValue();
                            map.put(str6, aVar4.apply(new f4.a() { // from class: nh.u0$$d
                                @Override // f4.a
                                public final void accept(Object obj4) {
                                    ((Map) obj4).put("power", Double.valueOf(bh.i.p(dDoubleValue16, 2)));
                                }
                            }));
                        }
                        str5 = str7;
                    }
                    List<String> listAsList = Arrays.asList("JiffyUid", "TimeUid");
                    final o0.a aVar5 = new o0.a() { // from class: nh.u0$$e
                        @Override // o0.a
                        public final Object apply(Object obj4) {
                            double dDoubleValue17 = ((Double) obj4).doubleValue();
                            bh.g gVar3 = gVar2;
                            return Double.valueOf(dDoubleValue17 + ((Double) gVar3.f15826h.f436542a).doubleValue() + ((Double) gVar3.f15828i.f436542a).doubleValue() + ((Double) gVar3.f15830j.f436542a).doubleValue() + ((Double) gVar3.f15832k.f436542a).doubleValue() + ((Double) gVar3.f15834l.f436542a).doubleValue() + ((Double) gVar3.f15836m.f436542a).doubleValue() + ((Double) gVar3.f15840o.f436542a).doubleValue() + ((Double) gVar3.f15842p.f436542a).doubleValue() + ((Double) gVar3.f15844q.f436542a).doubleValue() + ((Double) gVar3.f15846r.f436542a).doubleValue() + ((Double) gVar3.f15850t.f436542a).doubleValue());
                        }
                    };
                    for (String str8 : listAsList) {
                        Object obj4 = gVar2.f15822f.get(str8);
                        if (obj4 != null && (obj4 instanceof Map)) {
                            for (Map.Entry entry2 : ((Map) obj4).entrySet()) {
                                String strValueOf = String.valueOf(entry2.getKey());
                                Object value2 = entry2.getValue();
                                if (strValueOf.startsWith("power-cpu") && (value2 instanceof Double)) {
                                    final double dDoubleValue17 = ((Double) value2).doubleValue();
                                    map.put(strValueOf + str8, aVar4.apply(new f4.a() { // from class: nh.u0$$f
                                        @Override // f4.a
                                        public final void accept(Object obj5) {
                                            ((Map) obj5).put("power", Double.valueOf(bh.i.p(dDoubleValue17, 2)));
                                        }
                                    }));
                                    map.put(strValueOf.replace("power-cpu", "power-total") + str8, aVar4.apply(new f4.a() { // from class: nh.u0$$g
                                        @Override // f4.a
                                        public final void accept(Object obj5) {
                                            ((Map) obj5).put("power", Double.valueOf(bh.i.p(((Double) aVar5.apply(Double.valueOf(dDoubleValue17))).doubleValue(), 2)));
                                        }
                                    }));
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    public static void c(Context context) {
        wg.u uVar;
        e3 e3VarI;
        synchronized (u0.class) {
            if (a3.q() || a3.s()) {
                m2.j("HealthStatsHelper", "dump", null);
                f311339b = System.currentTimeMillis();
                HealthStats healthStatsM = bh.i.m(context);
                g("root", healthStatsM, new u0$$d0());
                ((com.tencent.mm.feature.performance.q) ((y2) bv4.n0.c(y2.class))).getClass();
                r2.f231165a.c(healthStatsM);
                if (pg.d.c() && (uVar = (wg.u) pg.d.d().a(wg.u.class)) != null && (e3VarI = uVar.f391888h.i(bh.h.class)) != null) {
                    f(context, ((bh.h) e3VarI).k(), null);
                }
            } else {
                m2.j("HealthStatsHelper", "skip dump", null);
            }
        }
    }

    public static void d(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iMax = 30;
        try {
            if (((iw1.e0) bv4.n0.c(iw1.e0.class)) != null) {
                iMax = Math.max(x8.D1(qy1.d.g().j("clicfg_battery_stats_dump", String.valueOf(30), false, true), 0), 1);
            }
        } catch (Exception unused) {
        }
        long j16 = iMax * CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        if (jCurrentTimeMillis - f311339b > j16) {
            synchronized (u0.class) {
                if (jCurrentTimeMillis - f311339b > j16) {
                    c(context);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(dh.n1 r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.u0.e(dh.n1):void");
    }

    public static void f(final Context context, final bh.g gVar, final yg.c1 c1Var) {
        try {
            final AtomicReference atomicReference = new AtomicReference("");
            if (c1Var == null && !gVar.f436354b) {
                atomicReference.set("curr");
            } else if (c1Var != null && gVar.f436354b) {
                c1Var.q(new dh.t0() { // from class: nh.u0$$r
                    @Override // dh.t0
                    public final void accept(Object obj) {
                        atomicReference.set("avgPower" + yh.i.c(c1Var) + "_" + ((xg.b) obj).e());
                    }
                });
            }
            if (TextUtils.isEmpty((CharSequence) atomicReference.get())) {
                m2.s("HealthStatsHelper", "skip invalid scope", null);
                return;
            }
            final boolean z16 = c1Var != null && "topShell".equals(c1Var.f436327s);
            final u0$$s u0__s = new u0$$s();
            final u0$$t u0__t = new u0$$t();
            wg.a.b(yg.k1.class, new dh.t0() { // from class: nh.u0$$u
                @Override // dh.t0
                public final void accept(Object obj) {
                    HealthStats healthStats;
                    dh.n1 n1Var = ((yg.k1) obj).f436425k;
                    if (n1Var == null || !n1Var.l()) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder("estimatePower ");
                    AtomicReference atomicReference2 = atomicReference;
                    sb6.append((String) atomicReference2.get());
                    sb6.append(": ");
                    o0.a aVar = u0__s;
                    sb6.append((String) aVar.apply(""));
                    sb6.append("cpuPower=");
                    bh.g gVar2 = gVar;
                    sb6.append(bh.i.p(((Double) gVar2.f15824g.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("wakelocksPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15826h.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("mobilePower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15828i.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("wifiPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15830j.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("blueToothPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15832k.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("gpsPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15834l.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("sensorsPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15836m.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("cameraPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15838n.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("flashLightPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15840o.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("audioPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15842p.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("videoPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15844q.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("screenPower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15846r.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("systemServicePower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15848s.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("idlePower=");
                    sb6.append(bh.i.p(((Double) gVar2.f15850t.f436542a).doubleValue(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("totalPower=");
                    sb6.append(bh.i.p(gVar2.d(), 2));
                    sb6.append((String) aVar.apply(","));
                    sb6.append("capacity=");
                    sb6.append(bh.i.p(dh.m.f(context), 2));
                    sb6.append("");
                    m2.j("HealthStatsHelper", sb6.toString(), null);
                    StringBuilder sb7 = new StringBuilder("estimateMeta ");
                    sb7.append((String) atomicReference2.get());
                    sb7.append(": ");
                    sb7.append((String) aVar.apply(""));
                    sb7.append("cpuPowerMams=");
                    Number number = gVar2.f15852u.f436542a;
                    o0.a aVar2 = u0__t;
                    sb7.append((String) aVar2.apply(number));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("cpuUsrTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15854v.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("cpuSysTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15856w.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("realTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15858x.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("upTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15860y.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("offRealTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15862z.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("offUpTimeMs=");
                    sb7.append((String) aVar2.apply(gVar2.A.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobilePowerMams=");
                    sb7.append((String) aVar2.apply(gVar2.B.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileRadioActiveMs=");
                    sb7.append((String) aVar2.apply(gVar2.C.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileIdleMs=");
                    sb7.append((String) aVar2.apply(gVar2.D.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileRxMs=");
                    sb7.append((String) aVar2.apply(gVar2.E.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileTxMs=");
                    sb7.append((String) aVar2.apply(gVar2.F.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileRxBytes=");
                    sb7.append((String) aVar2.apply(gVar2.G.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileTxBytes=");
                    sb7.append((String) aVar2.apply(gVar2.H.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileRxPackets=");
                    sb7.append((String) aVar2.apply(gVar2.I.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("mobileTxPackets=");
                    sb7.append((String) aVar2.apply(gVar2.f15814J.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiPowerMams=");
                    sb7.append((String) aVar2.apply(gVar2.K.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiIdleMs=");
                    sb7.append((String) aVar2.apply(gVar2.L.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiRxMs=");
                    sb7.append((String) aVar2.apply(gVar2.M.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiTxMs=");
                    sb7.append((String) aVar2.apply(gVar2.N.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiRunningMs=");
                    sb7.append((String) aVar2.apply(gVar2.O.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiLockMs=");
                    sb7.append((String) aVar2.apply(gVar2.P.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiScanMs=");
                    sb7.append((String) aVar2.apply(gVar2.Q.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiMulticastMs=");
                    sb7.append((String) aVar2.apply(gVar2.R.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiRxBytes=");
                    sb7.append((String) aVar2.apply(gVar2.S.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiTxBytes=");
                    sb7.append((String) aVar2.apply(gVar2.T.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiRxPackets=");
                    sb7.append((String) aVar2.apply(gVar2.U.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wifiTxPackets=");
                    sb7.append((String) aVar2.apply(gVar2.V.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("blueToothPowerMams=");
                    sb7.append((String) aVar2.apply(gVar2.W.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("blueToothIdleMs=");
                    sb7.append((String) aVar2.apply(gVar2.X.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("blueToothRxMs=");
                    sb7.append((String) aVar2.apply(gVar2.Y.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("blueToothTxMs=");
                    sb7.append((String) aVar2.apply(gVar2.Z.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wakelocksPartialMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15815a0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wakelocksFullMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15816b0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wakelocksWindowMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15817c0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wakelocksDrawMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15819d0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("wakelocksPidSum=");
                    sb7.append((String) aVar2.apply(gVar2.f15821e0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("gpsMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15823f0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("sensorsPowerMams=");
                    sb7.append((String) aVar2.apply(gVar2.f15825g0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("cameraMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15827h0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("flashLightMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15829i0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("audioMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15831j0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("videoMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15833k0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("jobsMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15835l0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("syncMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15837m0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("fgActMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15839n0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procTopAppMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15841o0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procTopSleepMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15843p0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procFgMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15845q0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procFgSrvMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15847r0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procBgMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15849s0.f436542a));
                    sb7.append((String) aVar.apply(","));
                    sb7.append("procCacheMs=");
                    sb7.append((String) aVar2.apply(gVar2.f15851t0.f436542a));
                    sb7.append("");
                    m2.j("HealthStatsHelper", sb7.toString(), null);
                    if (z16 || (healthStats = gVar2.f15820e) == null) {
                        return;
                    }
                    String strConcat = (!healthStats.hasMeasurement(10064) || healthStats.getMeasurement(10064) <= 0) ? "" : "".concat("cpuMams");
                    if (healthStats.hasMeasurement(10027) && healthStats.getMeasurement(10027) > 0) {
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(strConcat);
                        sb8.append(strConcat.length() == 0 ? "" : ";");
                        sb8.append("mobileMams");
                        strConcat = sb8.toString();
                    }
                    if (healthStats.hasMeasurement(10019) && healthStats.getMeasurement(10019) > 0) {
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(strConcat);
                        sb9.append(strConcat.length() == 0 ? "" : ";");
                        sb9.append("wifiMams");
                        strConcat = sb9.toString();
                    }
                    if (healthStats.hasMeasurement(10023) && healthStats.getMeasurement(10023) > 0) {
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(strConcat);
                        sb10.append(strConcat.length() != 0 ? ";" : "");
                        sb10.append("bleMams");
                        strConcat = sb10.toString();
                    }
                    if (!TextUtils.isEmpty(strConcat) || nl.o.c()) {
                        zn.a.a(1, "etmPower", null, u0.b(n1Var, gVar2, null, null), String.valueOf(gVar2.d()), strConcat);
                    }
                }
            });
        } catch (Throwable th6) {
            m2.s("HealthStatsHelper", "load powerProfile err: " + th6.getMessage(), null);
        }
    }

    public static void g(String str, HealthStats healthStats, o0.a aVar) {
        if (healthStats == null || ((Boolean) aVar.apply(new f4.d(str, healthStats))).booleanValue()) {
            return;
        }
        int statsKeyCount = healthStats.getStatsKeyCount();
        for (int i16 = 0; i16 < statsKeyCount; i16++) {
            int statsKeyAt = healthStats.getStatsKeyAt(i16);
            if (healthStats.hasStats(statsKeyAt)) {
                for (Map.Entry<String, HealthStats> entry : healthStats.getStats(statsKeyAt).entrySet()) {
                    g(str + "-" + entry.getKey(), entry.getValue(), aVar);
                }
            }
        }
    }
}
