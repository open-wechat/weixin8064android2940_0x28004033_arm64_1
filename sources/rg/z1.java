package rg;

import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f345444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(d2 d2Var) {
        super(0);
        this.f345444d = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        m1 m1Var = TaskProfiler$AccTaskJiffyStats.Companion;
        Map<String, Long> accRunTaskStats = this.f345444d.b().getAccRunTaskStats();
        m1Var.getClass();
        kotlin.jvm.internal.o.g(accRunTaskStats, "<this>");
        kotlin.jvm.internal.m0.c(accRunTaskStats).clear();
        return oh5.f0.f319900a;
    }
}
