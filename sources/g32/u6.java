package g32;

import p62.pb;
import wq4.fy1;
import wq4.tv1;
import wq4.uv1;

/* loaded from: classes2.dex */
public final class u6 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235747g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235748h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(String anchorUserName, String noticeId) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivenoticeqrcode";
        lVar.f66577d = 4214;
        tv1 tv1Var = new tv1();
        tv1Var.set(2, anchorUserName);
        tv1Var.set(3, noticeId);
        pb pbVar = pb.f325059a;
        tv1Var.set(4, Integer.valueOf(pb.f325060b));
        tv1Var.set(1, i4.f235504a.a(4214));
        uv1 uv1Var = new uv1();
        lVar.f66574a = tv1Var;
        lVar.f66575b = uv1Var;
        this.f235747g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneGetLiveNoticeQrCode", "NetSceneGetLiveNoticeQrCode init userName:" + anchorUserName + ", noticeId:" + noticeId + ' ', null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneGetLiveNoticeQrCode", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        fy1 fy1Var = (fy1) O().getCustom(7);
        if (fy1Var != null) {
            pb.f325059a.c(fy1Var.getInteger(2), fy1Var.getBoolean(1), fy1Var.getList(0));
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235748h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final uv1 O() {
        com.tencent.mm.modelbase.o oVar = this.f235747g;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("rr");
            throw null;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveNoticeQRCodeResponse");
        return (uv1) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235748h = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f235747g;
        if (oVar != null) {
            return dispatch(sVar, oVar, this);
        }
        kotlin.jvm.internal.o.o("rr");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4214;
    }
}
