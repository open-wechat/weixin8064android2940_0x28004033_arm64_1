package wh0;

import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class e extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391954d;

    public e(p pVar) {
        this.f391954d = pVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        u0 u0Var = t0.f344539d;
        p pVar = this.f391954d;
        d dVar = new d(pVar);
        pVar.getClass();
        ((t0) u0Var).h(dVar, "MMXp2pWrapper-THREAD-POOL-TAG");
        p.a(this.f391954d);
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper onNetworkChange", null);
    }
}
