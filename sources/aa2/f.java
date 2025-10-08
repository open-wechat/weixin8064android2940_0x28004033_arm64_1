package aa2;

import com.tencent.mm.sdk.platformtools.m2;
import i72.g3;
import i72.m3;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f2016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar) {
        super(0);
        this.f2016d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        m3 m3Var;
        n nVar = this.f2016d;
        com.tencent.mm.plugin.finder.live.widget.d0.h(nVar, false, 1, null);
        z92.a aVar = nVar.K;
        if (aVar != null && (m3Var = (m3) nVar.I.T0(m3.class)) != null) {
            m2.j("FinderLivePayMicControl", "applyPayMicRequest payMicData: " + aVar, null);
            ld2.u.d(m3Var, null, null, new g3(m3Var, aVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
