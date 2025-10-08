package i62;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.h41;
import wq4.i41;

/* loaded from: classes.dex */
public final class z extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267370t;

    public z(com.tencent.mm.protobuf.g gVar) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.f267370t = "CgiFinderLivePurchaseContentList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 10988;
        h41 h41Var = new h41();
        h41Var.set(3, gVar);
        h41Var.set(1, i4.f235504a.a(10988));
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h41Var.set(2, np2.c.e(context));
        lVar.f66574a = h41Var;
        lVar.f66575b = new i41();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetpurchasedcontentlist";
        k(lVar.a());
        m2.j("CgiFinderLivePurchaseContentList", "last_buffer:" + h41Var.getByteString(3), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        i41 resp = (i41) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267370t, "purchased_count:" + resp.getInteger(4) + ",continueFlag:" + resp.getInteger(3), null);
    }
}
