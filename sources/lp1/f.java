package lp1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import jp1.u;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rd5.u0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class f {
    public f(i iVar) {
    }

    public static void b(f fVar, String sessionId, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        fVar.getClass();
        o.g(sessionId, "sessionId");
        fVar.d((c) g.f299045b.get(sessionId), z16, z17);
    }

    public static int o(f fVar, String sessionId, String key, String valueKey, Object value, u opeartionState, boolean z16, String tdName, String divider, int i16, Object obj) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if ((i16 & 16) != 0) {
            opeartionState = u.f281696d;
        }
        if ((i16 & 32) != 0) {
            z16 = false;
        }
        if ((i16 & 64) != 0) {
            tdName = "td";
        }
        if ((i16 & 128) != 0) {
            divider = "#";
        }
        fVar.getClass();
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(valueKey, "valueKey");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        o.g(tdName, "tdName");
        o.g(divider, "divider");
        ConcurrentHashMap concurrentHashMap = fVar.f(sessionId).f299033b;
        if (concurrentHashMap.get(key) == null) {
            concurrentHashMap.put(key, new JSONArray());
        }
        Object obj2 = concurrentHashMap.get(key);
        if (obj2 == null) {
            return 0;
        }
        JSONArray jSONArray = obj2 instanceof JSONArray ? (JSONArray) obj2 : null;
        if (jSONArray == null) {
            return 0;
        }
        if (z16) {
            jSONObjectOptJSONObject = new JSONObject();
            jSONArray.put(jSONObjectOptJSONObject);
            jSONObjectOptJSONObject.put(tdName, jSONArray.length());
        } else {
            jSONObjectOptJSONObject = jSONArray.optJSONObject(jSONArray.length() - 1);
        }
        if (jSONObjectOptJSONObject != null) {
            if (opeartionState == u.f281697e) {
                f fVar2 = g.f299044a;
                Object objOpt = jSONObjectOptJSONObject.opt(valueKey);
                if (objOpt == null) {
                    objOpt = 0;
                }
                if (fVar2.g(objOpt) && fVar2.g(value)) {
                    Object objOpt2 = jSONObjectOptJSONObject.opt(valueKey);
                    if (objOpt2 == null) {
                        objOpt2 = 0;
                    }
                    jSONObjectOptJSONObject.put(valueKey, fVar2.t(objOpt2) + fVar2.t(value));
                } else if (value instanceof String) {
                    if (jSONObjectOptJSONObject.opt(valueKey) instanceof String) {
                        jSONObjectOptJSONObject.put(valueKey, jSONObjectOptJSONObject.opt(valueKey) + divider + value);
                    } else {
                        jSONObjectOptJSONObject.put(valueKey, String.valueOf(value));
                    }
                }
            } else {
                jSONObjectOptJSONObject.put(valueKey, value);
            }
        }
        return jSONArray.length();
    }

    public final void a(String sessionId) {
        o.g(sessionId, "sessionId");
        ConcurrentHashMap concurrentHashMap = g.f299046c;
        if (concurrentHashMap.containsKey(sessionId)) {
            concurrentHashMap.remove(sessionId);
        }
    }

    public final void c(String sessionKey, String clazz, boolean z16) throws IllegalAccessException, InstantiationException {
        o.g(sessionKey, "sessionKey");
        o.g(clazz, "clazz");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) g.f299049f.get(sessionKey);
        if (concurrentHashMap != null) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                try {
                    Object objNewInstance = Class.forName(clazz).newInstance();
                    if (objNewInstance instanceof ql3.a) {
                        ((c) entry.getValue()).f299032a = (ql3.a) objNewInstance;
                        g.f299044a.d((c) entry.getValue(), z16, true);
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.StaticKvStat", "commitKey, clazz:" + clazz + " is error", e16);
                }
            }
        }
        g.f299049f.remove(sessionKey);
    }

    public final void d(c cVar, boolean z16, boolean z17) {
        if (cVar == null) {
            m2.e("MicroMsg.StaticKvStat", "commit  session is null ", null);
            return;
        }
        if (!z16 && cVar.f299034c.size() != 0) {
            int i16 = cVar.f299035d + 1;
            cVar.f299035d = i16;
            if (i16 > 20) {
                d(cVar, true, z17);
                return;
            } else {
                ((t0) t0.f344539d).j(new d(cVar, z16, z17), 100L);
                return;
            }
        }
        if (cVar.f299032a != null) {
            try {
                for (Map.Entry entry : cVar.f299033b.entrySet()) {
                    ql3.a aVar = cVar.f299032a;
                    o.d(aVar);
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    aVar.j(str, value instanceof a ? i0.t(entry.getValue().toString(), ",", "#", false, 4, null) : value instanceof String ? i0.t(entry.getValue().toString(), ",", "#", false, 4, null) : value instanceof JSONArray ? i0.t(entry.getValue().toString(), ",", ";", false, 4, null) : entry.getValue());
                }
                for (Map.Entry entry2 : cVar.f299036e.entrySet()) {
                    ql3.a aVar2 = cVar.f299032a;
                    o.d(aVar2);
                    String str2 = (String) entry2.getKey();
                    String string = ((JSONArray) entry2.getValue()).toString();
                    o.f(string, "toString(...)");
                    aVar2.j(str2, i0.r(string, ",", ";", false));
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.StaticKvStat", e16, " writeValue  error", new Object[0]);
            }
            ql3.a aVar3 = cVar.f299032a;
            o.d(aVar3);
            aVar3.k();
        }
        ConcurrentHashMap concurrentHashMap = cVar.f299034c;
        if (concurrentHashMap.size() > 0) {
            for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                if (((de5.c) entry3.getValue()).isDone()) {
                    ((de5.c) entry3.getValue()).cancel(true);
                }
            }
        }
        for (Map.Entry entry4 : g.f299045b.entrySet()) {
            if (o.b(entry4.getValue(), cVar)) {
                g.f299045b.remove(entry4.getKey());
                return;
            }
        }
    }

    public final Object e(String sessionId, String key) {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        return f(sessionId).f299033b.get(key);
    }

    public final c f(String sessionId) {
        o.g(sessionId, "sessionId");
        ReentrantLock reentrantLock = g.f299047d;
        reentrantLock.lock();
        c cVar = (c) g.f299045b.get(sessionId);
        if (cVar == null) {
            cVar = (c) g.f299046c.get(sessionId);
        }
        if (cVar == null) {
            cVar = new c();
            g.f299046c.put(sessionId, cVar);
        }
        reentrantLock.unlock();
        return cVar;
    }

    public final boolean g(Object obj) {
        return (obj instanceof Long) || (obj instanceof Integer);
    }

    public final void h(String sessionId, String clazz) throws IllegalAccessException, InstantiationException {
        o.g(sessionId, "sessionId");
        o.g(clazz, "clazz");
        ConcurrentHashMap concurrentHashMap = g.f299046c;
        c cVar = concurrentHashMap.containsKey(sessionId) ? (c) concurrentHashMap.get(sessionId) : new c();
        if (concurrentHashMap.containsKey(sessionId)) {
            concurrentHashMap.remove(sessionId);
        }
        Object objNewInstance = Class.forName(clazz).newInstance();
        if (!(objNewInstance instanceof ql3.a)) {
            String str = z.f182616a;
            return;
        }
        o.d(cVar);
        cVar.f299032a = (ql3.a) objNewInstance;
        ConcurrentHashMap concurrentHashMap2 = g.f299045b;
        if (concurrentHashMap2.containsKey(sessionId)) {
            m2.e("MicroMsg.StaticKvStat", "sessionid " + sessionId + " is duplicate, should remove it", null);
            concurrentHashMap2.remove(sessionId);
        }
        concurrentHashMap2.put(sessionId, cVar);
    }

    public final void i(String sessionId, String key, Object value) {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        k(sessionId, key, value, u.f281696d, "#");
    }

    public final void j(String sessionId, String key, Object value, u opeartionState) {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        k(sessionId, key, value, opeartionState, "#");
    }

    public final void k(String sessionId, String key, Object value, u opeartionState, String separator) throws JSONException {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        o.g(separator, "separator");
        l(f(sessionId), key, value, opeartionState, separator);
    }

    public final void l(c session, String key, Object value, u opeartionState, String separator) throws JSONException {
        o.g(session, "session");
        o.g(key, "key");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        o.g(separator, "separator");
        int iOrdinal = opeartionState.ordinal();
        ConcurrentHashMap concurrentHashMap = session.f299033b;
        if (iOrdinal == 0) {
            concurrentHashMap.put(key, value);
            return;
        }
        if (iOrdinal == 1) {
            Object obj = concurrentHashMap.get(key);
            if (obj == null) {
                concurrentHashMap.put(key, value);
                return;
            }
            if (g(obj) && g(value)) {
                value = Long.valueOf(t(obj) + t(value));
            } else if ((obj instanceof String) && (value instanceof String)) {
                value = obj + separator + value;
            } else {
                m2.e("MicroMsg.StaticKvStat", "report sessionid: key:" + key + " value:" + value + " is not long value,append failed", null);
            }
            concurrentHashMap.put(key, value);
            return;
        }
        if (iOrdinal == 2) {
            ConcurrentHashMap concurrentHashMap2 = session.f299036e;
            JSONArray jSONArray = (JSONArray) concurrentHashMap2.get(key);
            if (jSONArray == null) {
                jSONArray = new JSONArray();
                concurrentHashMap2.put(key, jSONArray);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", value);
            jSONObject.put("td", jSONArray.length() + 1);
            jSONArray.put(jSONObject);
            return;
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return;
            }
            if (concurrentHashMap.get(key) == null) {
                concurrentHashMap.put(key, new HashMap());
            }
            Object obj2 = concurrentHashMap.get(key);
            if (obj2 instanceof HashMap) {
                HashMap map = (HashMap) obj2;
                Integer num = (Integer) map.get(value);
                map.put(value, Integer.valueOf(num != null ? Integer.valueOf(num.intValue() + 1).intValue() : 1));
                return;
            }
            return;
        }
        Object obj3 = concurrentHashMap.get(key);
        if (obj3 == null) {
            concurrentHashMap.put(key, value);
            return;
        }
        if (g(obj3) && g(value)) {
            value = Long.valueOf(t(value) - t(obj3));
        } else {
            m2.e("MicroMsg.StaticKvStat", "report sessionid: key:" + key + " value:" + value + " is not long value,elapse failed", null);
        }
        concurrentHashMap.put(key, value);
    }

    public final void m(String sessionId, String key, Object valueKey, Object value, u opeartionState) {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(valueKey, "valueKey");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        n(sessionId, key, valueKey, value, opeartionState, ";");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(String sessionId, String key, Object valueKey, Object value, u opeartionState, String separator) {
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(valueKey, "valueKey");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        o.g(separator, "separator");
        ConcurrentHashMap concurrentHashMap = f(sessionId).f299033b;
        if (concurrentHashMap.get(key) == null) {
            concurrentHashMap.put(key, new a(separator));
        }
        Object obj = concurrentHashMap.get(key);
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (!aVar.containsKey(valueKey)) {
                aVar.put(valueKey, value);
                return;
            }
            if (u.f281701i == opeartionState) {
                aVar.put(valueKey, value);
                return;
            }
            if (u.f281697e == opeartionState) {
                StringBuilder sb6 = new StringBuilder();
                V v16 = aVar.get(valueKey);
                sb6.append(v16 instanceof String ? (String) v16 : null);
                sb6.append(separator);
                sb6.append(value);
                aVar.put(valueKey, sb6.toString());
            }
        }
    }

    public final void p(String sessionKey, String sessionId, String key, Object value) throws JSONException {
        o.g(sessionKey, "sessionKey");
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        r(sessionKey, sessionId, key, value, u.f281696d, "#");
    }

    public final void q(String sessionKey, String sessionId, String key, Object value, u opeartionState) throws JSONException {
        o.g(sessionKey, "sessionKey");
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        r(sessionKey, sessionId, key, value, opeartionState, "#");
    }

    public final void r(String sessionKey, String sessionId, String key, Object value, u opeartionState, String separator) throws JSONException {
        o.g(sessionKey, "sessionKey");
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(value, "value");
        o.g(opeartionState, "opeartionState");
        o.g(separator, "separator");
        ReentrantLock reentrantLock = g.f299048e;
        reentrantLock.lock();
        ConcurrentHashMap concurrentHashMap = g.f299049f;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(sessionKey);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(sessionKey, concurrentHashMap2);
        }
        c cVar = (c) concurrentHashMap2.get(sessionId);
        if (cVar == null) {
            cVar = new c();
            concurrentHashMap2.put(sessionId, cVar);
        }
        reentrantLock.unlock();
        l(cVar, key, value, opeartionState, separator);
    }

    public final void s(String sessionId, String key, di5.a callback) {
        ConcurrentHashMap concurrentHashMap;
        o.g(sessionId, "sessionId");
        o.g(key, "key");
        o.g(callback, "callback");
        c cVar = (c) g.f299045b.get(sessionId);
        if (cVar == null || (concurrentHashMap = cVar.f299034c) == null) {
            return;
        }
        u0 u0Var = t0.f344539d;
        e eVar = new e(sessionId, key, callback, concurrentHashMap);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarJ = t0Var.j(eVar, 0L);
        o.f(cVarJ, "execute(...)");
        concurrentHashMap.put(key, cVarJ);
    }

    public final long t(Object obj) {
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        o.e(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }
}
