package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331706d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(HandOff handOff) {
        super(0);
        this.f331706d = handOff;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "onQBFileDestroy", null);
        HandOff handOff = l0.f331754f;
        if (handOff != null) {
            handOff.update(this.f331706d);
            l0.f331752d.qb(handOff);
        }
        return oh5.f0.f319900a;
    }
}
