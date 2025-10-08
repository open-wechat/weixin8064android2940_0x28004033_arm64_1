package qb2;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a */
    public static final b f334173a = new b();

    public final String a() throws JSONException {
        vi0.h hVarA;
        List list;
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb6 = new StringBuilder();
            vi0.d0 d0Var = vi0.d0.f381965a;
            vi0.k kVar = vi0.d0.f381967c;
            if (kVar != null && (hVarA = kVar.a(d.f334249a.c())) != null && (list = hVarA.f381996g) != null) {
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    vi0.i iVar = (vi0.i) obj;
                    if (i16 != 0) {
                        sb6.append(";");
                    }
                    d dVar = d.f334249a;
                    sb6.append(dVar.b(dVar.c(), iVar.f382003a, -1000));
                    i16 = i17;
                }
            }
            jSONObject.put("type", d.f334249a.c() + 1);
            jSONObject.put("result", sb6.toString());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.BeautySuitDataManager", e16.toString(), null);
            return "";
        }
    }
}
