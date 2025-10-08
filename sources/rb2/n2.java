package rb2;

import g32.i4;
import org.json.JSONObject;
import wq4.kd;
import wq4.ms2;
import wq4.ns2;
import wq4.oh5;

/* loaded from: classes.dex */
public final class n2 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final JSONObject f344017u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(String str, int i16, long j16, long j17, long j18, String userName, m2 m2Var, int i17, kotlin.jvm.internal.i iVar) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f344017u = new JSONObject();
        ms2 ms2Var = new ms2();
        ms2Var.set(1, i4.f235504a.b(11174, this.f338750n));
        ms2Var.set(2, str);
        ms2Var.set(3, Integer.valueOf(i16));
        ms2Var.set(4, Long.valueOf(j16));
        ms2Var.set(5, Long.valueOf(j17));
        ms2Var.set(6, Long.valueOf(j18));
        ms2Var.set(7, userName);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ms2Var;
        ns2 ns2Var = new ns2();
        ns2Var.set(0, new kd());
        kd kdVar = (kd) ns2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ns2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderupdatelivesongstate";
        lVar.f66577d = 11174;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344017u;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ns2 resp = (ns2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUpdateLiveSongState", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
