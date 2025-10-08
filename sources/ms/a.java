package ms;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f306462a = new LinkedHashMap();

    public static final b a(int i16) {
        b bVar = new b();
        bVar.f306463a = 3;
        String string = new JSONObject().put("errCode", i16).toString();
        o.f(string, "toString(...)");
        bVar.f306464b = string;
        return bVar;
    }

    public static final b b(int i16) {
        b bVar = new b();
        bVar.f306463a = 2;
        String string = new JSONObject().put("errCode", i16).toString();
        o.f(string, "toString(...)");
        bVar.f306464b = string;
        return bVar;
    }

    public static final b c(int i16, int i17, String str, int i18) throws JSONException {
        b bVar = new b();
        bVar.f306463a = 5;
        JSONObject jSONObjectPut = new JSONObject().put("errCode", i16).put("errType", i17);
        if (str == null) {
            str = "";
        }
        String string = jSONObjectPut.put("errMsg", str).put("cgiType", i18).toString();
        o.f(string, "toString(...)");
        bVar.f306464b = string;
        return bVar;
    }

    public static final b d(int i16) {
        b bVar = new b();
        bVar.f306463a = 1;
        String string = new JSONObject().put("errCode", i16).toString();
        o.f(string, "toString(...)");
        bVar.f306464b = string;
        return bVar;
    }

    public static final void e(long j16, b bVar) {
        Long lValueOf = Long.valueOf(j16);
        Map map = f306462a;
        if (bVar == null) {
            bVar = new b();
        }
        map.put(lValueOf, bVar);
    }
}
