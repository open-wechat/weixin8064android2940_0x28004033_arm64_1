package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e3 f231051d = new e3();

    public e3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = AccBinderCallsStats.Companion;
        Map<String, Map<String, Long>> accRunCgiStats = k3.f231099c.getAccRunCgiStats();
        bVar.getClass();
        kotlin.jvm.internal.o.g(accRunCgiStats, "<this>");
        kotlin.jvm.internal.m0.c(accRunCgiStats).clear();
        return oh5.f0.f319900a;
    }
}
