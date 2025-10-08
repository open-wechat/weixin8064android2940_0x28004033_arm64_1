package i62;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.xp0;
import wq4.yp0;

/* loaded from: classes.dex */
public final class b extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String anchorFinderUserName, int i16, int i17, al2 al2Var, int i18, long j16, Long l16) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(anchorFinderUserName, "anchorFinderUserName");
        xp0 xp0Var = new xp0();
        xp0Var.set(1, i4.f235504a.a(11126));
        xp0Var.set(2, anchorFinderUserName);
        xp0Var.set(3, Integer.valueOf(i16));
        xp0Var.set(4, Integer.valueOf(i17));
        xp0Var.set(5, Integer.valueOf(i18));
        xp0Var.set(6, Long.valueOf(j16));
        xp0Var.set(8, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xp0Var.set(9, np2.c.e(context));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xp0Var;
        yp0 yp0Var = new yp0();
        yp0Var.set(0, new kd());
        kd kdVar = (kd) yp0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = yp0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderaudiencereservelivenotification";
        lVar.f66577d = 11126;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        yp0 resp = (yp0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("Finder.FinderAudienceReserveLiveNotification", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + ' ' + ah0.b0.g(resp), null);
    }
}
