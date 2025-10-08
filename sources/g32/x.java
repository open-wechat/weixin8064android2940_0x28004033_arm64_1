package g32;

import android.content.Context;
import wq4.kd;
import wq4.oh5;
import wq4.qv0;
import wq4.rv0;

/* loaded from: classes.dex */
public final class x extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f235792t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(long j16, String finderUsername) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f235792t = "Finder.CgiFinderDelDraft";
        qv0 qv0Var = new qv0();
        qv0Var.set(1, Long.valueOf(j16));
        qv0Var.set(3, i4.f235504a.b(6662, this.f338750n));
        if (finderUsername.length() == 0) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderUsername = np2.c.e(context);
        }
        qv0Var.set(2, finderUsername);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = qv0Var;
        rv0 rv0Var = new rv0();
        rv0Var.set(0, new kd());
        kd kdVar = (kd) rv0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = rv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderdeldraft";
        lVar.f66577d = 6662;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderDelDraft", "init id:" + j16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        rv0 resp = (rv0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235792t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
