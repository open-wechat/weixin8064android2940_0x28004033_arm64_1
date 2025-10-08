package lf0;

import java.util.Collection;
import org.json.JSONArray;

/* loaded from: classes15.dex */
public class e extends JSONArray implements a {

    /* renamed from: a */
    public final a f298019a;

    public e() {
        this.f298019a = new b();
    }

    @Override // lf0.a
    public a b(int i16, double d16) {
        this.f298019a.b(i16, d16);
        return this;
    }

    @Override // lf0.a
    public a c(int i16, int i17) {
        this.f298019a.c(i16, i17);
        return this;
    }

    @Override // lf0.a
    public a d(int i16, long j16) {
        this.f298019a.d(i16, j16);
        return this;
    }

    @Override // lf0.a
    public a e(double d16) {
        this.f298019a.e(d16);
        return this;
    }

    @Override // lf0.a
    public a f(int i16) {
        this.f298019a.f(i16);
        return this;
    }

    @Override // lf0.a
    public a g(long j16) {
        this.f298019a.g(j16);
        return this;
    }

    @Override // org.json.JSONArray, lf0.a
    public Object get(int i16) {
        return this.f298019a.get(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public boolean getBoolean(int i16) {
        return this.f298019a.getBoolean(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public double getDouble(int i16) {
        return this.f298019a.getDouble(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public int getInt(int i16) {
        return this.f298019a.getInt(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public long getLong(int i16) {
        return this.f298019a.getLong(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public String getString(int i16) {
        return this.f298019a.getString(i16);
    }

    @Override // lf0.a
    public a h(boolean z16) {
        this.f298019a.h(z16);
        return this;
    }

    @Override // lf0.a
    public a i(int i16, boolean z16) {
        this.f298019a.i(i16, z16);
        return this;
    }

    @Override // org.json.JSONArray, lf0.a
    public boolean isNull(int i16) {
        return this.f298019a.isNull(i16);
    }

    @Override // lf0.a
    public a j(int i16) {
        return new e(this.f298019a.j(i16));
    }

    @Override // org.json.JSONArray, lf0.a
    public int length() {
        return this.f298019a.length();
    }

    @Override // lf0.a
    public a m(int i16, Object obj) {
        this.f298019a.m(i16, obj);
        return this;
    }

    @Override // org.json.JSONArray
    /* renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e getJSONArray(int i16) {
        return new e(this.f298019a.getJSONArray(i16));
    }

    @Override // lf0.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public g l(int i16) {
        return new g(this.f298019a.l(i16));
    }

    @Override // org.json.JSONArray, lf0.a
    public Object opt(int i16) {
        return this.f298019a.opt(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public boolean optBoolean(int i16) {
        return this.f298019a.optBoolean(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public double optDouble(int i16) {
        return this.f298019a.optDouble(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public int optInt(int i16) {
        return this.f298019a.optInt(i16);
    }

    @Override // org.json.JSONArray
    public JSONArray optJSONArray(int i16) {
        return new e(this.f298019a.j(i16));
    }

    @Override // org.json.JSONArray, lf0.a
    public long optLong(int i16) {
        return this.f298019a.optLong(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public String optString(int i16) {
        return this.f298019a.optString(i16);
    }

    @Override // org.json.JSONArray
    /* renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public g optJSONObject(int i16) {
        return new g(this.f298019a.optJSONObject(i16));
    }

    @Override // org.json.JSONArray
    public JSONArray put(boolean z16) {
        this.f298019a.h(z16);
        return this;
    }

    public e q(Object obj) {
        this.f298019a.put(obj);
        return this;
    }

    @Override // org.json.JSONArray, lf0.a
    public Object remove(int i16) {
        return this.f298019a.remove(i16);
    }

    @Override // org.json.JSONArray, lf0.a
    public String toString() {
        return this.f298019a.toString();
    }

    @Override // org.json.JSONArray, lf0.a
    public boolean optBoolean(int i16, boolean z16) {
        return this.f298019a.optBoolean(i16, z16);
    }

    @Override // org.json.JSONArray, lf0.a
    public double optDouble(int i16, double d16) {
        return this.f298019a.optDouble(i16, d16);
    }

    @Override // org.json.JSONArray, lf0.a
    public int optInt(int i16, int i17) {
        return this.f298019a.optInt(i16, i17);
    }

    @Override // org.json.JSONArray, lf0.a
    public long optLong(int i16, long j16) {
        return this.f298019a.optLong(i16, j16);
    }

    @Override // org.json.JSONArray, lf0.a
    public String optString(int i16, String str) {
        return this.f298019a.optString(i16, str);
    }

    @Override // org.json.JSONArray
    public JSONArray put(double d16) {
        this.f298019a.e(d16);
        return this;
    }

    @Override // org.json.JSONArray, lf0.a
    public String toString(int i16) {
        return this.f298019a.toString(i16);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16) {
        this.f298019a.f(i16);
        return this;
    }

    public e(Collection collection) {
        this.f298019a = new b(collection);
    }

    @Override // org.json.JSONArray
    public JSONArray put(long j16) {
        this.f298019a.g(j16);
        return this;
    }

    @Override // org.json.JSONArray, lf0.a
    public a put(Object obj) {
        this.f298019a.put(obj);
        return this;
    }

    @Override // org.json.JSONArray
    public JSONArray put(Object obj) {
        this.f298019a.put(obj);
        return this;
    }

    public e(String str) {
        this.f298019a = new b(str);
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16, boolean z16) {
        this.f298019a.i(i16, z16);
        return this;
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16, double d16) {
        this.f298019a.b(i16, d16);
        return this;
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16, int i17) {
        this.f298019a.c(i16, i17);
        return this;
    }

    public e(a aVar) {
        nh5.a.d(null, aVar);
        this.f298019a = aVar;
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16, long j16) {
        this.f298019a.d(i16, j16);
        return this;
    }

    @Override // org.json.JSONArray
    public JSONArray put(int i16, Object obj) {
        this.f298019a.m(i16, obj);
        return this;
    }
}
