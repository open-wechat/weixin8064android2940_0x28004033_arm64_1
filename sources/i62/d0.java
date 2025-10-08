package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.sy1;
import wq4.ty1;

/* loaded from: classes2.dex */
public final class d0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final c0 f267311t;

    /* renamed from: u, reason: collision with root package name */
    public final String f267312u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(byte[] bArr, long j16, long j17, String objectNonceId, String finderUserName, int i16, int i17, c0 c0Var) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f267311t = c0Var;
        this.f267312u = "Finder.CgiFinderLiveRandomMic";
        sy1 sy1Var = new sy1();
        sy1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        sy1Var.set(3, Long.valueOf(j16));
        sy1Var.set(4, Long.valueOf(j17));
        sy1Var.set(5, objectNonceId);
        sy1Var.set(6, finderUserName);
        sy1Var.set(1, i4.f235504a.a(4136));
        sy1Var.set(7, Integer.valueOf(i16));
        sy1Var.set(8, Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = sy1Var;
        ty1 ty1Var = new ty1();
        ty1Var.set(0, new kd());
        kd kdVar = (kd) ty1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ty1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliverandommic";
        lVar.f66577d = 4136;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveRandomMic", "init: liveId:" + sy1Var.getLong(3) + ", objectId:" + sy1Var.getLong(4) + ", objectNonceId:" + sy1Var.getString(5) + ", finderUserName:" + sy1Var.getString(6) + ", opCode:" + sy1Var.getInteger(7) + ", applyPos:" + sy1Var.getInteger(8), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ty1 resp = (ty1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267312u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        c0 c0Var = this.f267311t;
        if (c0Var != null) {
            c0Var.a(i16, i17, str, resp);
        }
    }
}
