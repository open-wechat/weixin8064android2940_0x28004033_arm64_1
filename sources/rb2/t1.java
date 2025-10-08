package rb2;

import com.tencent.trtc.TRTCCloudDef;
import g32.i4;
import qb2.de;
import qb2.kb;
import qb2.nc;
import wq4.jp1;
import wq4.kd;
import wq4.lz1;
import wq4.mz1;
import wq4.oh5;
import wq4.tz3;

/* loaded from: classes3.dex */
public final class t1 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final s1 f344054u;

    /* renamed from: v, reason: collision with root package name */
    public final String f344055v;

    public t1(long j16, long j17, String str, byte[] bArr, int i16, String str2, s1 s1Var) {
        super(null, 1, null);
        this.f344054u = s1Var;
        this.f344055v = "Finder.CgiFinderLiveRefreshMic";
        lz1 lz1Var = new lz1();
        lz1Var.set(3, Long.valueOf(j16));
        lz1Var.set(1, i4.f235504a.a(4180));
        lz1Var.set(4, Long.valueOf(j17));
        lz1Var.set(5, str);
        lz1Var.set(7, np2.c.f(this.f338750n));
        lz1Var.set(6, Integer.valueOf(i16));
        lz1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        lz1Var.set(8, str2);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lz1Var;
        mz1 mz1Var = new mz1();
        mz1Var.set(0, new kd());
        kd kdVar = (kd) mz1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = mz1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliverefreshmicwithaudience";
        lVar.f66577d = 4180;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveRefreshMic", "liveId:" + lz1Var.getLong(3) + " objectId:" + lz1Var.getLong(4) + " objectNonceId:" + lz1Var.getString(5) + " scene:" + lz1Var.getInteger(6) + " mic_sdk_user_id:" + lz1Var.getString(8), null);
        k(oVarA);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        tz3 tz3Var;
        ni0.s sVarQ0;
        vh0.i iVar;
        jp1 jp1Var;
        mz1 resp = (mz1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        TRTCCloudDef.TRTCParams tRTCParams = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f344055v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        s1 s1Var = this.f344054u;
        if (s1Var != null) {
            kb kbVar = (kb) s1Var;
            nc ncVar = nc.f334681a;
            StringBuilder sb6 = new StringBuilder("handleRefreshMicResp errCode:");
            sb6.append(i17);
            sb6.append(", errType:");
            sb6.append(i16);
            sb6.append(", curData:");
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            boolean z16 = false;
            sb6.append((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
            if (i16 == 0 && i17 == 0 && (tz3Var = (tz3) resp.getCustom(1)) != null) {
                zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
                if (x0Var2 != null) {
                    x0Var2.f444316p = tz3Var;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "handleRefreshMicResp updatePrivateMapKey", null);
                th0.q qVar = th0.q.Q1;
                if (qVar != null) {
                    if (qVar == null) {
                        th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
                    }
                    th0.q qVar2 = th0.q.Q1;
                    kotlin.jvm.internal.o.d(qVar2);
                    qVar2.J0(tz3Var.f411176i.i());
                } else {
                    di0.b bVar = di0.b.T1;
                    if (bVar != null) {
                        if (bVar == null) {
                            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
                            di0.b.T1 = new di0.b();
                        }
                        di0.b bVar2 = di0.b.T1;
                        kotlin.jvm.internal.o.d(bVar2);
                        bVar2.J0(tz3Var.f411176i.i());
                    } else if (ncVar.q0() != null && (sVarQ0 = ncVar.q0()) != null) {
                        sVarQ0.J0(tz3Var.f411176i.i());
                    }
                }
                zd2.x0 x0Var3 = (zd2.x0) ncVar.i(zd2.x0.class);
                if (x0Var3 != null && (iVar = x0Var3.f444319s) != null) {
                    tRTCParams = iVar.f381703a;
                }
                if (tRTCParams != null) {
                    tRTCParams.privateMapKey = tz3Var.f411176i.i();
                }
                ncVar.p0(tz3Var);
                z16 = true;
            }
            de deVar = nc.f334692f0;
            if (deVar != null) {
                deVar.a();
            }
            if (z16) {
                long j16 = (kbVar.f334576a.f444316p.f411180p - 60) * 1000;
                if (j16 < 60000) {
                    j16 = 60000;
                }
                ncVar.O(j16);
            }
        }
    }
}
