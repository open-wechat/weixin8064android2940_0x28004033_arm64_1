package xh4;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.kq2;
import wq4.kr2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/e;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class e extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        StringBuilder sb6 = new StringBuilder("invoke, reqData: ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        m2.j("MicroMsg.LiteAppJsApiFetchUniformReddotList", sb6.toString(), null);
        try {
            dz2.b bVar = new dz2.b();
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pathList")) != null) {
                if (!(jSONArrayOptJSONArray.length() > 0)) {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i16);
                        if (strOptString != null) {
                            bVar.k().add(y(strOptString));
                        }
                    }
                }
            }
            JSONObject json = bVar.toJson();
            json.putOpt("retCode", 0);
            m2.j("MicroMsg.LiteAppJsApiFetchUniformReddotList", "invoke, fetchUniformReddotListResult: " + json, null);
            this.f134947f.d(json, false);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiFetchUniformReddotList", e16, "invoke", new Object[0]);
            this.f134947f.a("Error");
        }
    }

    public final dz2.c y(String str) {
        kr2 kr2VarP0;
        dz2.c cVar = new dz2.c();
        cVar.k(str);
        cVar.o(false);
        if (x8.K0(str)) {
            return cVar;
        }
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0(str);
        dz2.a aVarZ = (raVarI0 == null || (kr2VarP0 = raVarI0.P0(str)) == null) ? null : z(str, raVarI0, kr2VarP0, raVarI0.K.size());
        if (aVarZ == null) {
            return cVar;
        }
        cVar.o(true);
        cVar.m(aVarZ);
        return cVar;
    }

    public final dz2.a z(String str, ra raVar, kr2 kr2Var, int i16) {
        dz2.a aVarZ;
        com.tencent.mm.protobuf.g byteString;
        try {
            dz2.a aVar = new dz2.a();
            String str2 = kr2Var.f403377i;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            aVar.s(str2);
            String field_tipsId = raVar.field_tipsId;
            kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
            aVar.w(field_tipsId);
            aVar.t(kr2Var.f403372d);
            String str4 = kr2Var.f403374f;
            if (str4 == null) {
                str4 = "";
            }
            aVar.x(str4);
            String str5 = kr2Var.f403375g;
            if (str5 == null) {
                str5 = "";
            }
            aVar.p(str5);
            aVar.r(kr2Var.f403373e);
            kq2 kq2VarK0 = raVar.K0();
            String strI = (kq2VarK0 == null || (byteString = kq2VarK0.getByteString(4)) == null) ? null : byteString.i();
            if (strI != null) {
                str3 = strI;
            }
            aVar.o(str3);
            aVar.u(raVar.N.getInteger(9));
            aVar.m(raVar.V0(false));
            if (!(str == null || str.length() == 0) && i16 > 0) {
                for (kr2 kr2Var2 : raVar.R0()) {
                    if (str.equals(kr2Var2.f403378m) && (aVarZ = z(kr2Var2.f403377i, raVar, kr2Var2, i16 - 1)) != null) {
                        aVar.k().add(aVarZ);
                    }
                }
            }
            return aVar;
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiFetchUniformReddotList", e16, "createRedDotDetail", new Object[0]);
            return null;
        }
    }
}
