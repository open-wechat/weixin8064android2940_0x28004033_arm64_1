package rb2;

import g32.i4;
import wq4.iz1;
import wq4.jz1;
import wq4.kd;

/* loaded from: classes.dex */
public final class f2 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343957u;

    public f2(long j16, long j17, String str, byte[] bArr, String str2) {
        super(null, 1, null);
        this.f343957u = "Finder.CgiFinderLuckyMoneyRewardNotify";
        iz1 iz1Var = new iz1();
        iz1Var.set(1, i4.f235504a.a(6671));
        iz1Var.set(5, Long.valueOf(j16));
        iz1Var.set(4, Long.valueOf(j17));
        iz1Var.set(6, str);
        iz1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        iz1Var.set(3, str2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = iz1Var;
        jz1 jz1Var = new jz1();
        jz1Var.set(0, new kd());
        lVar.f66575b = jz1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveredpacketrewardnotify";
        lVar.f66577d = 6671;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLuckyMoneyRewardNotify", "CgiFinderLuckyMoneyRewardNotify init liveId:" + iz1Var.getLong(5) + " sendId:" + iz1Var.getString(3), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        jz1 resp = (jz1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343957u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
