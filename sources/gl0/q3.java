package gl0;

import android.os.Bundle;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class q3 {

    /* renamed from: g, reason: collision with root package name */
    public static final q3 f254175g;

    /* renamed from: h, reason: collision with root package name */
    public static final q3 f254176h;

    /* renamed from: i, reason: collision with root package name */
    public static final q3 f254177i;

    /* renamed from: m, reason: collision with root package name */
    public static final q3 f254178m;

    /* renamed from: n, reason: collision with root package name */
    public static final q3 f254179n;

    /* renamed from: o, reason: collision with root package name */
    public static final q3 f254180o;

    /* renamed from: p, reason: collision with root package name */
    public static final q3 f254181p;

    /* renamed from: q, reason: collision with root package name */
    public static final q3 f254182q;

    /* renamed from: r, reason: collision with root package name */
    public static final q3 f254183r;

    /* renamed from: s, reason: collision with root package name */
    public static final q3 f254184s;

    /* renamed from: t, reason: collision with root package name */
    public static final q3 f254185t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ q3[] f254186u;

    /* renamed from: d, reason: collision with root package name */
    public final String f254187d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f254188e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254189f;

    static {
        q3 q3Var = new q3("SAVE_STATS", 0, "SaveStats", f3.f254095d, false, 4, null);
        f254175g = q3Var;
        boolean z16 = false;
        int i16 = 4;
        kotlin.jvm.internal.i iVar = null;
        q3 q3Var2 = new q3("RECYCLE_CONTINUOUS", 1, "RecycleContinuous", g3.f254100d, z16, i16, iVar);
        f254176h = q3Var2;
        boolean z17 = false;
        int i17 = 4;
        kotlin.jvm.internal.i iVar2 = null;
        q3 q3Var3 = new q3("RECYCLE_BG", 2, "RecycleBg", h3.f254103d, z17, i17, iVar2);
        f254177i = q3Var3;
        q3 q3Var4 = new q3("RECYCLE_DEEP_BG", 3, "RecycleDeepBg", i3.f254106d, z16, i16, iVar);
        f254178m = q3Var4;
        q3 q3Var5 = new q3("RECYCLE_PERIODICAL", 4, "RecyclePeriodical", j3.f254122d, z17, i17, iVar2);
        f254179n = q3Var5;
        q3 q3Var6 = new q3("RECYCLE_APP_STANDBY", 5, "RecycleAppStandby", k3.f254128d, z16, i16, iVar);
        f254180o = q3Var6;
        q3 q3Var7 = new q3("RECYCLE_SYSTEM_DOZE", 6, "RecycleSystemDoze", l3.f254136d, z17, i17, iVar2);
        f254181p = q3Var7;
        q3 q3Var8 = new q3("RECYCLE_BATTERY_RESTRICT", 7, "RecycleBatteryRestrict", m3.f254143d, false, 4, null);
        f254182q = q3Var8;
        q3 q3Var9 = new q3("RECYCLE_MANUAL", 8, "RecycleManual", n3.f254148d, false, 4, null);
        f254183r = q3Var9;
        boolean z18 = false;
        int i18 = 4;
        kotlin.jvm.internal.i iVar3 = null;
        q3 q3Var10 = new q3("PERIODICAL_WAKE_UP", 9, "WakeUpPeriod", b3.f254085d, z18, i18, iVar3);
        q3 q3Var11 = new q3("PERIODICAL_COLLECT_CPU", 10, "CollectCpuTime", c3.f254087d, false, 4, null);
        q3 q3Var12 = new q3("PERIODICAL_HIBERNATE_CHECK", 11, "HibernateCheck", d3.f254090d, false);
        f254184s = q3Var12;
        q3 q3Var13 = new q3("CHECK_ALIVE", 12, "CheckAlive", e3.f254092d, z18, i18, iVar3);
        f254185t = q3Var13;
        q3[] q3VarArr = {q3Var, q3Var2, q3Var3, q3Var4, q3Var5, q3Var6, q3Var7, q3Var8, q3Var9, q3Var10, q3Var11, q3Var12, q3Var13};
        f254186u = q3VarArr;
        wh5.b.a(q3VarArr);
    }

    public q3(String str, int i16, String str2, Runnable runnable, boolean z16) {
        this.f254187d = str2;
        this.f254188e = runnable;
        new Bundle();
    }

    public static void i(q3 q3Var, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: run");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "TASK run: " + q3Var.f254187d, null);
        q3Var.f254188e.run();
        q3Var.f254189f = false;
        if (r3.f254195a.contains(q3Var)) {
            x0.f254243a.c(q3Var.name(), "run");
        }
    }

    public static void j(q3 q3Var, long j16, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: schedule");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "TASK post: " + q3Var.f254187d + ", delay=" + j16, null);
        q3Var.f254189f = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j16 <= 0) {
            ((rd5.t0) rd5.t0.f344539d).h(new o3(q3Var, jCurrentTimeMillis), q3Var.f254187d);
        } else {
            ((rd5.t0) rd5.t0.f344539d).k(new p3(q3Var, jCurrentTimeMillis), j16, q3Var.f254187d);
        }
        if (r3.f254195a.contains(q3Var)) {
            x0.f254243a.c(q3Var.name(), "post");
        }
    }

    public static q3 valueOf(String str) {
        return (q3) Enum.valueOf(q3.class, str);
    }

    public static q3[] values() {
        return (q3[]) f254186u.clone();
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "TASK cancel: " + this.f254187d, null);
        ((rd5.t0) rd5.t0.f344539d).A(this.f254187d);
        this.f254189f = false;
        List list = r3.f254195a;
        if (r3.f254195a.contains(this)) {
            x0.f254243a.c(name(), "post-cancel");
        }
    }

    public /* synthetic */ q3(String str, int i16, String str2, Runnable runnable, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, str2, runnable, (i17 & 4) != 0 ? true : z16);
    }
}
