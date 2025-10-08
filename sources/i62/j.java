package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.kd;
import wq4.mq0;
import wq4.nq0;
import wq4.oh5;

/* loaded from: classes.dex */
public final class j extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267329t;

    /* renamed from: u, reason: collision with root package name */
    public final i f267330u;

    /* renamed from: v, reason: collision with root package name */
    public final mq0 f267331v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j16, long j17, String audienceUsername, int i16, boolean z16, i callback) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(audienceUsername, "audienceUsername");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f267329t = "Finder.CgiFinderLiveBanComment";
        this.f267330u = callback;
        mq0 mq0Var = new mq0();
        this.f267331v = mq0Var;
        mq0Var.set(2, Long.valueOf(j16));
        mq0Var.set(3, Long.valueOf(j17));
        mq0Var.set(4, audienceUsername);
        mq0Var.set(5, Integer.valueOf(i16));
        mq0Var.set(6, Boolean.valueOf(z16));
        mq0Var.set(1, i4.f235504a.a(6656));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = mq0Var;
        nq0 nq0Var = new nq0();
        nq0Var.set(0, new kd());
        kd kdVar = (kd) nq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = nq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbanlivecomment";
        lVar.f66577d = 6656;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveBanComment", "CgiFinderLiveBanComment init " + mq0Var.getLong(2) + ',' + mq0Var.getString(4), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        nq0 resp = (nq0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267329t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        mq0 mq0Var = this.f267331v;
        i iVar = this.f267330u;
        if (i16 == 0 && i17 == 0) {
            iVar.b(mq0Var.getBoolean(6));
        } else {
            iVar.a(i16, i17, str, mq0Var.getBoolean(6));
        }
    }
}
