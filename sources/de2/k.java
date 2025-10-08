package de2;

import com.tencent.mm.plugin.finder.live.plugin.w7;
import com.tencent.mm.plugin.finder.live.plugin.z7;
import qb2.o8;
import wq4.ty1;

/* loaded from: classes3.dex */
public final class k implements i62.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210418a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f210419b;

    public k(k4 k4Var, di5.l lVar) {
        this.f210418a = k4Var;
        this.f210419b = lVar;
    }

    @Override // i62.c0
    public void a(int i16, int i17, String str, ty1 resp) {
        z7 z7Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        k4 k4Var = this.f210418a;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "cancel random match: errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        di5.l lVar = this.f210419b;
        if (i16 == 0 && i17 == 0) {
            if (((zd2.d4) k4Var.c(zd2.d4.class)).p4() && (z7Var = k4Var.K) != null) {
                ah0.v.V(new w7(z7Var));
            }
            ((zd2.d4) k4Var.c(zd2.d4.class)).C = 0;
            ki0.v.f289678a.i(null);
            com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = k4Var.N;
            if (s3Var != null) {
                s3Var.C1();
            }
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        ((zd2.d4) k4Var.c(zd2.d4.class)).C = 0;
        long j16 = ((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getLong(0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onCloseRandomMatchMicFail errCode: " + i17 + " errType: " + i16 + " liveId: " + j16, null);
        ah0.z.a(np2.b.f313277b, "micpk_anchorCloseRandomMatchMicFail", false, null, null, false, false, new o8(i17, i16, j16), 60, null);
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
