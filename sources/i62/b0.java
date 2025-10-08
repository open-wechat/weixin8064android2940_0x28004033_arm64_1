package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import qb2.nc;
import wq4.kd;
import wq4.kx1;
import wq4.oh5;
import wq4.ta1;
import wq4.ua1;
import zd2.v0;

/* loaded from: classes.dex */
public final class b0 extends qp2.j {

    /* renamed from: t */
    public final String f267303t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(long j16, long j17, kx1 item, int i16, int i17, kotlin.jvm.internal.i iVar) {
        String str;
        super(null, null, 2, null);
        int i18 = (i17 & 8) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(item, "item");
        this.f267303t = "Finder.CgiFinderLivePushOrCancelPromote";
        ta1 ta1Var = new ta1();
        ta1Var.set(1, i4.f235504a.a(5970));
        ta1Var.set(3, Long.valueOf(j16));
        ta1Var.set(4, Long.valueOf(j17));
        tb2.e eVar = nc.E;
        ta1Var.set(2, (eVar == null || (str = ((v0) eVar.a(v0.class)).f444185n) == null) ? np2.c.f(this.f338750n) : str);
        ta1Var.set(5, Long.valueOf(item.getLong(0)));
        ta1Var.set(6, Integer.valueOf(item.getBoolean(3) ? 2 : 1));
        ta1Var.set(7, Integer.valueOf(i18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ta1Var;
        ua1 ua1Var = new ua1();
        ua1Var.set(0, new kd());
        kd kdVar = (kd) ua1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ua1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveanchorsendpromoteinfo";
        lVar.f66577d = 5970;
        k(lVar.a());
        m2.j("Finder.CgiFinderLivePushOrCancelPromote", "init liveId:" + j17 + ", objectId:" + j16 + "}, promoteId:" + item.getLong(0) + ", scene:" + ta1Var.getInteger(6), null);
        np2.b bVar = np2.b.f313277b;
        String string = ta1Var.getString(2);
        tb2.e eVar2 = nc.E;
        ah0.z.a(bVar, "livePromoteUserErr", kotlin.jvm.internal.o.b(string, eVar2 != null ? ((v0) eVar2.a(v0.class)).f444185n : null), null, "Finder.CgiFinderLivePushOrCancelPromote", false, false, null, 116, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ua1 resp = (ua1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267303t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        switch (i17) {
            case -200194:
            case -200193:
                ah0.v.V(a0.f267302d);
                break;
        }
    }
}
