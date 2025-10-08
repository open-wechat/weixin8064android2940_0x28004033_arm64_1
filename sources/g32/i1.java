package g32;

import wq4.x31;
import wq4.y31;

/* loaded from: classes2.dex */
public final class i1 extends zo.d {

    /* renamed from: o, reason: collision with root package name */
    public final String f235497o;

    public i1(int i16, int i17, String str) {
        super(null, 1, 0 == true ? 1 : 0);
        this.f235497o = "Finder.CgiFinderGetSelfHistoryList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        x31 x31Var = new x31();
        x31Var.set(2, str);
        x31Var.set(3, Integer.valueOf(i16));
        x31Var.set(4, Integer.valueOf(i17));
        x31Var.set(1, i4.f235504a.a(7011));
        lVar.f66574a = x31Var;
        lVar.f66577d = 7011;
        lVar.f66575b = new y31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetplaylist";
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetSelfHistoryList", "CgiFinderGetSelfHistoryList tabType: " + i16 + ", itemType: " + i17, null);
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        y31 resp = (y31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235497o, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
