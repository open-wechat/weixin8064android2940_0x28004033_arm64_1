package ev0;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.NewInitPerformanceStruct;
import com.tencent.mm.modelbase.n2;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.m0;

/* loaded from: classes11.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final t f224087a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f224088b;

    /* renamed from: c, reason: collision with root package name */
    public eo.j f224089c;

    /* renamed from: d, reason: collision with root package name */
    public long f224090d;

    /* renamed from: e, reason: collision with root package name */
    public long f224091e;

    /* renamed from: f, reason: collision with root package name */
    public long f224092f;

    /* renamed from: g, reason: collision with root package name */
    public int f224093g;

    /* renamed from: h, reason: collision with root package name */
    public int f224094h;

    /* renamed from: i, reason: collision with root package name */
    public long f224095i;

    /* renamed from: j, reason: collision with root package name */
    public long f224096j;

    /* renamed from: k, reason: collision with root package name */
    public int f224097k;

    public a0(t controller, m0 initScene) {
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(initScene, "initScene");
        this.f224087a = controller;
        this.f224088b = initScene;
    }

    public final long a() {
        eo.j jVar = this.f224089c;
        if (jVar != null) {
            return jVar.a();
        }
        kotlin.jvm.internal.o.o("testTime");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i16, int i17, int i18, int i19) {
        String str;
        NewInitPerformanceStruct newInitPerformanceStruct;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f224092f;
        long j16 = jElapsedRealtime - this.f224091e;
        long j17 = i18 != 0 ? j16 / i18 : 0L;
        long j18 = i18 != 0 ? jElapsedRealtime / i18 : 0L;
        t tVar = this.f224087a;
        long j19 = tVar.f224135v;
        int i26 = tVar.f224128o;
        long j26 = j18;
        long j27 = this.f224096j + j19;
        boolean zB = t.A.b();
        m2.j("MicroMsg.NetSceneInit.dkInit", "INIT DONE: hash:" + this.f224088b.hashCode() + " time:" + jElapsedRealtime + " netCost:" + j27 + " newInitCnt:" + i19 + " newInitCost:" + j19 + "initRequestTimes" + this.f224093g + " batchRequestTimes:" + this.f224094h + " initContactCost:" + this.f224095i + " initAndBatchCost:" + this.f224096j + "cmdCnt:" + i18 + " cmdIndex:" + i26 + " err:[" + i16 + ',' + i17 + "] wait:" + this.f224091e + " cExeTime:" + j16 + "cExeTimePer:" + j17 + ",tPer:" + j26 + " isGetExptBeforeInit:" + zB + " forceInitContact:" + ((Boolean) ((oh5.n) t.D).getValue()).booleanValue(), null);
        try {
            newInitPerformanceStruct = new NewInitPerformanceStruct();
            str = "MicroMsg.NetSceneInit.dkInit";
            try {
                boolean zBooleanValue = ((Boolean) ((oh5.n) tVar.f224132s).getValue()).booleanValue();
                boolean zB2 = tVar.b();
                boolean z16 = zBooleanValue;
                if (zB2) {
                    z16 = (zBooleanValue ? 1 : 0) | 2;
                }
                int i27 = z16;
                if (((Boolean) ((oh5.n) n2.f66616b).getValue()).booleanValue()) {
                    i27 = (z16 ? 1 : 0) | 4;
                }
                newInitPerformanceStruct.f56781e = i27;
                newInitPerformanceStruct.f56782f = jElapsedRealtime;
                newInitPerformanceStruct.f56783g = j26;
                newInitPerformanceStruct.f56784h = j16;
                newInitPerformanceStruct.f56785i = j17;
                newInitPerformanceStruct.f56780d = newInitPerformanceStruct.b("reversion", com.tencent.mm.sdk.platformtools.z.f182620e, true);
                newInitPerformanceStruct.f56786j = i17;
                newInitPerformanceStruct.f56787k = i18;
                newInitPerformanceStruct.f56789m = i26;
                newInitPerformanceStruct.f56788l = j27;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            str = "MicroMsg.NetSceneInit.dkInit";
        }
        try {
            newInitPerformanceStruct.f56790n = this.f224097k;
            newInitPerformanceStruct.f56791o = zB ? 1L : 0L;
            newInitPerformanceStruct.k();
        } catch (Throwable th8) {
            th = th8;
            m2.n(str, th, "report err", new Object[0]);
        }
    }

    public final void c() {
        if (this.f224090d == -1) {
            m2.j("MicroMsg.NetSceneInit.dkInit", "recordStartTimer ignore", null);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f224090d;
        m2.j("MicroMsg.NetSceneInit.dkInit", "recordStartTimer waitTime:%s", Long.valueOf(jElapsedRealtime));
        this.f224091e += jElapsedRealtime;
        this.f224090d = -1L;
    }
}
