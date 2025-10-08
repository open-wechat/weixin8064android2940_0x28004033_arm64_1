package v62;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ei0.v0;
import qb2.nc;
import r62.q;
import wq4.hs1;
import wq4.vz3;
import zd2.x0;

/* loaded from: classes3.dex */
public final class d extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379300a;

    /* renamed from: b, reason: collision with root package name */
    public final String f379301b;

    public d(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379300a = liveContext;
        this.f379301b = "LiveMsgQosReportIntercetor";
    }

    @Override // r62.q
    public boolean b(r62.b resp) {
        tb2.e eVar;
        v0 v0Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        nc ncVar = nc.f334681a;
        if (nc.f334689e && (eVar = this.f379300a) != null && ((zd2.v0) eVar.a(zd2.v0.class)).f444255y3) {
            gi0.c cVar = gi0.b.f247236a;
            String strA = cVar.d().a();
            hs1 hs1Var = (hs1) ((x0) eVar.a(x0.class)).f444317q.getCustom(8);
            ncVar.N(hs1Var != null ? (vz3) hs1Var.getCustom(1) : null);
            String strA2 = cVar.d().a();
            if (!x8.D0(strA, strA2) && (v0Var = nc.f334685c) != null) {
                v0Var.L0();
            }
            m2.j(this.f379301b, "check update sdk param while heartbeating, beforeKey:" + strA + " afterKey:" + strA2, null);
        }
        return true;
    }
}
