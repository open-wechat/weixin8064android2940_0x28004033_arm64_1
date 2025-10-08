package g32;

import wq4.kd;
import wq4.oh5;
import wq4.tt0;
import wq4.ut0;

/* loaded from: classes2.dex */
public final class s extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final int f235696m;

    public s(int i16, com.tencent.mm.protobuf.g gVar) {
        this.f235696m = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        tt0 tt0Var = new tt0();
        tt0Var.set(3, i4.f235504a.a(3839));
        tt0Var.set(1, Integer.valueOf(i16));
        tt0Var.set(2, gVar);
        lVar.f66574a = tt0Var;
        ut0 ut0Var = new ut0();
        ut0Var.set(0, new kd());
        kd kdVar = (kd) ut0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ut0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderconsumeprefetchreport";
        lVar.f66577d = 3839;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("[init] tabType=");
        sb6.append(i16);
        sb6.append(" lastBuff=");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderConsumePrefetchReport", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.FinderConsumePrefetchReport", "onCgiBack errType[" + i16 + "] errCode[" + i17 + "] errMsg[" + str + "] tabType[" + this.f235696m + ']', null);
    }
}
