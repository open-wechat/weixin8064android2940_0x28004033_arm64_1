package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(HandOff handOff) {
        super(0);
        this.f331780d = handOff;
    }

    @Override // di5.a
    public Object invoke() {
        l0.f331757i.removeMessages(1);
        ConcurrentHashMap concurrentHashMap = l0.f331755g;
        HandOff handOff = this.f331780d;
        HandOff handOff2 = (HandOff) concurrentHashMap.get(handOff.getKey());
        if (handOff2 != null && handOff2.update(handOff)) {
            l0 l0Var = l0.f331752d;
            if (l0.aa(l0Var) || l0.da(l0Var, handOff)) {
                j2 j2Var = l0.f331761p;
                j2Var.getClass();
                m2.j("HandOff.StatusManager", "mod " + handOff2.getId(), null);
                Map map = j2Var.f331741q;
                if (!map.containsKey(handOff2.getKey())) {
                    map.put(handOff2.getKey(), Boolean.TRUE);
                    j2Var.f331742r.put(handOff2.getKey(), handOff2.getId());
                }
                j2Var.f331740p.remove(handOff2.getKey());
                Map map2 = j2Var.f331738n;
                if (map2.containsKey(handOff2.getKey())) {
                    Object obj = ((LinkedHashMap) map2).get(handOff2.getKey());
                    kotlin.jvm.internal.o.d(obj);
                    ((HandOff) obj).update(handOff2);
                } else {
                    j2Var.f331739o.put(handOff2.getKey(), handOff2);
                }
                j2Var.a();
            }
        }
        return oh5.f0.f319900a;
    }
}
