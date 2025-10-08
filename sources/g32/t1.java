package g32;

import wq4.az1;
import wq4.kd;
import wq4.oh5;
import wq4.zy1;

/* loaded from: classes2.dex */
public final class t1 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(String activityId, String str, byte[] bArr, long j16, long j17, String str2, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        super(null, null, 3, null);
        String finderUsername = (i17 & 2) != 0 ? "" : str;
        byte[] bArr2 = (i17 & 4) != 0 ? null : bArr;
        long j18 = (i17 & 8) != 0 ? 0L : j16;
        long j19 = (i17 & 16) == 0 ? j17 : 0L;
        String noticeId = (i17 & 32) == 0 ? str2 : "";
        boolean z17 = (i17 & 128) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(activityId, "activityId");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        zy1 zy1Var = new zy1();
        zy1Var.set(1, i4.f235504a.a(11745));
        zy1Var.set(2, activityId);
        zy1Var.set(4, Long.valueOf(j18));
        zy1Var.set(5, com.tencent.mm.protobuf.g.b(bArr2));
        zy1Var.set(3, Long.valueOf(j19));
        zy1Var.set(6, noticeId);
        zy1Var.set(7, Integer.valueOf(i16));
        zy1Var.set(8, finderUsername);
        zy1Var.set(9, Boolean.valueOf(z17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zy1Var;
        az1 az1Var = new az1();
        az1Var.set(0, new kd());
        kd kdVar = (kd) az1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = az1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivereceiveconcertticket";
        lVar.f66577d = 11745;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        az1 resp = (az1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
    }
}
