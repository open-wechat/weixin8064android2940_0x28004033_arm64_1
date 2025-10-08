package lf0;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d implements c {

    /* renamed from: a */
    public final JSONObject f298018a;

    public d() {
        this.f298018a = new JSONObject();
    }

    @Override // lf0.c
    /* renamed from: a */
    public c getJSONObject(String str) throws JSONException {
        try {
            JSONObject jSONObject = this.f298018a.getJSONObject(str);
            if (jSONObject == null) {
                return null;
            }
            return new d(jSONObject);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    /* renamed from: b */
    public c optJSONObject(String str) {
        JSONObject jSONObjectOptJSONObject = this.f298018a.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new d(jSONObjectOptJSONObject);
    }

    @Override // lf0.c
    public c c(String str, boolean z16) throws JSONException {
        try {
            this.f298018a.put(str, z16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public c d(String str, double d16) throws JSONException {
        try {
            this.f298018a.put(str, d16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public c e(String str, Object obj) throws JSONException {
        try {
            boolean z16 = obj instanceof d;
            JSONObject jSONObject = this.f298018a;
            if (z16) {
                jSONObject.putOpt(str, ((d) obj).f298018a);
            } else {
                jSONObject.putOpt(str, obj);
            }
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    /* renamed from: f */
    public a optJSONArray(String str) {
        JSONArray jSONArrayOptJSONArray = this.f298018a.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return new b(jSONArrayOptJSONArray);
    }

    @Override // lf0.c
    public String g(String str) throws f {
        if (str != null) {
            return str;
        }
        throw new f("Names must be non-null");
    }

    @Override // lf0.c
    public Object get(String str) throws JSONException {
        try {
            Object obj = this.f298018a.get(str);
            return obj instanceof JSONObject ? new d((JSONObject) obj) : obj instanceof JSONArray ? new b((JSONArray) obj) : obj;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public boolean getBoolean(String str) throws f {
        try {
            return this.f298018a.getBoolean(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public double getDouble(String str) throws f {
        try {
            return this.f298018a.getDouble(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public int getInt(String str) throws f {
        try {
            return this.f298018a.getInt(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public long getLong(String str) throws f {
        try {
            return this.f298018a.getLong(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public String getString(String str) throws f {
        try {
            return this.f298018a.getString(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    /* renamed from: h */
    public c put(String str, Object obj) throws JSONException {
        try {
            boolean z16 = obj instanceof d;
            JSONObject jSONObject = this.f298018a;
            if (z16) {
                jSONObject.put(str, ((d) obj).f298018a);
            } else {
                jSONObject.put(str, obj);
            }
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public boolean has(String str) {
        return this.f298018a.has(str);
    }

    @Override // lf0.c
    public a i(String str) throws JSONException {
        try {
            JSONArray jSONArray = this.f298018a.getJSONArray(str);
            if (jSONArray == null) {
                return null;
            }
            return new b(jSONArray);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public boolean isNull(String str) {
        return this.f298018a.isNull(str);
    }

    @Override // lf0.c
    public Iterator keys() {
        return this.f298018a.keys();
    }

    @Override // lf0.c
    public int length() {
        return this.f298018a.length();
    }

    @Override // lf0.c
    public Object opt(String str) throws JSONException {
        try {
            Object obj = this.f298018a.get(str);
            return obj instanceof JSONObject ? new d((JSONObject) obj) : obj instanceof JSONArray ? new b((JSONArray) obj) : obj;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // lf0.c
    public boolean optBoolean(String str, boolean z16) {
        return this.f298018a.optBoolean(str, z16);
    }

    @Override // lf0.c
    public double optDouble(String str, double d16) {
        return this.f298018a.optDouble(str, d16);
    }

    @Override // lf0.c
    public int optInt(String str, int i16) {
        return this.f298018a.optInt(str, i16);
    }

    @Override // lf0.c
    public long optLong(String str, long j16) {
        return this.f298018a.optLong(str, j16);
    }

    @Override // lf0.c
    public String optString(String str) {
        return this.f298018a.optString(str);
    }

    @Override // lf0.c
    public c put(String str, int i16) throws JSONException {
        try {
            this.f298018a.put(str, i16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.c
    public Object remove(String str) {
        return this.f298018a.remove(str);
    }

    public String toString() {
        return this.f298018a.toString();
    }

    @Override // lf0.c
    public String optString(String str, String str2) {
        return this.f298018a.optString(str, str2);
    }

    public d(Map map) {
        this.f298018a = new JSONObject(map);
    }

    @Override // lf0.c
    public c put(String str, long j16) throws JSONException {
        try {
            this.f298018a.put(str, j16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    public d(String str) throws f {
        try {
            this.f298018a = new JSONObject(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    public d(JSONObject jSONObject) {
        nh5.a.d(null, jSONObject);
        this.f298018a = jSONObject;
    }
}
