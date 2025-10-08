package rg;

import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f345252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f345253e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f345254f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var, String str, long j16) {
        super(0);
        this.f345252d = d2Var;
        this.f345253e = str;
        this.f345254f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        m1 m1Var = TaskProfiler$AccTaskJiffyStats.Companion;
        Map<String, Long> accRunTaskStats = this.f345252d.b().getAccRunTaskStats();
        m1Var.getClass();
        kotlin.jvm.internal.o.g(accRunTaskStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accRunTaskStats);
        String str = this.f345253e;
        Object obj = mapC.get(str);
        if (obj == null) {
            obj = 0L;
        }
        mapC.put(str, Long.valueOf(((Number) obj).longValue() + this.f345254f));
        return oh5.f0.f319900a;
    }
}
