package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f231159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f231160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f231161f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f231162g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f231163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(u0 u0Var, String str, String str2, long j16, long j17) {
        super(0);
        this.f231159d = u0Var;
        this.f231160e = str;
        this.f231161f = str2;
        this.f231162g = j16;
        this.f231163h = j17;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = AccBinderCallsStats.Companion;
        u0 u0Var = this.f231159d;
        Map<String, Map<String, BinderTracker$Timer>> accBinderCallsStats = u0Var.c().getAccBinderCallsStats();
        bVar.getClass();
        kotlin.jvm.internal.o.g(accBinderCallsStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accBinderCallsStats);
        String str = this.f231160e;
        Object linkedHashMap = mapC.get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            mapC.put(str, linkedHashMap);
        }
        Map mapC2 = kotlin.jvm.internal.m0.c((Map) linkedHashMap);
        String str2 = this.f231161f;
        Object binderTracker$Timer = mapC2.get(str2);
        if (binderTracker$Timer == null) {
            binderTracker$Timer = new BinderTracker$Timer(0, 0L, 3, null);
            mapC2.put(str2, binderTracker$Timer);
        }
        BinderTracker$Timer binderTracker$Timer2 = (BinderTracker$Timer) binderTracker$Timer;
        binderTracker$Timer2.f64681d++;
        long j16 = binderTracker$Timer2.f64682e;
        long j17 = this.f231162g - this.f231163h;
        if (j17 < 0) {
            j17 = 0;
        }
        if (j17 >= 60000) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", "long binderProxy calling: " + j17 + "ms, name=" + str + ", code=" + str2, null);
        }
        binderTracker$Timer2.f64682e = j16 + j17;
        if (u0Var.c().getAccBeginTime() <= 0) {
            u0Var.c().setAccBeginTime(System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
