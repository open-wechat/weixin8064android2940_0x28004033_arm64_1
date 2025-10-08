package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t f331778d = new t();

    public t() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = l0.f331755g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((HandOff) entry.getValue()).getHandOffType() == 2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it5 = linkedHashMap.keySet().iterator();
        while (it5.hasNext()) {
            l0.f331755g.remove((String) it5.next());
        }
        if (!linkedHashMap.isEmpty()) {
            j2 j2Var = l0.f331761p;
            Collection handOffList = linkedHashMap.values();
            j2Var.getClass();
            kotlin.jvm.internal.o.g(handOffList, "handOffList");
            Iterator it6 = handOffList.iterator();
            while (it6.hasNext()) {
                j2Var.d((HandOff) it6.next());
            }
        }
        return oh5.f0.f319900a;
    }
}
