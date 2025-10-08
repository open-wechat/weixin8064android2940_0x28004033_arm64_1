package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes11.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final void a(w snapshot, AccBinderCallsStats accStats) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(accStats, "accStats");
        Map<String, Map<String, BinderTracker$Timer>> accBinderCallsStats = accStats.getAccBinderCallsStats();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Map<String, BinderTracker$Timer>> entry : accBinderCallsStats.entrySet()) {
            String key = entry.getKey();
            Map<String, BinderTracker$Timer> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(value.size());
            for (Map.Entry<String, BinderTracker$Timer> entry2 : value.entrySet()) {
                String key2 = entry2.getKey();
                arrayList2.add(new oh5.l(key + '-' + key2, entry2.getValue()));
            }
            ph5.h0.u(arrayList, arrayList2);
        }
        for (Map.Entry entry3 : ph5.c1.o(ph5.n0.D0(ph5.n0.Q0(arrayList), new s())).entrySet()) {
            String str = (String) entry3.getKey();
            BinderTracker$Timer binderTracker$Timer = (BinderTracker$Timer) entry3.getValue();
            snapshot.b().add(new r(str, binderTracker$Timer.f64681d, binderTracker$Timer.f64682e));
        }
        snapshot.c();
        long jCurrentTimeMillis = System.currentTimeMillis() - accStats.getAccBeginTime();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        snapshot.f231218d = yg.x2.b(Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(fl0.w r13, fl0.w r14, fl0.w r15) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.u.b(fl0.w, fl0.w, fl0.w):void");
    }
}
