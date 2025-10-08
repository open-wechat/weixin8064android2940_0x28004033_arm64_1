package lf0;

import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final JSONArray f298017a;

    public b() {
        this.f298017a = new JSONArray();
    }

    @Override // lf0.a
    /* renamed from: a */
    public a getJSONArray(int i16) throws JSONException {
        try {
            JSONArray jSONArray = this.f298017a.getJSONArray(i16);
            if (jSONArray == null) {
                return null;
            }
            return new b(jSONArray);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a b(int i16, double d16) throws JSONException {
        try {
            this.f298017a.put(i16, d16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a c(int i16, int i17) throws JSONException {
        try {
            this.f298017a.put(i16, i17);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a d(int i16, long j16) throws JSONException {
        try {
            this.f298017a.put(i16, j16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a e(double d16) throws JSONException {
        try {
            this.f298017a.put(d16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a f(int i16) {
        this.f298017a.put(i16);
        return this;
    }

    @Override // lf0.a
    public a g(long j16) {
        this.f298017a.put(j16);
        return this;
    }

    @Override // lf0.a
    public Object get(int i16) throws JSONException {
        try {
            Object obj = this.f298017a.get(i16);
            return obj instanceof JSONObject ? new d((JSONObject) obj) : obj instanceof JSONArray ? new b((JSONArray) obj) : obj;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public boolean getBoolean(int i16) throws f {
        try {
            return this.f298017a.getBoolean(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public double getDouble(int i16) throws f {
        try {
            return this.f298017a.getDouble(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public int getInt(int i16) throws f {
        try {
            return this.f298017a.getInt(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public long getLong(int i16) throws f {
        try {
            return this.f298017a.getLong(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public String getString(int i16) throws f {
        try {
            return this.f298017a.getString(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public a h(boolean z16) {
        this.f298017a.put(z16);
        return this;
    }

    @Override // lf0.a
    public a i(int i16, boolean z16) throws JSONException {
        try {
            this.f298017a.put(i16, z16);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public boolean isNull(int i16) {
        return this.f298017a.isNull(i16);
    }

    @Override // lf0.a
    public a j(int i16) {
        JSONArray jSONArrayOptJSONArray = this.f298017a.optJSONArray(i16);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return new b(jSONArrayOptJSONArray);
    }

    @Override // lf0.a
    /* renamed from: k */
    public c optJSONObject(int i16) {
        JSONObject jSONObjectOptJSONObject = this.f298017a.optJSONObject(i16);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return new d(jSONObjectOptJSONObject);
    }

    @Override // lf0.a
    public c l(int i16) throws JSONException {
        try {
            JSONObject jSONObject = this.f298017a.getJSONObject(i16);
            if (jSONObject == null) {
                return null;
            }
            return new d(jSONObject);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public int length() {
        return this.f298017a.length();
    }

    @Override // lf0.a
    public a m(int i16, Object obj) throws JSONException {
        try {
            this.f298017a.put(i16, obj);
            return this;
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    @Override // lf0.a
    public Object opt(int i16) {
        Object objOpt = this.f298017a.opt(i16);
        return objOpt instanceof JSONObject ? new d((JSONObject) objOpt) : objOpt instanceof JSONArray ? new b((JSONArray) objOpt) : objOpt;
    }

    @Override // lf0.a
    public boolean optBoolean(int i16) {
        return this.f298017a.optBoolean(i16);
    }

    @Override // lf0.a
    public double optDouble(int i16) {
        return this.f298017a.optDouble(i16);
    }

    @Override // lf0.a
    public int optInt(int i16) {
        return this.f298017a.optInt(i16);
    }

    @Override // lf0.a
    public long optLong(int i16) {
        return this.f298017a.optLong(i16);
    }

    @Override // lf0.a
    public String optString(int i16) {
        return this.f298017a.optString(i16);
    }

    @Override // lf0.a
    public a put(Object obj) {
        this.f298017a.put(obj);
        return this;
    }

    @Override // lf0.a
    public Object remove(int i16) {
        Object objRemove = this.f298017a.remove(i16);
        return objRemove instanceof JSONObject ? new d((JSONObject) objRemove) : objRemove instanceof JSONArray ? new b((JSONArray) objRemove) : objRemove;
    }

    @Override // lf0.a
    public String toString() {
        return this.f298017a.toString();
    }

    @Override // lf0.a
    public boolean optBoolean(int i16, boolean z16) {
        return this.f298017a.optBoolean(i16, z16);
    }

    @Override // lf0.a
    public double optDouble(int i16, double d16) {
        return this.f298017a.optDouble(i16, d16);
    }

    @Override // lf0.a
    public int optInt(int i16, int i17) {
        return this.f298017a.optInt(i16, i17);
    }

    @Override // lf0.a
    public long optLong(int i16, long j16) {
        return this.f298017a.optLong(i16, j16);
    }

    @Override // lf0.a
    public String optString(int i16, String str) {
        return this.f298017a.optString(i16, str);
    }

    @Override // lf0.a
    public String toString(int i16) throws f {
        try {
            return this.f298017a.toString(i16);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    public b(Collection collection) {
        this.f298017a = new JSONArray(collection);
    }

    public b(String str) throws f {
        try {
            this.f298017a = new JSONArray(str);
        } catch (JSONException e16) {
            throw new f(e16);
        }
    }

    public b(JSONArray jSONArray) {
        nh5.a.d(null, jSONArray);
        this.f298017a = jSONArray;
    }
}
