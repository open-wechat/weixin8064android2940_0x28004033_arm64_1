package rb2;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g32.i4;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kd;
import wq4.oh1;
import wq4.oh5;
import wq4.ph1;
import wq4.xa1;

/* loaded from: classes2.dex */
public final class k extends y {

    /* renamed from: u, reason: collision with root package name */
    public final j f343983u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343984v;

    /* renamed from: w, reason: collision with root package name */
    public final JSONObject f343985w;

    /* renamed from: x, reason: collision with root package name */
    public final JSONObject f343986x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, long j17, String str, byte[] bArr, int i16, xa1 msg, j jVar) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f343983u = jVar;
        this.f343984v = "Finder.CgiFinderCloseLiveMic";
        this.f343985w = new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.f343986x = jSONObject;
        oh1 oh1Var = new oh1();
        oh1Var.set(4, Long.valueOf(j16));
        oh1Var.set(1, i4.f235504a.a(4142));
        oh1Var.set(5, Long.valueOf(j17));
        oh1Var.set(6, str);
        oh1Var.set(8, np2.c.f(this.f338750n));
        oh1Var.set(7, Integer.valueOf(i16));
        oh1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        oh1Var.set(3, msg);
        jSONObject.put("liveId", j16);
        jSONObject.put("objectId", j17);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, oh1Var.getInteger(7));
        jSONObject.put(d4.COL_USERNAME, oh1Var.getString(8));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = oh1Var;
        ph1 ph1Var = new ph1();
        ph1Var.set(0, new kd());
        kd kdVar = (kd) ph1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ph1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveclosemicwithaudience";
        lVar.f66577d = 4142;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderCloseLiveMic", "liveId:" + oh1Var.getLong(4) + " objectId:" + oh1Var.getLong(5) + " objectNonceId:" + oh1Var.getString(6) + " scene:" + oh1Var.getInteger(7), null);
        k(oVarA);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343985w;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343986x;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ph1 resp = (ph1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343984v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        j jVar = this.f343983u;
        if (jVar != null) {
            jVar.a(i16, i17, str, resp);
        }
    }
}
