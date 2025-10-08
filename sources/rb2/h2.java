package rb2;

import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kd;
import wq4.o72;
import wq4.oh5;
import wq4.p72;

/* loaded from: classes.dex */
public final class h2 extends y {

    /* renamed from: u */
    public final String f343965u;

    /* renamed from: v */
    public final g2 f343966v;

    /* renamed from: w */
    public final o72 f343967w;

    /* renamed from: x */
    public final JSONObject f343968x;

    /* renamed from: y */
    public final JSONObject f343969y;

    public h2(long j16, long j17, String str, g2 g2Var) throws JSONException {
        super(null, 1, null);
        this.f343965u = "Finder.CgiFinderManualCloseLive";
        this.f343966v = g2Var;
        o72 o72Var = new o72();
        this.f343967w = o72Var;
        JSONObject jSONObject = new JSONObject();
        this.f343968x = jSONObject;
        this.f343969y = new JSONObject();
        o72Var.set(1, Long.valueOf(j16));
        o72Var.set(2, np2.c.f(this.f338750n));
        o72Var.set(3, Long.valueOf(j17));
        o72Var.set(4, str);
        jSONObject.put("liveId", j16);
        jSONObject.put(d4.COL_USERNAME, o72Var.getString(2));
        jSONObject.put("object_id", j17);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o72Var;
        p72 p72Var = new p72();
        p72Var.set(0, new kd());
        kd kdVar = (kd) p72Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = p72Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermanualcloselive";
        lVar.f66577d = 5857;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderManualCloseLive", "CgiFinderManualCloseLive init liveId:" + o72Var.getLong(1) + ", objectId:" + o72Var.getLong(3) + ", nonceId:" + o72Var.getString(4) + ", finderUsername:" + o72Var.getString(2), null);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343968x;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343969y;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        p72 resp = (p72) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f343965u;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "close live result:" + ah0.b0.g(resp), null);
        }
        xc3.r.INSTANCE.q1(this.f343967w.getLong(1));
        g2 g2Var = this.f343966v;
        if (g2Var != null) {
            qb2.o1 o1Var = (qb2.o1) g2Var;
            di5.s sVar = o1Var.f334721b;
            if (i16 == 0 && i17 == 0) {
                if (sVar != null) {
                    sVar.v(Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(i16), str == null ? "" : str, resp);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(o1Var.f334720a.f334293d, "manual close live room failed", null);
                if (sVar != null) {
                    sVar.v(Boolean.FALSE, Integer.valueOf(i17), Integer.valueOf(i16), str == null ? "" : str, resp);
                }
            }
        }
    }
}
