package com.tencent.mm.plugin.appbrand;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class x0 {

    /* renamed from: a */
    public static final Iterator f86860a = new t0();

    /* renamed from: b */
    public static final Map f86861b = new HashMap();

    /* renamed from: c */
    public static final Map f86862c = new HashMap();

    /* renamed from: d */
    public static final zc1.a0 f86863d = new zc1.a0();

    /* renamed from: e */
    public static final zc1.a0 f86864e = new zc1.a0();

    public static void a(String str, v0 v0Var) {
        if (TextUtils.isEmpty(str) || v0Var == null) {
            return;
        }
        f86863d.d(str, v0Var);
    }

    public static u0 b(String str) {
        u0 u0Var = (u0) ((HashMap) f86861b).get(str);
        return u0Var == null ? u0.INIT : u0Var;
    }

    public static Iterator c(String str) {
        Set setC = f86863d.c(str);
        return setC != null ? setC.iterator() : f86860a;
    }

    public static w0 d(String str) {
        w0 w0Var = (w0) ((HashMap) f86862c).get(str);
        return w0Var == null ? w0.HIDE : w0Var;
    }

    public static void e(String str, v0 v0Var) {
        if (v0Var == null || TextUtils.isEmpty(str)) {
            return;
        }
        f86863d.e(str, v0Var);
    }

    public static void f(String str, u0 u0Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((HashMap) f86861b).put(str, u0Var);
    }

    public static void g(String str, w0 w0Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLifeCycle", "setPauseType, appId: %s, type: %s", str, w0Var);
        ((HashMap) f86862c).put(str, w0Var);
    }
}
