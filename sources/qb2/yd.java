package qb2;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class yd {

    /* renamed from: a, reason: collision with root package name */
    public static final yd f335173a = new yd();

    public final String a(int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        List list;
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        sh0.f fVar = v0Var != null ? v0Var.f221503t : null;
        sh0.t tVar = fVar instanceof sh0.t ? (sh0.t) fVar : null;
        boolean z16 = tVar != null ? tVar.f356122g : false;
        vi0.i1 i1Var = vi0.i1.f382029a;
        ae aeVar = ae.f334170a;
        vi0.w0 w0VarB = i1Var.b(aeVar.d());
        if (w0VarB == null || (str = w0VarB.f382101a) == null) {
            str = "";
        }
        int i17 = aeVar.i(aeVar.d(), 1);
        int i18 = z16 ? 0 : aeVar.i(aeVar.d(), 2);
        vi0.t0 t0Var = vi0.t0.f382084a;
        ri0.b bVar = nc.f334711w;
        if (bVar == null || (str2 = bVar.f346116a) == null) {
            str2 = "";
        }
        vi0.i0 i0VarB = t0Var.b(str2);
        if (i0VarB == null || (str3 = i0VarB.f382021a) == null) {
            str3 = "";
        }
        ri0.b bVar2 = nc.f334711w;
        int i19 = bVar2 != null ? bVar2.f346118c : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            if (i16 != 0) {
                jSONObject.put("result", i16);
            }
            jSONObject.put("Beautytype", str);
            jSONObject.put("Beautyvalue", i17);
            jSONObject.put("beautyFiltervalue", i18);
            jSONObject.put("Filtertype", str3);
            jSONObject.put("Filtervalue", i19);
            jSONObject.put("type", 1);
            jSONObject.put("model_type", str);
            StringBuilder sb6 = new StringBuilder();
            vi0.w0 w0VarB2 = i1Var.b(str);
            if (w0VarB2 != null && (list = w0VarB2.f382110j) != null) {
                int i26 = 0;
                for (Object obj : list) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    vi0.x0 x0Var = (vi0.x0) obj;
                    if (i26 != 0) {
                        sb6.append("#");
                    }
                    sb6.append(x0Var.f382112a);
                    sb6.append(":");
                    sb6.append(ae.f334170a.h(str, x0Var.f382117f));
                    i26 = i27;
                }
            }
            jSONObject.put("detail_set_list", sb6.toString());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MakeupSuitDataManager", e16.toString(), null);
            return "";
        }
    }
}
