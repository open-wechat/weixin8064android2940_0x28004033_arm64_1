package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str) {
        super(0);
        this.f331776d = str;
    }

    @Override // di5.a
    public Object invoke() {
        l0.f331757i.removeMessages(1);
        HandOff handOff = (HandOff) l0.f331755g.remove(this.f331776d);
        if (handOff != null) {
            l0 l0Var = l0.f331752d;
            if (l0.aa(l0Var) || l0.da(l0Var, handOff)) {
                l0.f331761p.d(handOff);
            }
        }
        return oh5.f0.f319900a;
    }
}
