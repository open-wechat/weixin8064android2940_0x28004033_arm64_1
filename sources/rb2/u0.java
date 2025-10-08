package rb2;

import g32.i4;
import java.util.LinkedList;
import java.util.List;
import wq4.kd;
import wq4.nn1;
import wq4.oh5;
import wq4.on1;

/* loaded from: classes.dex */
public final class u0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344056u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(long j16, long j17, String nonceId, byte[] bArr, int i16, List sendIdList) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sendIdList, "sendIdList");
        this.f344056u = "Finder.CgiFinderLiveGetRedPacketInfo";
        nn1 nn1Var = new nn1();
        nn1Var.set(5, Long.valueOf(j16));
        nn1Var.set(4, Long.valueOf(j17));
        nn1Var.set(6, nonceId);
        nn1Var.set(1, i4.f235504a.a(6271));
        nn1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        nn1Var.set(7, np2.c.f(this.f338750n));
        nn1Var.set(8, Integer.valueOf(i16));
        LinkedList list = nn1Var.getList(3);
        if (list != null) {
            list.addAll(sendIdList);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = nn1Var;
        on1 on1Var = new on1();
        on1Var.set(0, new kd());
        kd kdVar = (kd) on1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = on1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetredpacketinfo";
        lVar.f66577d = 6271;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetRedPacketInfo", "CgiFinderLiveGetRedPacketInfo, init liveId:" + nn1Var.getLong(5) + ", objectId:" + nn1Var.getLong(4) + ", nonceId:" + nn1Var.getString(6) + ", send_id_list:" + nn1Var.getList(3), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        on1 resp = (on1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344056u, "CgiFinderLiveGetRedPacketInfo [onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ",result:" + ah0.b0.g(resp), null);
    }
}
