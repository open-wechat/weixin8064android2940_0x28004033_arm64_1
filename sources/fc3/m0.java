package fc3;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class m0 implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f227748a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f227749b;

    public m0(n0 n0Var, Map map) {
        this.f227749b = n0Var;
        this.f227748a = map;
    }

    @Override // oq1.b
    public void a(long j16, String str, Map map) throws JSONException {
        Object obj;
        Object obj2;
        String str2 = "newlife_" + str;
        HashMap map2 = new HashMap();
        boolean zEquals = "session_in".equals(str);
        Map map3 = this.f227748a;
        n0 n0Var = this.f227749b;
        if (zEquals) {
            n0Var.f227761p = Long.valueOf(j16);
            if (n0.aa(n0Var, str, map).booleanValue()) {
                return;
            }
            for (String str3 : map3.keySet()) {
                if (!ym5.l.e(str3) && (obj2 = map3.get(str3)) != null) {
                    map2.put(str3, obj2);
                }
            }
            String strDa = n0.da(n0Var, map);
            if (strDa != null) {
                map2.put("newlife_sdk_sessionId", strDa);
            }
            map2.put("in_time", Long.valueOf(j16));
            n0Var.ya(str2, null, map2, false);
            return;
        }
        if ("session_out".equals(str)) {
            Long l16 = n0Var.f227761p;
            Long lValueOf = Long.valueOf(j16);
            n0Var.getClass();
            if (l16.longValue() > 0 && lValueOf.longValue() > 0 && lValueOf.longValue() >= l16.longValue()) {
                n0Var.f227762q = Long.valueOf(n0Var.f227762q.longValue() + (lValueOf.longValue() - l16.longValue()));
            }
            if (n0.aa(n0Var, str, map).booleanValue()) {
                return;
            }
            for (String str4 : map3.keySet()) {
                if (!ym5.l.e(str4) && (obj = map3.get(str4)) != null) {
                    map2.put(str4, obj);
                }
            }
            String strDa2 = n0.da(n0Var, map);
            if (strDa2 != null) {
                map2.put("newlife_sdk_sessionId", strDa2);
            }
            map2.put("stay_time_ms", n0Var.f227762q);
            map2.put("out_time", Long.valueOf(j16));
            n0Var.f227761p = 0L;
            n0Var.f227762q = 0L;
            n0Var.ya(str2, null, map2, false);
        }
    }
}
