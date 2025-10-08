package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import vz1.g4;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f331764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(HandOff handOff, l0 l0Var) {
        super(0);
        this.f331763d = handOff;
        this.f331764e = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        l0.f331757i.removeMessages(1);
        ConcurrentHashMap concurrentHashMap = l0.f331755g;
        HandOff handOff = this.f331763d;
        concurrentHashMap.put(handOff.getKey(), handOff);
        if ((handOff instanceof HandOffFile) && ((HandOffFile) handOff).getSource() == 2 && kotlin.jvm.internal.o.b(handOff.getId(), "-1")) {
            ((yz.u) ((zz.w) bv4.n0.c(zz.w.class))).getClass();
            ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).add(this.f331764e);
        }
        l0 l0Var = l0.f331752d;
        if (l0.aa(l0Var) || l0.da(l0Var, handOff)) {
            j2 j2Var = l0.f331761p;
            j2Var.getClass();
            m2.j("HandOff.StatusManager", "add " + handOff.getId(), null);
            Map map = j2Var.f331741q;
            if (!map.containsKey(handOff.getKey())) {
                map.put(handOff.getKey(), Boolean.FALSE);
            }
            j2Var.f331740p.remove(handOff.getKey());
            j2Var.f331738n.put(handOff.getKey(), handOff);
            j2Var.a();
        }
        return oh5.f0.f319900a;
    }
}
