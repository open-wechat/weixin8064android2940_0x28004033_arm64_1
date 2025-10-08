package rb2;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.js0;
import wq4.kd;
import wq4.ks0;
import wq4.oh5;

/* loaded from: classes.dex */
public final class i extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343970u;

    /* renamed from: v, reason: collision with root package name */
    public final h f343971v;

    /* renamed from: w, reason: collision with root package name */
    public final js0 f343972w;

    /* renamed from: x, reason: collision with root package name */
    public final JSONObject f343973x;

    /* renamed from: y, reason: collision with root package name */
    public final JSONObject f343974y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j16, String finderUsername, long j17, String nonceId, int i16, h callback) throws JSONException {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f343970u = "Finder.CgiFinderCloseLive";
        this.f343971v = callback;
        js0 js0Var = new js0();
        this.f343972w = js0Var;
        JSONObject jSONObject = new JSONObject();
        this.f343973x = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        this.f343974y = jSONObject2;
        js0Var.set(1, Long.valueOf(j16));
        js0Var.set(2, finderUsername);
        js0Var.set(3, Long.valueOf(j17));
        js0Var.set(4, nonceId);
        js0Var.set(5, Integer.valueOf(i16));
        jSONObject2.put("liveId", j16);
        jSONObject2.put("objectId", j17);
        jSONObject.put(d4.COL_USERNAME, js0Var.getString(2));
        jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = js0Var;
        ks0 ks0Var = new ks0();
        ks0Var.set(0, new kd());
        kd kdVar = (kd) ks0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ks0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercloselive";
        lVar.f66577d = q51.g0.CTRL_INDEX;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderCloseLive", "CgiFinderCloseLive init liveId:" + js0Var.getLong(1) + ", username:" + js0Var.getString(2) + ",objectId:" + js0Var.getLong(3) + ",nonceId:" + js0Var.getString(4) + ",scene:" + js0Var.getInteger(5), null);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343973x;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f343974y;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ks0 resp = (ks0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f343970u;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "close live result:" + ah0.b0.g(resp), null);
        }
        xc3.r.INSTANCE.q1(this.f343972w.getLong(1));
        qb2.s0 s0Var = (qb2.s0) this.f343971v;
        s0Var.getClass();
        di5.s sVar = s0Var.f334881b;
        if (i16 == 0 && i17 == 0) {
            if (sVar != null) {
                sVar.v(Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(i16), str == null ? "" : str, resp);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(s0Var.f334880a.f334293d, "close live room failed", null);
            if (sVar != null) {
                sVar.v(Boolean.FALSE, Integer.valueOf(i17), Integer.valueOf(i16), str == null ? "" : str, resp);
            }
        }
    }
}
