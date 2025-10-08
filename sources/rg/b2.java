package rg;

import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;
import com.tencent.matrix.battery.TaskProfiler$Timer;
import java.util.Map;

/* loaded from: classes11.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f345239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f345240e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f345241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d2 d2Var, String str, long j16) {
        super(0);
        this.f345239d = d2Var;
        this.f345240e = str;
        this.f345241f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        m1 m1Var = TaskProfiler$AccTaskJiffyStats.Companion;
        d2 d2Var = this.f345239d;
        Map<String, TaskProfiler$Timer> accFinTaskStats = d2Var.b().getAccFinTaskStats();
        m1Var.getClass();
        kotlin.jvm.internal.o.g(accFinTaskStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accFinTaskStats);
        String str = this.f345240e;
        Object taskProfiler$Timer = mapC.get(str);
        if (taskProfiler$Timer == null) {
            taskProfiler$Timer = new TaskProfiler$Timer(0, 0L, 3, null);
            mapC.put(str, taskProfiler$Timer);
        }
        TaskProfiler$Timer taskProfiler$Timer2 = (TaskProfiler$Timer) taskProfiler$Timer;
        taskProfiler$Timer2.f33961d++;
        taskProfiler$Timer2.f33962e += this.f345241f;
        if (d2Var.b().getAccBeginTime() <= 0) {
            d2Var.b().setAccBeginTime(System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
