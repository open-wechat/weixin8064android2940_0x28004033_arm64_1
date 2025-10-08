package nt0;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f314265a = new h2(null);

    public boolean a(String str) {
        return ((ConcurrentHashMap) this.f314265a).containsKey(str);
    }

    public Object b(String str) {
        return ((h2) this.f314265a).get(str);
    }

    public Object c(String str, Object obj) {
        Object objB = b(str);
        return objB != null ? objB : obj;
    }

    public boolean d(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return z16;
        }
        Object obj = ((h2) this.f314265a).get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z16;
    }

    public int e(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return i16;
        }
        Object obj = ((h2) this.f314265a).get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i16;
    }

    public String f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Object obj = ((h2) this.f314265a).get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    public boolean g(String str) {
        if (!TextUtils.isEmpty(str)) {
            Object obj = ((h2) this.f314265a).get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return false;
    }

    public void h() {
        ((ConcurrentHashMap) this.f314265a).clear();
    }

    public i2 i(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            ((h2) this.f314265a).put(str, obj);
        }
        return this;
    }

    public i2 j(String str, boolean z16) {
        if (!TextUtils.isEmpty(str)) {
            ((h2) this.f314265a).put(str, Boolean.valueOf(z16));
        }
        return this;
    }

    public i2 k(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            ((h2) this.f314265a).put(str, str2);
        }
        return this;
    }
}
