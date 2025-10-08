package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(HandOff handOff) {
        super(0);
        this.f331790d = handOff;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "onQBFileCreate", null);
        l0.f331760o = true;
        HandOff handOff = this.f331790d;
        l0.f331754f = handOff;
        l0.f331752d.D9(handOff);
        return oh5.f0.f319900a;
    }
}
