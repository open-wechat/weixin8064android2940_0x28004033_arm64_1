package re2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;
import ph5.n0;
import qe2.z2;
import wq4.tr1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f344581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f344581d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        tr1 tr1Var;
        tr1 tr1Var2;
        f fVar = this.f344581d;
        if (((v0) fVar.P0(v0.class)).W4()) {
            xd2.x lotteryInfoWrapper = (xd2.x) n0.X(((z2) fVar.P0(z2.class)).f336338i);
            tr1 tr1Var3 = lotteryInfoWrapper != null ? lotteryInfoWrapper.f422778d : null;
            if (tr1Var3 == null || x8.K0(tr1Var3.getString(0))) {
                xd2.x xVar = ((z2) fVar.P0(z2.class)).f336339m;
                String string = (xVar == null || (tr1Var2 = xVar.f422778d) == null) ? null : tr1Var2.getString(0);
                if (!(string == null || string.length() == 0)) {
                    StringBuilder sb6 = new StringBuilder("updateLottery error firstLotteryInfo id:");
                    sb6.append(tr1Var3 != null ? tr1Var3.getString(0) : null);
                    sb6.append(",local lottery id:");
                    xd2.x xVar2 = ((z2) fVar.P0(z2.class)).f336339m;
                    sb6.append((xVar2 == null || (tr1Var = xVar2.f422778d) == null) ? null : tr1Var.getString(0));
                    m2.j("FinderLiveLotteryBubblePlugin", sb6.toString(), null);
                }
                if (!((z2) fVar.P0(z2.class)).f336338i.isEmpty()) {
                    ((z2) fVar.P0(z2.class)).f336338i.removeFirst();
                }
            } else {
                a aVar = fVar.f344586u;
                if (aVar != null) {
                    kotlin.jvm.internal.o.g(lotteryInfoWrapper, "lotteryInfoWrapper");
                    ah0.v.V(new r(lotteryInfoWrapper, (s) aVar));
                }
            }
        }
        return f0.f319900a;
    }
}
