package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ au0.l0 f231088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(au0.l0 l0Var, long j16) {
        super(0);
        this.f231088d = l0Var;
        this.f231089e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = AccBinderCallsStats.Companion;
        Map<String, Map<String, Long>> accRunCgiStats = k3.f231099c.getAccRunCgiStats();
        bVar.getClass();
        kotlin.jvm.internal.o.g(accRunCgiStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accRunCgiStats);
        au0.l0 l0Var = this.f231088d;
        String strValueOf = String.valueOf(l0Var.f9222d);
        Object linkedHashMap = mapC.get(strValueOf);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            mapC.put(strValueOf, linkedHashMap);
        }
        Map mapC2 = kotlin.jvm.internal.m0.c((Map) linkedHashMap);
        oh5.g gVar = l0Var.f9223e;
        String strValueOf2 = String.valueOf((String) ((oh5.n) gVar).getValue());
        Object obj = mapC2.get(String.valueOf((String) ((oh5.n) gVar).getValue()));
        if (obj == null) {
            obj = 0L;
        }
        mapC2.put(strValueOf2, Long.valueOf(((Number) obj).longValue() + this.f231089e));
        return oh5.f0.f319900a;
    }
}
