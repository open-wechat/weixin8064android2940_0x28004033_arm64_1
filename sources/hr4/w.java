package hr4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

/* loaded from: classes11.dex */
public class w implements x {

    /* renamed from: a, reason: collision with root package name */
    public final Context f264625a;

    /* renamed from: b, reason: collision with root package name */
    public final String f264626b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f264627c = new Bundle();

    /* renamed from: d, reason: collision with root package name */
    public SharedPreferences f264628d;

    public w(Context context, String str) {
        this.f264625a = context;
        this.f264626b = str;
    }

    @Override // hr4.x
    public /* bridge */ /* synthetic */ x a() {
        e();
        return this;
    }

    @Override // hr4.x
    public x b() {
        d();
        f().apply();
        return this;
    }

    @Override // hr4.x
    public /* bridge */ /* synthetic */ x c() {
        h();
        return this;
    }

    public final void d() {
        if (this.f264628d == null) {
            throw new IllegalStateException("Persis#load() has not yet been called");
        }
    }

    public w e() {
        this.f264628d = this.f264625a.getSharedPreferences(this.f264626b, 4);
        return this;
    }

    public final SharedPreferences.Editor f() {
        SharedPreferences.Editor editorEdit = this.f264628d.edit();
        Bundle bundle = this.f264627c;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                String string = obj.toString();
                if (n0.b(string)) {
                    try {
                        editorEdit.putLong(str, Long.parseLong(string));
                    } catch (Throwable unused) {
                    }
                } else if (string.equalsIgnoreCase("true") || string.equalsIgnoreCase("false")) {
                    editorEdit.putBoolean(str, Boolean.parseBoolean(string));
                } else {
                    editorEdit.putString(str, string);
                }
            }
        }
        return editorEdit;
    }

    public w g(String str, long j16) {
        d();
        this.f264627c.putLong(str, j16);
        return this;
    }

    @Override // hr4.x
    public boolean getBoolean(String str, boolean z16) {
        d();
        Bundle bundle = this.f264627c;
        return bundle.containsKey(str) ? bundle.getBoolean(str) : this.f264628d.getBoolean(str, z16);
    }

    @Override // hr4.x
    public int getInt(String str, int i16) {
        return n0.d(getLong(str, i16), i16);
    }

    @Override // hr4.x
    public long getLong(String str, long j16) {
        d();
        Bundle bundle = this.f264627c;
        if (bundle.containsKey(str)) {
            return bundle.getLong(str);
        }
        SharedPreferences sharedPreferences = this.f264628d;
        if (!sharedPreferences.contains(str)) {
            return j16;
        }
        try {
            return sharedPreferences.getLong(str, j16);
        } catch (Throwable unused) {
            try {
                return sharedPreferences.getInt(str, 0);
            } catch (Throwable unused2) {
                return j16;
            }
        }
    }

    @Override // hr4.x
    public String getString(String str, String str2) {
        d();
        Bundle bundle = this.f264627c;
        return bundle.containsKey(str) ? bundle.getString(str) : this.f264628d.getString(str, str2);
    }

    public w h() {
        d();
        f().commit();
        return this;
    }

    @Override // hr4.x
    public x putBoolean(String str, boolean z16) {
        d();
        this.f264627c.putBoolean(str, z16);
        return this;
    }

    @Override // hr4.x
    public x putInt(String str, int i16) {
        g(str, i16);
        return this;
    }

    @Override // hr4.x
    public /* bridge */ /* synthetic */ x putLong(String str, long j16) {
        g(str, j16);
        return this;
    }

    @Override // hr4.x
    public x putString(String str, String str2) {
        d();
        this.f264627c.putString(str, str2);
        return this;
    }
}
