package i62;

import com.tencent.mm.autogen.events.FinderLiveNoticeStateEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.g4;
import v52.j1;
import wq4.al2;
import wq4.aq0;
import wq4.kd;
import wq4.oh5;
import wq4.zp0;

/* loaded from: classes2.dex */
public final class a extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267298t;

    /* renamed from: u, reason: collision with root package name */
    public final String f267299u;

    /* renamed from: v, reason: collision with root package name */
    public final int f267300v;

    /* renamed from: w, reason: collision with root package name */
    public final String f267301w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String userName, String noticeId, int i16, al2 al2Var, Integer num) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        this.f267298t = userName;
        this.f267299u = noticeId;
        this.f267300v = i16;
        this.f267301w = "Finder.CgiFinderAudienceReserveLive";
        zp0 zp0Var = new zp0();
        g4.a(zp0Var, userName, noticeId, i16, 0L, null, null, num != null ? num.intValue() : -1, 0, null, null, 0, null, null, null, 16312, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zp0Var;
        aq0 aq0Var = new aq0();
        aq0Var.set(0, new kd());
        kd kdVar = (kd) aq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = aq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderaudiencereservelive";
        lVar.f66577d = 6276;
        k(lVar.a());
        m2.j("Finder.CgiFinderAudienceReserveLive", "init userName:" + userName + ", noticeId:" + noticeId + " ,optype:" + i16 + ", scene:" + num, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        aq0 resp = (aq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267301w, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        if (i16 == 0 && i17 == 0) {
            ((j1) bv4.n0.c(j1.class)).aa(this.f267298t, this.f267299u, this.f267300v == 1);
            FinderLiveNoticeStateEvent finderLiveNoticeStateEvent = new FinderLiveNoticeStateEvent();
            finderLiveNoticeStateEvent.f51633g.getClass();
            finderLiveNoticeStateEvent.e();
        }
    }
}
