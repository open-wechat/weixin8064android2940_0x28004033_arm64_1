package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.dm1;
import wq4.em1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class s extends qp2.j {

    /* renamed from: t */
    public final String f267349t;

    public /* synthetic */ s(long j16, long j17, int i16, String str, byte[] bArr, String str2, com.tencent.mm.protobuf.g gVar, String str3, String str4, String str5, int i17, kotlin.jvm.internal.i iVar) {
        this(j16, j17, i16, (i17 & 8) != 0 ? "" : str, (i17 & 16) != 0 ? null : bArr, str2, gVar, str3, str4, (i17 & 512) != 0 ? "" : str5);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        em1 resp = (em1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267349t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(long j16, long j17, int i16, String finderUsername, byte[] bArr, String jumpId, com.tencent.mm.protobuf.g gVar, String str, String str2, String ecSource) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(jumpId, "jumpId");
        kotlin.jvm.internal.o.g(ecSource, "ecSource");
        this.f267349t = "Finder.CgiFinderLiveGetJumpInfo";
        dm1 dm1Var = new dm1();
        dm1Var.set(1, i4.f235504a.a(6283));
        dm1Var.set(2, Long.valueOf(j16));
        dm1Var.set(3, Long.valueOf(j17));
        dm1Var.set(4, Integer.valueOf(i16));
        dm1Var.set(5, jumpId);
        dm1Var.set(6, gVar);
        dm1Var.set(7, ecSource);
        dm1Var.set(8, finderUsername);
        dm1Var.set(9, bArr != null ? com.tencent.mm.protobuf.g.b(bArr) : null);
        if (str != null) {
            dm1Var.set(10, com.tencent.mm.protobuf.g.c(str));
        }
        if (str2 != null) {
            dm1Var.set(11, com.tencent.mm.protobuf.g.c(str2));
        }
        dm1Var.set(12, 1);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = dm1Var;
        em1 em1Var = new em1();
        em1Var.set(0, new kd());
        kd kdVar = (kd) em1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = em1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetjumpinfo";
        lVar.f66577d = 6283;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetJumpInfo", "init liveId:" + j17 + ", objectId:" + j16 + '}', null);
    }
}
