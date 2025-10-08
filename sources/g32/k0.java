package g32;

import wq4.al2;
import wq4.fl1;
import wq4.gl1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class k0 extends qp2.j {
    /* JADX WARN: Illegal instructions before constructor call */
    public k0(String activityId, String str, byte[] bArr, long j16, long j17, String str2, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        String finderUsername = (i17 & 2) != 0 ? "" : str;
        al2 al2Var = null;
        byte b16 = 0;
        byte b17 = 0;
        byte[] bArr2 = (i17 & 4) != 0 ? null : bArr;
        long j18 = (i17 & 8) != 0 ? 0L : j16;
        long j19 = (i17 & 16) == 0 ? j17 : 0L;
        String noticeId = (i17 & 32) == 0 ? str2 : "";
        boolean z17 = (i17 & 128) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(activityId, "activityId");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        super(al2Var, b17 == true ? 1 : 0, 3, b16 == true ? 1 : 0);
        fl1 fl1Var = new fl1();
        fl1Var.set(1, i4.f235504a.a(10635));
        fl1Var.set(2, activityId);
        fl1Var.set(4, Long.valueOf(j18));
        fl1Var.set(5, com.tencent.mm.protobuf.g.b(bArr2));
        fl1Var.set(3, Long.valueOf(j19));
        fl1Var.set(6, noticeId);
        fl1Var.set(7, Integer.valueOf(i16));
        fl1Var.set(8, finderUsername);
        fl1Var.set(9, Boolean.valueOf(z17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fl1Var;
        gl1 gl1Var = new gl1();
        gl1Var.set(0, new kd());
        kd kdVar = (kd) gl1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = gl1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetconcertticket";
        lVar.f66577d = 10635;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gl1 resp = (gl1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
    }
}
