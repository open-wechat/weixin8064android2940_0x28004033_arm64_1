package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccBinderCallsStats f231048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AccBinderCallsStats f231049f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, AccBinderCallsStats accBinderCallsStats, AccBinderCallsStats accBinderCallsStats2) {
        super(0);
        this.f231047d = jVar;
        this.f231048e = accBinderCallsStats;
        this.f231049f = accBinderCallsStats2;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedHashMap linkedHashMapD = this.f231047d.d();
        AccBinderCallsStats accBinderCallsStats = this.f231048e;
        String accProcName = accBinderCallsStats.getAccProcName();
        Iterator<T> it = accBinderCallsStats.getAccBinderCallsStats().values().iterator();
        long j16 = 0;
        while (it.hasNext()) {
            Iterator it5 = ((Map) it.next()).values().iterator();
            long j17 = 0;
            while (it5.hasNext()) {
                j17 += ((BinderTracker$Timer) it5.next()).f64682e;
            }
            j16 += j17;
        }
        linkedHashMapD.put(accProcName, Long.valueOf(j16));
        this.f231049f.merge(accBinderCallsStats);
        return oh5.f0.f319900a;
    }
}
