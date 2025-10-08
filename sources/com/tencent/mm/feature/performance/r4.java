package com.tencent.mm.feature.performance;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerTracker;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

@cv4.b
/* loaded from: classes11.dex */
public final class r4 extends bv4.w implements lf3.h {

    /* renamed from: h */
    public static final l3 f63713h = new l3(null);

    /* renamed from: i */
    public static final oh5.g f63714i = oh5.h.a(i3.f63643d);

    /* renamed from: m */
    public static final oh5.g f63715m;

    /* renamed from: n */
    public static final oh5.g f63716n;

    /* renamed from: d */
    public final oh5.g f63717d;

    /* renamed from: e */
    public final oh5.g f63718e;

    /* renamed from: f */
    public final oh5.g f63719f;

    /* renamed from: g */
    public final oh5.g f63720g;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f63715m = oh5.h.b(iVar, k3.f63651d);
        f63716n = oh5.h.b(iVar, j3.f63649d);
    }

    public r4() {
        oh5.i iVar = oh5.i.f319903d;
        this.f63717d = oh5.h.b(iVar, e4.f63617d);
        this.f63718e = oh5.h.b(iVar, f4.f63629d);
        this.f63719f = oh5.h.b(iVar, g4.f63632d);
        this.f63720g = oh5.h.b(iVar, h4.f63641d);
    }

    public Bitmap Ba(String username, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        try {
            StringBuilder sb6 = new StringBuilder(64);
            sb6.append("wcf://avatar/");
            com.tencent.mm.modelavatar.y.d(sb6, username, false);
            z7 z7VarA = z7.a(sb6.toString());
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                Bitmap bitmapH = com.tencent.mm.sdk.platformtools.x.H(z7VarA.toString(), 156, 156);
                return i16 > 0 ? com.tencent.mm.sdk.platformtools.x.o0(bitmapH, false, i16) : bitmapH;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.proc.FeatureService", "loadAvatar err: " + th6, null);
        }
        return null;
    }

    public void Ca(String action) {
        kotlin.jvm.internal.o.g(action, "action");
        gl0.p1 p1VarA = gl0.p1.f254161d.a();
        p1VarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "#pullUpProc: ".concat(action), null);
        synchronized (((List) p1VarA.f254164b.getValue())) {
            ((List) p1VarA.f254164b.getValue()).add(action);
        }
        gl0.a3.f254075d.a().d("pull-".concat(action));
        ((rd5.t0) rd5.t0.f344539d).g(new gl0.k1(action));
    }

    public lf3.g Fa(String name, lf3.f fVar) {
        kotlin.jvm.internal.o.g(name, "name");
        p4 p4Var = new p4(name);
        if (fVar != null) {
            oh5.g gVar = f63716n;
            synchronized (((Map) gVar.getValue())) {
                ((Map) gVar.getValue()).put(name, fVar);
            }
        }
        return p4Var;
    }

    public void aa() {
        Map<Integer, TPThumbPlayerTracker> trackingMap = TPThumbPlayerTracker.getTrackingMap();
        kotlin.jvm.internal.o.f(trackingMap, "getTrackingMap(...)");
        List<Map.Entry> listD0 = ph5.n0.D0(ph5.c1.q(trackingMap).entrySet(), new v3());
        int iC = ph5.b1.c(ph5.d0.q(listD0, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : listD0) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", "leakInspect dumpThumbPlayers: " + linkedHashMap.size(), null);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Integer num = (Integer) entry2.getKey();
            TPThumbPlayerTracker tPThumbPlayerTracker = (TPThumbPlayerTracker) entry2.getValue();
            StringBuilder sb6 = new StringBuilder(" - leakInspect tp@");
            sb6.append(num);
            sb6.append(": from=");
            long jLongValue = Long.valueOf(tPThumbPlayerTracker.trackMs).longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, TimeZone.getDefault().getOffset(calendar.getTimeInMillis()));
            sb6.append(new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.getDefault()).format(new Date(jLongValue)));
            sb6.append(", scene=");
            sb6.append(tPThumbPlayerTracker.scene);
            sb6.append(", stack=\n");
            sb6.append(tPThumbPlayerTracker.stack);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", sb6.toString(), null);
        }
    }

    public long da() {
        gl0.t tVar = gl0.t0.f254211j;
        List<Long> accKernelStartUpCostList = gl0.t0.f254212k.i().getAccKernelStartUpCostList();
        if (accKernelStartUpCostList.isEmpty()) {
            return 0L;
        }
        return fi5.d.c(ph5.n0.K(accKernelStartUpCostList));
    }

    public String fa() {
        if (!vs4.c.a() && !v9.f182561c) {
            return "[args] " + ga() + '\n';
        }
        StringBuilder sb6 = new StringBuilder();
        c4 c4Var = c4.f63597a;
        d4 d4Var = d4.f63610a;
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        AccProcLifeStats accProcLifeStatsMa = ma(PROCESS_MAIN);
        long accFgMs = accProcLifeStatsMa != null ? accProcLifeStatsMa.getAccFgMs() : 0L;
        AccProcLifeStats accProcLifeStatsMa2 = ma(PROCESS_MAIN);
        long accBgMs = accProcLifeStatsMa2 != null ? accProcLifeStatsMa2.getAccBgMs() : 0L;
        AccProcLifeStats accProcLifeStatsMa3 = ma(PROCESS_MAIN);
        long accExitDuringMs = accProcLifeStatsMa3 != null ? accProcLifeStatsMa3.getAccExitDuringMs() : 0L;
        String PROCESS_PUSH = z9.f182650b;
        kotlin.jvm.internal.o.f(PROCESS_PUSH, "PROCESS_PUSH");
        AccProcLifeStats accProcLifeStatsMa4 = ma(PROCESS_PUSH);
        long accFgMs2 = accProcLifeStatsMa4 != null ? accProcLifeStatsMa4.getAccFgMs() : 0L;
        AccProcLifeStats accProcLifeStatsMa5 = ma(PROCESS_PUSH);
        long accBgMs2 = accProcLifeStatsMa5 != null ? accProcLifeStatsMa5.getAccBgMs() : 0L;
        AccProcLifeStats accProcLifeStatsMa6 = ma(PROCESS_PUSH);
        long accExitDuringMs2 = accProcLifeStatsMa6 != null ? accProcLifeStatsMa6.getAccExitDuringMs() : 0L;
        ((gl0.m) ((sg.k) bv4.n0.c(sg.k.class))).getClass();
        long j16 = com.tencent.mm.sdk.platformtools.r4.G().getLong("battery-accstats-lastreportms", 0L);
        if (j16 > 0) {
            sb6.append("\n[reportLast] ");
            sb6.append((String) d4Var.apply(Long.valueOf(System.currentTimeMillis() - j16)));
            sb6.append(" ago\n");
        }
        String str = String.format("[args] %s\n", Arrays.copyOf(new Object[]{ga()}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        sb6.append(str);
        String str2 = String.format("[main] %s, %s, %s\n", Arrays.copyOf(new Object[]{d4Var.apply(Long.valueOf(accFgMs)), d4Var.apply(Long.valueOf(accBgMs)), d4Var.apply(Long.valueOf(accExitDuringMs))}, 3));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        sb6.append(str2);
        String str3 = String.format("[push] %s, %s, %s\n", Arrays.copyOf(new Object[]{d4Var.apply(Long.valueOf(accFgMs2)), d4Var.apply(Long.valueOf(accBgMs2)), d4Var.apply(Long.valueOf(accExitDuringMs2))}, 3));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        sb6.append(str3);
        Object[] objArr = new Object[3];
        gl0.t0 t0Var = gl0.t0.f254212k;
        objArr[0] = d4Var.apply(Long.valueOf(t0Var.i().getAccDeadDuringMs()));
        AccProcLifeStats accProcLifeStatsI = t0Var.i();
        long j17 = accBgMs2;
        objArr[1] = accProcLifeStatsI != null ? Long.valueOf(accProcLifeStatsI.getAccDeadCount()) : null;
        AccProcLifeStats accProcLifeStatsI2 = t0Var.i();
        objArr[2] = accProcLifeStatsI2 != null ? Long.valueOf(accProcLifeStatsI2.getAccContinuousRecycleCount()) : null;
        String str4 = String.format("[dead] %s, %s-%s\n", Arrays.copyOf(objArr, 3));
        kotlin.jvm.internal.o.f(str4, "format(...)");
        sb6.append(str4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", "mainFgMs=" + accFgMs + ", mainBgMs=" + accBgMs + ", mainExitDuringMs=" + accExitDuringMs, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", "pushFgMs=" + accFgMs2 + ", pushBgMs=" + j17 + ", pushExitDuringMs=" + accExitDuringMs2, null);
        StringBuilder sb7 = new StringBuilder("deadMs=");
        sb7.append(t0Var.i().getAccDeadDuringMs());
        sb7.append(", deadCount=");
        AccProcLifeStats accProcLifeStatsI3 = t0Var.i();
        sb7.append(accProcLifeStatsI3 != null ? Long.valueOf(accProcLifeStatsI3.getAccDeadCount()) : null);
        sb7.append(", continuousCount=");
        AccProcLifeStats accProcLifeStatsI4 = t0Var.i();
        sb7.append(accProcLifeStatsI4 != null ? Long.valueOf(accProcLifeStatsI4.getAccContinuousRecycleCount()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", sb7.toString(), null);
        wg.a.b(bh.h.class, new b4(sb6, c4Var, d4Var));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ga() {
        /*
            r23 = this;
            gl0.w1 r0 = gl0.a3.f254075d
            gl0.a3 r1 = r0.a()
            boolean r1 = r1.k()
            gl0.a3 r2 = r0.a()
            boolean r2 = r2.m()
            boolean r3 = com.tencent.mm.booter.t2.a()
            gl0.a3 r4 = r0.a()
            r4.getClass()
            nl.k r4 = nl.k.I
            r5 = 0
            r6 = 1
            long r7 = nl.k.l(r4, r5, r6, r5)
            gl0.a3 r4 = r0.a()
            r4.getClass()
            nl.k r4 = nl.k.f312556J
            long r9 = nl.k.l(r4, r5, r6, r5)
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z9.f182649a
            com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats r4 = hl0.f0.b(r4)
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.z9.f182650b
            com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats r11 = hl0.f0.b(r11)
            if (r4 == 0) goto L45
            long r14 = r4.getAccStartsCount()
            goto L47
        L45:
            r14 = 0
        L47:
            if (r11 == 0) goto L50
            long r16 = r11.getAccStartsCount()
            r12 = r16
            goto L52
        L50:
            r12 = 0
        L52:
            gl0.a3 r11 = r0.a()
            int r11 = r11.e()
            gl0.a3 r18 = r0.a()
            boolean r19 = r18.k()
            if (r19 == 0) goto L76
            r19 = r11
            nl.k r11 = nl.k.E
            boolean r11 = nl.k.j(r11, r5, r6, r5)
            if (r11 == 0) goto L78
            int r11 = r18.i()
            if (r11 <= 0) goto L78
            r11 = r6
            goto L79
        L76:
            r19 = r11
        L78:
            r11 = -1
        L79:
            gl0.a3 r18 = r0.a()
            int r5 = r18.f()
            gl0.a3 r18 = r0.a()
            r18.getClass()
            r18 = r5
            nl.k r5 = nl.k.H
            r20 = r11
            r11 = 0
            long r5 = nl.k.l(r5, r11, r6, r11)
            gl0.a3 r11 = r0.a()
            int r11 = r11.n()
            gl0.a3 r0 = r0.a()
            r0.getClass()
            if (r4 == 0) goto Lab
            long r16 = r4.getAccDeadCount()
            r21 = r16
            goto Lad
        Lab:
            r21 = 0
        Lad:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            r0.append(r2)
            r0.append(r1)
            r0.append(r3)
            r2 = 32
            r0.append(r2)
            r0.append(r7)
            r0.append(r1)
            r0.append(r9)
            r0.append(r2)
            r0.append(r14)
            r0.append(r1)
            r0.append(r12)
            r0.append(r2)
            r2 = r19
            r0.append(r2)
            r0.append(r1)
            r2 = r20
            r0.append(r2)
            r0.append(r1)
            r2 = r18
            r0.append(r2)
            r0.append(r1)
            r0.append(r5)
            r1 = 64
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = "@0@"
            r0.append(r1)
            r1 = r21
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.r4.ga():java.lang.String");
    }

    public final AccProcLifeStats ma(String procName) {
        kotlin.jvm.internal.o.g(procName, "procName");
        gl0.t tVar = gl0.t0.f254211j;
        AccProcLifeStats accProcLifeStatsL = gl0.t0.f254212k.l(procName);
        if (accProcLifeStatsL == null) {
            StringBuilder sb6 = new StringBuilder("accStats not found: ");
            sb6.append(procName);
            sb6.append(", keys=");
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("acc-proc-life-stats.bin");
            sb6.append(Arrays.toString(r4VarH != null ? r4VarH.b() : null));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", sb6.toString(), null);
        }
        return accProcLifeStatsL;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            rg0.j1.i().c(new j4(context));
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        TPPlayerConfig.enableStackTrace = true;
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new k4(this));
        AppDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new l4(this));
        nh.w0.f311418z = new n4(this);
    }

    public boolean sa() {
        return gl0.a3.f254075d.a().o();
    }

    public boolean ya() {
        long j16;
        if (!gl0.a3.f254075d.a().o()) {
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            gl0.p1 p1VarA = gl0.p1.f254161d.a();
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            if (p1VarA.j(PROCESS_MAIN)) {
                IPCLong iPCLong = (IPCLong) com.tencent.mm.ipcinvoker.d0.f(PROCESS_MAIN, new IPCVoid(), gl0.z0.class);
                if (iPCLong != null) {
                    j16 = iPCLong.f64405d;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "ipc GetLastMainPidInitMillisTask failed", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "main proc not exist", null);
            }
            return true;
        }
        j16 = gl0.t0.f254212k.f254216d;
        if (System.currentTimeMillis() - j16 >= 60000) {
            return false;
        }
        return true;
    }
}
