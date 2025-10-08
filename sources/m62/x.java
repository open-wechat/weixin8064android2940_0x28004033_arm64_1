package m62;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.m4;
import nt0.kc;
import org.json.JSONObject;
import s00.x0;

/* loaded from: classes7.dex */
public final class x {

    /* renamed from: a */
    public static final x f302881a = new x();

    /* renamed from: b */
    public static final oh5.g f302882b = oh5.h.a(w.f302880d);

    public static final void a(x xVar, m4 m4Var) {
        xVar.getClass();
        m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "checkAndInsert ".concat(ah0.v.t(m4Var.field_liveId)), null);
        bv4.m mVarC = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0 x0Var = (x0) mVarC;
        long j16 = m4Var.field_liveId;
        v vVar = new v(m4Var);
        xb5.d dVar = xb5.d.f422270e;
        x0.g9(x0Var, j16, false, null, vVar, 1, null, null, null, 224, null);
    }

    public static final dd2.v b(x xVar) {
        xVar.getClass();
        return (dd2.v) ((oh5.n) f302882b).getValue();
    }

    public final m4 c(String str, JSONObject jSONObject) {
        try {
            m4 m4Var = new m4();
            m4Var.field_liveId = ah0.v.Y(jSONObject.getString("liveid"));
            m4Var.field_hostRoomId = str;
            m4Var.field_timeStamp = jSONObject.optLong("createtime", kc.e());
            m4Var.field_anchorWxUsername = jSONObject.getString("livesendername");
            m4Var.field_anchorFinderUsername = jSONObject.getString("liveusername");
            m4Var.field_anchorFinderNickname = jSONObject.getString("nickname");
            m4Var.field_finderObjectId = ah0.v.Y(jSONObject.getString("finderobjectid"));
            m4Var.field_finderNonceId = jSONObject.optString("findernonceid");
            if (m4Var.field_liveId != 0) {
                return m4Var;
            }
            m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "liveId invalid, json:" + jSONObject, null);
            return null;
        } catch (Throwable th6) {
            m2.n("Finder.FinderLiveTipsBarDataEventReceiver", th6, "jsonToBaseFinderLiveTipsBar", new Object[0]);
            ah0.z.a(np2.b.f313277b, "parseNewXmlToTipsBarData_item", false, null, null, false, false, null, 124, null);
            return null;
        }
    }
}
