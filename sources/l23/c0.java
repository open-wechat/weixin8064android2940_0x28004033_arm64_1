package l23;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c1;

/* loaded from: classes8.dex */
public abstract class c0 {

    /* renamed from: a */
    public e f295323a;

    /* renamed from: b */
    public m23.c f295324b;

    /* renamed from: c */
    public String f295325c;

    public final m23.c e() {
        m23.c cVar = this.f295324b;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("meta");
        throw null;
    }

    public abstract String f();

    public abstract boolean g();

    public final a0 h(int i16, String str) throws JSONException {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = false;
        if (str != null && !wk5.i0.w(str, "fail", false)) {
            z16 = true;
        }
        if (z16) {
            str = "fail " + str;
        }
        a0 a0Var = new a0();
        a0Var.put("errCode", i16);
        a0Var.put("errMsg", f() + ':' + str);
        return a0Var;
    }

    public final a0 i(z error) {
        kotlin.jvm.internal.o.g(error, "error");
        return j(error, "");
    }

    public final a0 j(z error, String errMsg) throws JSONException {
        kotlin.jvm.internal.o.g(error, "error");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String strConcat = error.f295378b + ' ' + errMsg;
        int i16 = error.f295377a;
        if (i16 != 0 && !wk5.i0.x(strConcat, "fail", false, 2, null)) {
            strConcat = "fail ".concat(strConcat);
        }
        a0 a0Var = new a0();
        a0Var.put("errCode", i16);
        a0Var.put("errMsg", f() + ':' + strConcat);
        return a0Var;
    }

    public final a0 k() throws JSONException {
        a0 a0Var = new a0();
        a0Var.put("errCode", 0);
        a0Var.put("errMsg", f() + ":ok");
        return a0Var;
    }

    public final a0 l(HashMap map) throws JSONException {
        kotlin.jvm.internal.o.g(map, "map");
        a0 a0Var = new a0(p(map));
        m(a0Var);
        return a0Var;
    }

    public final a0 m(a0 obj) throws JSONException {
        kotlin.jvm.internal.o.g(obj, "obj");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        obj.put("errCode", 0);
        obj.put("errMsg", f() + ":ok");
        return obj;
    }

    public boolean n() {
        return this instanceof pu.a;
    }

    public final void o(m23.c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.f295324b = cVar;
    }

    public final Map p(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if ((key2 instanceof String) && kotlin.jvm.internal.m0.h(value)) {
                value = new JSONObject(p((Map) value));
            }
            linkedHashMap.put(key, value);
        }
        return c1.r(linkedHashMap);
    }
}
