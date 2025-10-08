package re2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import qe2.t2;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f344589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(s sVar) {
        super(0);
        this.f344589d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        tr1 tr1Var;
        s sVar = this.f344589d;
        xd2.x xVar = ((z2) sVar.f344604e.a(z2.class)).f336339m;
        if (xVar != null) {
            xVar.f422781g = true;
        }
        tb2.e eVar = sVar.f344604e;
        xd2.x xVar2 = ((z2) eVar.a(z2.class)).f336339m;
        if (!(xVar2 != null && xVar2.f422780f)) {
            z2 z2Var = (z2) eVar.a(z2.class);
            xd2.x xVar3 = ((z2) eVar.a(z2.class)).f336339m;
            ah0.v.V(new t2(((z2) eVar.a(z2.class)).F3(), z2Var, (xVar3 == null || (tr1Var = xVar3.f422778d) == null) ? null : tr1Var.getString(0)));
        }
        m2.j(sVar.f344606g, "closeBubbleTask running lotteryInfo:" + ((z2) eVar.a(z2.class)).f336339m, null);
        return f0.f319900a;
    }
}
