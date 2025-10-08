package com.tencent.mm.ui;

import android.util.Log;

/* loaded from: classes12.dex */
public abstract class kk {

    /* renamed from: a */
    public static jk f195889a = new ik();

    public static void a(String str, String str2, Object... objArr) {
        jk jkVar = f195889a;
        if (jkVar != null) {
            jkVar.d(str, str2, objArr);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        jk jkVar = f195889a;
        if (jkVar != null) {
            jkVar.e(str, str2, objArr);
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        jk jkVar = f195889a;
        if (jkVar != null) {
            jkVar.i(str, str2, objArr);
        }
    }

    public static void d(String str, Throwable th6, String str2, Object... objArr) {
        if (f195889a != null) {
            if (objArr != null) {
                str2 = String.format(str2, objArr);
            }
            if (str2 == null) {
                str2 = "";
            }
            f195889a.e(str, str2 + "  " + Log.getStackTraceString(th6), new Object[0]);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        jk jkVar = f195889a;
        if (jkVar != null) {
            jkVar.v(str, str2, objArr);
        }
    }

    public static void f(String str, String str2, Object... objArr) {
        jk jkVar = f195889a;
        if (jkVar != null) {
            jkVar.w(str, str2, objArr);
        }
    }
}
