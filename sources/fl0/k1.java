package fl0;

import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f231096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(u0 u0Var) {
        super(0);
        this.f231096d = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Map<String, Map<String, BinderTracker$Timer>> accBinderCallsStats = this.f231096d.c().getAccBinderCallsStats();
        StringBuilder sb6 = new StringBuilder("dump ProxyCalls: size=");
        sb6.append(accBinderCallsStats.size());
        sb6.append(", totalMs=");
        Iterator<T> it = accBinderCallsStats.values().iterator();
        long j16 = 0;
        while (it.hasNext()) {
            Iterator it5 = ((Map) it.next()).values().iterator();
            long j17 = 0;
            while (it5.hasNext()) {
                j17 += ((BinderTracker$Timer) it5.next()).f64682e;
            }
            j16 += j17;
        }
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BinderTracker", sb6.toString(), null);
        for (Map.Entry entry : ph5.c1.o(ph5.n0.v0(ph5.n0.D0(ph5.e1.t(accBinderCallsStats), new j1()))).entrySet()) {
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            StringBuilder sb7 = new StringBuilder(" - ProxyCall: ");
            sb7.append(str);
            sb7.append('=');
            Iterator it6 = map.values().iterator();
            long j18 = 0;
            while (it6.hasNext()) {
                j18 += ((BinderTracker$Timer) it6.next()).f64682e;
            }
            sb7.append(j18);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BinderTracker", sb7.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
