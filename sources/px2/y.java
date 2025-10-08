package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(HandOff handOff) {
        super(0);
        this.f331788d = handOff;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var = l0.f331752d;
        HandOff handOff = this.f331788d;
        l0Var.O7(handOff.getKey());
        m2.j("HandOffService", "onFileDestroy: handOff id = " + handOff.getId() + ", key = " + handOff.getKey(), null);
        return oh5.f0.f319900a;
    }
}
