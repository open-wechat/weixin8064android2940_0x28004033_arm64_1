package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.iy1;
import wq4.jy1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class d extends qp2.j {

    /* renamed from: t */
    public final String f267310t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String activityId) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(activityId, "activityId");
        this.f267310t = "Finder.CgiFinderLiveActivitiyClickReport";
        iy1 iy1Var = new iy1();
        iy1Var.set(3, activityId);
        iy1Var.set(4, 1);
        iy1Var.set(2, np2.c.f(this.f338750n));
        iy1Var.set(1, i4.f235504a.a(5246));
        m2.j("Finder.CgiFinderLiveActivitiyClickReport", "CgiFinderLiveActivitiyClickReport init " + activityId + '}', null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = iy1Var;
        jy1 jy1Var = new jy1();
        jy1Var.set(0, new kd());
        kd kdVar = (kd) jy1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = jy1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivequestactivityclickreport";
        lVar.f66577d = 5246;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        jy1 resp = (jy1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267310t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
