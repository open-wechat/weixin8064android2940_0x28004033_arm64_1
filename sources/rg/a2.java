package rg;

import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;
import com.tencent.matrix.battery.TaskProfiler$Timer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f345228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f345229e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(d2 d2Var, t1 t1Var) {
        super(0);
        this.f345228d = d2Var;
        this.f345229e = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        List<oh5.l> list;
        d2 d2Var = this.f345228d;
        d2Var.getClass();
        if (d2.f345259c.a()) {
            d2Var.b().lock(new z1(d2Var));
        }
        di5.a aVar = d2Var.f345262b;
        if (aVar != null && (list = (List) aVar.invoke()) != null) {
            for (oh5.l lVar : list) {
                String str = (String) lVar.f319907d;
                long jLongValue = ((Number) lVar.f319908e).longValue();
                if (d2.f345259c.a()) {
                    d2Var.b().lock(new c2(d2Var, str, jLongValue));
                }
            }
        }
        TaskProfiler$AccTaskJiffyStats accStats = d2Var.b();
        t1 snapshot = this.f345229e;
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(accStats, "accStats");
        Map mapR = ph5.c1.r(accStats.getAccFinTaskStats());
        for (Map.Entry<String, Long> entry : accStats.getAccRunTaskStats().entrySet()) {
            String key = entry.getKey();
            long jLongValue2 = entry.getValue().longValue();
            Object taskProfiler$Timer = ((LinkedHashMap) mapR).get(key);
            if (taskProfiler$Timer == null) {
                taskProfiler$Timer = new TaskProfiler$Timer(0, 0L, 3, null);
                mapR.put(key, taskProfiler$Timer);
            }
            TaskProfiler$Timer taskProfiler$Timer2 = (TaskProfiler$Timer) taskProfiler$Timer;
            taskProfiler$Timer2.f33961d++;
            taskProfiler$Timer2.f33962e = jLongValue2;
        }
        for (oh5.l lVar2 : ph5.n0.D0(ph5.e1.t(mapR), new n1())) {
            List listC = snapshot.c();
            String str2 = (String) lVar2.f319907d;
            TaskProfiler$Timer taskProfiler$Timer3 = (TaskProfiler$Timer) lVar2.f319908e;
            listC.add(new r1(str2, taskProfiler$Timer3.f33961d, taskProfiler$Timer3.f33962e));
        }
        snapshot.d();
        long jCurrentTimeMillis = System.currentTimeMillis() - accStats.getAccBeginTime();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        snapshot.f345399e = yg.x2.b(Long.valueOf(jCurrentTimeMillis));
        snapshot.f345400f = yg.x2.b(Integer.valueOf(accStats.getAccRunTaskStats().size() + accStats.getAccFinTaskStats().size()));
        if (d2.f345259c.a()) {
            d2Var.b().lock(new z1(d2Var));
        }
        return oh5.f0.f319900a;
    }
}
