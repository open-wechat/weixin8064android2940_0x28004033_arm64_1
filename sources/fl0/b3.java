package fl0;

import android.os.SystemClock;
import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import com.tencent.mm.matrix.battery.NetSceneProfiler$AccCgiStats;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f231026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(d3 d3Var) {
        super(0);
        this.f231026d = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean zA = k3.f231097a.a();
        e3 e3Var = e3.f231051d;
        if (zA) {
            k3.f231099c.lock(e3Var);
        }
        for (au0.l0 req : ((kl0.k0) ((au0.j0) bv4.n0.c(au0.j0.class))).fa()) {
            k3 k3Var = k3.f231097a;
            kotlin.jvm.internal.o.g(req, "req");
            if (k3Var.a()) {
                k3.f231099c.lock(new j3(req, SystemClock.uptimeMillis() - req.f9221c));
            }
        }
        NetSceneProfiler$AccCgiStats accStats = k3.f231099c;
        d3 snapshot = this.f231026d;
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(accStats, "accStats");
        Map mapR = ph5.c1.r(accStats.getAccFinCgiStats());
        for (Map.Entry<String, Map<String, Long>> entry : accStats.getAccRunCgiStats().entrySet()) {
            String key = entry.getKey();
            for (Map.Entry<String, Long> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                long jLongValue = entry2.getValue().longValue();
                Object linkedHashMap = ((LinkedHashMap) mapR).get(key);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    mapR.put(key, linkedHashMap);
                }
                AccBinderCallsStats.Companion.getClass();
                Map mapC = kotlin.jvm.internal.m0.c((Map) linkedHashMap);
                Object binderTracker$Timer = mapC.get(key2);
                if (binderTracker$Timer == null) {
                    binderTracker$Timer = new BinderTracker$Timer(0, 0L, 3, null);
                    mapC.put(key2, binderTracker$Timer);
                }
                BinderTracker$Timer binderTracker$Timer2 = (BinderTracker$Timer) binderTracker$Timer;
                binderTracker$Timer2.f64681d++;
                binderTracker$Timer2.f64682e = jLongValue;
            }
        }
        Set<Map.Entry> setEntrySet = ((LinkedHashMap) mapR).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry3 : setEntrySet) {
            String str = (String) entry3.getKey();
            Map map = (Map) entry3.getValue();
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Map.Entry entry4 : map.entrySet()) {
                String strSubstring = (String) entry4.getKey();
                BinderTracker$Timer binderTracker$Timer3 = (BinderTracker$Timer) entry4.getValue();
                if ((strSubstring == null || strSubstring.length() == 0) || !wk5.n0.A(strSubstring, "/", false, 2, null)) {
                    z16 = false;
                } else {
                    z16 = false;
                    strSubstring = strSubstring.substring(wk5.n0.M(strSubstring, "/", 0, false, 6, null) + 1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append('-');
                if ((strSubstring == null || strSubstring.length() == 0) ? true : z16) {
                    strSubstring = "";
                }
                sb6.append(strSubstring);
                arrayList2.add(new oh5.l(sb6.toString(), binderTracker$Timer3));
            }
            ph5.h0.u(arrayList, arrayList2);
        }
        for (Map.Entry entry5 : ph5.c1.o(ph5.n0.D0(ph5.n0.Q0(arrayList), new x2())).entrySet()) {
            snapshot.b().add(new w2((String) entry5.getKey(), ((BinderTracker$Timer) entry5.getValue()).f64681d, ((BinderTracker$Timer) entry5.getValue()).f64682e));
        }
        snapshot.c();
        long jCurrentTimeMillis = System.currentTimeMillis() - accStats.getAccBeginTime();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        snapshot.f231013d = yg.x2.b(Long.valueOf(jCurrentTimeMillis));
        if (k3.f231097a.a()) {
            k3.f231099c.lock(e3Var);
        }
        return oh5.f0.f319900a;
    }
}
