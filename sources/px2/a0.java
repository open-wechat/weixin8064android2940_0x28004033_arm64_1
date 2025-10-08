package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f331703d = new a0();

    public a0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "onQBFileDestroy", null);
        l0.f331760o = false;
        HandOff handOff = l0.f331754f;
        if (handOff != null) {
            l0.f331752d.j8(handOff);
            l0.f331754f = null;
        }
        return oh5.f0.f319900a;
    }
}
