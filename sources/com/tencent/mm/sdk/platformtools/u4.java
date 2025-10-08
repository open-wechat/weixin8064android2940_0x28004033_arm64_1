package com.tencent.mm.sdk.platformtools;

import android.content.SharedPreferences;
import android.net.Uri;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class u4 implements SharedPreferences.Editor {

    /* renamed from: d */
    public final Map f182536d = new HashMap();

    /* renamed from: e */
    public boolean f182537e = false;

    /* renamed from: f */
    public final /* synthetic */ MultiProcessSharedPreferences f182538f;

    public u4(MultiProcessSharedPreferences multiProcessSharedPreferences) {
        this.f182538f = multiProcessSharedPreferences;
    }

    public final boolean a(String str) {
        boolean z16;
        MultiProcessSharedPreferences multiProcessSharedPreferences = this.f182538f;
        if (multiProcessSharedPreferences.f181928g) {
            return false;
        }
        synchronized (multiProcessSharedPreferences) {
            MultiProcessSharedPreferences multiProcessSharedPreferences2 = this.f182538f;
            multiProcessSharedPreferences2.a(multiProcessSharedPreferences2.f181925d);
            String[] strArr = {String.valueOf(this.f182538f.f181927f), String.valueOf(this.f182537e)};
            synchronized (this) {
                z16 = this.f182538f.f181925d.getContentResolver().update(Uri.withAppendedPath(Uri.withAppendedPath(MultiProcessSharedPreferences.f181924p, this.f182538f.f181926e), str), v4.a((HashMap) this.f182536d), null, strArr) > 0;
            }
        }
        return z16;
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        a("apply");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        synchronized (this) {
            this.f182537e = true;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return a("commit");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z16) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, Boolean.valueOf(z16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f16) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, Float.valueOf(f16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i16) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, Integer.valueOf(i16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j16) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, Long.valueOf(j16));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, str2);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, set == null ? null : new HashSet(set));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        synchronized (this) {
            ((HashMap) this.f182536d).put(str, null);
        }
        return this;
    }
}
