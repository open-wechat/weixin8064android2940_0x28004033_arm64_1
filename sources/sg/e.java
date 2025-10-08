package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import dh.t0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nh.g1;
import nh.v0;
import nh.y1;
import ph5.n0;
import rg.k1;
import yg.o2;

/* loaded from: classes11.dex */
public final class e implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccPowerStats f355731a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f355732b;

    public e(AccPowerStats accPowerStats, int i16) {
        this.f355731a = accPowerStats;
        this.f355732b = i16;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        Map stringListMap = (Map) obj;
        kotlin.jvm.internal.o.g(stringListMap, "stringListMap");
        HashMap map = new HashMap();
        for (Map.Entry entry : stringListMap.entrySet()) {
            String str = (String) entry.getKey();
            for (f4.d dVar : (List) entry.getValue()) {
                StringBuilder sb6 = new StringBuilder();
                Class cls = (Class) dVar.f225778a;
                sb6.append(cls == y1.class ? "ThreadPool" : cls == g1.class ? "MMHanlder" : cls == v0.class ? "Ipc" : cls == k1.class ? "Looper" : cls.getSimpleName());
                sb6.append('-');
                sb6.append(str);
                String string = sb6.toString();
                Long l16 = (Long) map.get(string);
                long jLongValue = l16 != null ? l16.longValue() : 0L;
                Object obj2 = dVar.f225779b;
                kotlin.jvm.internal.o.d(obj2);
                Number number = ((yg.f) ((o2) obj2).f436476c).f436367g.f436542a;
                kotlin.jvm.internal.o.f(number, "get(...)");
                map.put(string, Long.valueOf(jLongValue + number.longValue()));
            }
        }
        String strH = yh.i.h(com.tencent.mm.app.z.f51272c);
        AccPowerStats accPowerStats = this.f355731a;
        Map mapAsMutable = accPowerStats.asMutable(accPowerStats.getAccTaskStats());
        kotlin.jvm.internal.o.d(strH);
        Object linkedHashMap = mapAsMutable.get(strH);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            mapAsMutable.put(strH, linkedHashMap);
        }
        Map map2 = (Map) linkedHashMap;
        for (Map.Entry entry2 : n0.I0(((LinkedHashMap) dh.m.B(map, d.f355730d)).entrySet(), this.f355732b)) {
            Map mapAsMutable2 = accPowerStats.asMutable(map2);
            Object key = entry2.getKey();
            Object obj3 = map2.get(entry2.getKey());
            if (obj3 == null) {
                obj3 = 0L;
            }
            mapAsMutable2.put(key, Long.valueOf(((Number) obj3).longValue() + ((Number) entry2.getValue()).longValue()));
        }
    }
}
