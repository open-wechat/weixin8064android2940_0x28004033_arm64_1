package rb2;

import android.content.Context;
import g32.i4;
import wq4.j32;
import wq4.k32;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class a2 extends y {

    /* renamed from: u */
    public final z1 f343931u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(long j16, long j17, int i16, String verificationId, z1 z1Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(verificationId, "verificationId");
        this.f343931u = z1Var;
        j32 j32Var = new j32();
        j32Var.set(4, Long.valueOf(j16));
        j32Var.set(3, Long.valueOf(j17));
        j32Var.set(5, Integer.valueOf(i16));
        j32Var.set(6, verificationId);
        j32Var.set(1, i4.f235504a.a(5281));
        j32Var.set(2, np2.c.f(this.f338750n));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = j32Var;
        k32 k32Var = new k32();
        k32Var.set(0, new kd());
        kd kdVar = (kd) k32Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = k32Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesuspiciousverify";
        lVar.f66577d = 5281;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveSuspiciousVerify", "init: liveId:" + j16 + ", objectId:" + j17 + ", scene:" + i16 + ", verification_id:" + verificationId, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        k32 resp = (k32) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveSuspiciousVerify", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        z1 z1Var = this.f343931u;
        if (z1Var != null) {
            qb2.z zVar = (qb2.z) z1Var;
            boolean z16 = zVar.f335174a;
            qb2.f0 f0Var = zVar.f335175b;
            if (!z16) {
                f0Var.d(false);
                return;
            }
            if (i16 == 0 && i17 == 0) {
                if (f0Var.f334326c != 4) {
                    ah0.v.V(new qb2.a0(f0Var));
                    return;
                }
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = f0Var.f334325b;
                Context context = k0Var != null ? k0Var.getContext() : null;
                if (context == null) {
                    return;
                }
                ah0.v.V(new qb2.b0(context, f0Var));
            }
        }
    }
}
