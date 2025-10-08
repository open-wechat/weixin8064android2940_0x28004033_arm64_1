package com.tencent.mm.xeffect;

import qa5.m;
import qa5.n;

/* loaded from: classes13.dex */
public class XEffectLog {

    /* renamed from: a, reason: collision with root package name */
    public static n f201425a = new m(null);

    public static long a() {
        try {
            return nGetXLogImpl();
        } catch (Throwable th6) {
            f201425a.e("XEffectLog", "get native log error %s", th6.getMessage());
            return 0L;
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        f201425a.w(str, str2, objArr);
    }

    private static native long nGetXLogImpl();
}
