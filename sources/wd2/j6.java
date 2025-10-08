package wd2;

import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import qb2.nc;

/* loaded from: classes3.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f390925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(q9 q9Var) {
        super(0);
        this.f390925d = q9Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "FinderProductTraceUIC restore lastGMsgId", null);
        xd2.n nVar = nc.D;
        if (nVar != null) {
            this.f390925d.J3(nVar.f422716l, nVar.f422717m);
        }
        return oh5.f0.f319900a;
    }
}
