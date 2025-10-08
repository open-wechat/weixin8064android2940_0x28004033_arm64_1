package rb2;

import g32.i4;
import org.json.JSONObject;
import wq4.kd;
import wq4.oh5;
import wq4.t21;
import wq4.u21;

/* loaded from: classes2.dex */
public final class v extends y {

    /* renamed from: u, reason: collision with root package name */
    public final u f344057u;

    /* renamed from: v, reason: collision with root package name */
    public final JSONObject f344058v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, long j16, u callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f344057u = callback;
        this.f344058v = new JSONObject();
        t21 t21Var = new t21();
        t21Var.set(1, i4.f235504a.b(11609, this.f338750n));
        t21Var.set(2, str == null ? "" : str);
        t21Var.set(3, Long.valueOf(j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = t21Var;
        u21 u21Var = new u21();
        u21Var.set(0, new kd());
        kd kdVar = (kd) u21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = u21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlivesonglist";
        lVar.f66577d = 11609;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344058v;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        u21 resp = (u21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveReward", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        u uVar = this.f344057u;
        if (uVar != null) {
            uVar.a(i16, i17, str, resp);
        }
    }
}
