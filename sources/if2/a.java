package if2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.jvm.internal.o;
import wq4.al2;
import wq4.gn0;
import wq4.hn0;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class a extends zo.d {

    /* renamed from: o, reason: collision with root package name */
    public final int f269756o;

    /* renamed from: p, reason: collision with root package name */
    public final int f269757p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(al2 al2Var, String finderUsername, String finderMemberTicket, int i16, com.tencent.mm.protobuf.g gVar, int i17) {
        super(null, 1, 0 == true ? 1 : 0);
        o.g(finderUsername, "finderUsername");
        o.g(finderMemberTicket, "finderMemberTicket");
        this.f269756o = i16;
        this.f269757p = i17;
        l lVar = new l();
        gn0 gn0Var = new gn0();
        gn0Var.f400089d = i4.f235504a.b(7439, al2Var);
        gn0Var.f400090e = finderUsername;
        gn0Var.f400091f = finderMemberTicket;
        gn0Var.f400092g = gVar;
        gn0Var.f400093h = i16;
        lVar.f66574a = gn0Var;
        hn0 hn0Var = new hn0();
        hn0Var.setBaseResponse(new kd());
        kd baseResponse = hn0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = hn0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/fetchfindermemberfeedpreview";
        lVar.f66577d = 7439;
        k(lVar.a());
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        hn0 resp = (hn0) fVar;
        o.g(resp, "resp");
        m2.j("FinderFetchMemberFeedPreviewCgi", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
