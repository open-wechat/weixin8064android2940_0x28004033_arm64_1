package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f183831a;

    /* renamed from: b, reason: collision with root package name */
    public final String f183832b;

    public v2(int i16, String str) {
        this.f183831a = i16;
        this.f183832b = str;
    }

    public static v2 a(Object obj) {
        int i16;
        if (obj != null && obj != r2.f183715p) {
            if (obj instanceof Integer) {
                i16 = 1;
            } else if (obj instanceof Long) {
                i16 = 2;
            } else if (obj instanceof String) {
                i16 = 3;
            } else if (obj instanceof Boolean) {
                i16 = 4;
            } else if (obj instanceof Float) {
                i16 = 5;
            } else if (obj instanceof Double) {
                i16 = 6;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorage", "unresolve failed, unknown type=" + obj.getClass(), null);
            }
            return new v2(i16, obj.toString());
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        if (this.f183831a != v2Var.f183831a) {
            return false;
        }
        String str = v2Var.f183832b;
        String str2 = this.f183832b;
        return str2 == null ? str == null : str2.equals(str);
    }
}
