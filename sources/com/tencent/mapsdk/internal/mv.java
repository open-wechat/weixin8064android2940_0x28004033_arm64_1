package com.tencent.mapsdk.internal;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public abstract class mv {

    /* renamed from: b, reason: collision with root package name */
    private static final String f31895b = "%s-%s-%s,%s-%s-%s,%s-%s-%s";

    /* renamed from: a, reason: collision with root package name */
    protected SharedPreferences f31896a = null;

    private long d(String str) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return -1L;
        }
        return sharedPreferences.getLong(str, -1L);
    }

    public final boolean a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.edit().putString(str, str2).commit();
    }

    public final String b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(str, str2);
    }

    public final boolean c(String str) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.getBoolean(str, false);
    }

    public final String a(String str) {
        return b(str, (String) null);
    }

    public final int b(String str) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return -1;
        }
        return sharedPreferences.getInt(str, -1);
    }

    public final boolean a(String str, int i16) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.edit().putInt(str, i16).commit();
    }

    public final int b(String str, int i16) {
        SharedPreferences sharedPreferences = this.f31896a;
        return sharedPreferences == null ? i16 : sharedPreferences.getInt(str, i16);
    }

    public final boolean a(String str, long j16) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.edit().putLong(str, j16).commit();
    }

    private String b() {
        return String.format(f31895b, ep.f30802i, Integer.valueOf(b(er.f30820a)), b(er.f30839t, (String) null), ep.f30805l, Integer.valueOf(b("indoormap_style_version")), b("indoormap_style_md5", (String) null), ep.f30806m, Integer.valueOf(b("indoormap_style_night_version")), b("indoormap_style_night_md5", (String) null));
    }

    public final boolean a(String str, boolean z16) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.edit().putBoolean(str, z16).commit();
    }

    public final boolean a(String[] strArr) {
        SharedPreferences sharedPreferences = this.f31896a;
        if (sharedPreferences == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : strArr) {
            editorEdit.remove(str);
        }
        return editorEdit.commit();
    }

    public final boolean a() {
        return a(new String[]{er.f30820a, er.f30822c, er.f30823d, er.f30836q, er.f30837r, er.f30838s, er.f30839t, er.f30840u, er.f30841v, er.f30842w, er.f30843x, er.f30844y});
    }
}
