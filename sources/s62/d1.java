package s62;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import qb2.nc;
import wq4.qx1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class d1 extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352190c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352190c = "LivePromoteInfoInterceptor";
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0117  */
    @Override // r62.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.util.LinkedList r10) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.d1.d(java.util.LinkedList):void");
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20051};
    }

    public final void h(com.tencent.mm.plugin.finder.live.view.k0 k0Var, qx1 qx1Var) {
        tb2.e buContext;
        if (qx1Var.getInteger(3) == 1) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            bundle.putBoolean("PARAM_FINDER_LIVE_PROMOTE_DELETE_BY_ANCHOR", true);
            k0Var.statusChange(bVar, bundle);
            return;
        }
        if (qx1Var.getBoolean(12)) {
            k4 k4Var = k4.f304092a;
            if (!k4Var.A1()) {
                byte[] byteArray = qx1Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                boolean z16 = k4Var.I2(byteArray) instanceof qd2.t;
                long jI = qx1Var.getBoolean(11) ? ji5.p.i(new ji5.k(1, qx1Var.getInteger(9)), hi5.e.f262034d) : 0L;
                m2.j(this.f352190c, "[notifyBubble] delay = " + jI, null);
                ah0.v.T(jI * ((long) 1000), new c1(qx1Var));
                return;
            }
        }
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        com.tencent.mm.plugin.finder.feed.model.internal.r0 r0Var = (k0Var2 == null || (buContext = k0Var2.getBuContext()) == null) ? null : ((c6) buContext.a(c6.class)).f443668w;
        qd2.t tVar = r0Var instanceof qd2.t ? (qd2.t) r0Var : null;
        aj0.b bVar2 = qx1Var.getLong(4) == (tVar != null ? tVar.f335623d : 0L) ? aj0.b.G2 : aj0.b.F2;
        Bundle bundle2 = new Bundle();
        bundle2.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
        k0Var.statusChange(bVar2, bundle2);
    }
}
