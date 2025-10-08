package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(HandOff handOff) {
        super(0);
        this.f331751d = handOff;
    }

    @Override // di5.a
    public Object invoke() {
        l0.f331757i.removeMessages(1);
        ConcurrentHashMap concurrentHashMap = l0.f331755g;
        HandOff handOff = this.f331751d;
        if (concurrentHashMap.containsKey(handOff.getKey())) {
            l0.f331752d.ma(handOff.copy());
        } else {
            l0.f331752d.fa(handOff.copy());
        }
        return oh5.f0.f319900a;
    }
}
