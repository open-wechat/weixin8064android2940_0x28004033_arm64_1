package g73;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f236582a = new LinkedHashMap();

    public static final c a(int i16, int i17, String str, int i18) {
        c cVar = new c();
        cVar.f236583a = 5;
        cVar.f236584b = new JSONObject().put("errType", i16).put("errCode", i17).put("errMsg", str).put("field_retCode", i18).toString();
        return cVar;
    }

    public static final c b(int i16) {
        c cVar = new c();
        cVar.f236583a = 6;
        cVar.f236584b = new JSONObject().put("errCode", i16).toString();
        return cVar;
    }

    public static final c c(int i16, int i17, String str) {
        c cVar = new c();
        cVar.f236583a = 2;
        cVar.f236584b = new JSONObject().put("errType", i16).put("errCode", i17).put("errMsg", str).toString();
        return cVar;
    }

    public static final c d(int i16, int i17) {
        c cVar = new c();
        cVar.f236583a = 1;
        cVar.f236584b = new JSONObject().put("errType", i16).put("errCode", i17).toString();
        return cVar;
    }
}
