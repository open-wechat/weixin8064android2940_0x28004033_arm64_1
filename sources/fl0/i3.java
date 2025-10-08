package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import com.tencent.mm.matrix.battery.NetSceneProfiler$AccCgiStats;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ au0.l0 f231081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(au0.l0 l0Var, long j16) {
        super(0);
        this.f231081d = l0Var;
        this.f231082e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = AccBinderCallsStats.Companion;
        NetSceneProfiler$AccCgiStats netSceneProfiler$AccCgiStats = k3.f231099c;
        Map<String, Map<String, BinderTracker$Timer>> accFinCgiStats = netSceneProfiler$AccCgiStats.getAccFinCgiStats();
        bVar.getClass();
        kotlin.jvm.internal.o.g(accFinCgiStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accFinCgiStats);
        au0.l0 l0Var = this.f231081d;
        String strValueOf = String.valueOf(l0Var.f9222d);
        Object linkedHashMap = mapC.get(strValueOf);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            mapC.put(strValueOf, linkedHashMap);
        }
        Map mapC2 = kotlin.jvm.internal.m0.c((Map) linkedHashMap);
        String strValueOf2 = String.valueOf((String) ((oh5.n) l0Var.f9223e).getValue());
        Object binderTracker$Timer = mapC2.get(strValueOf2);
        if (binderTracker$Timer == null) {
            binderTracker$Timer = new BinderTracker$Timer(0, 0L, 3, null);
            mapC2.put(strValueOf2, binderTracker$Timer);
        }
        BinderTracker$Timer binderTracker$Timer2 = (BinderTracker$Timer) binderTracker$Timer;
        binderTracker$Timer2.f64681d++;
        binderTracker$Timer2.f64682e += this.f231082e;
        if (netSceneProfiler$AccCgiStats.getAccBeginTime() <= 0) {
            netSceneProfiler$AccCgiStats.setAccBeginTime(System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
