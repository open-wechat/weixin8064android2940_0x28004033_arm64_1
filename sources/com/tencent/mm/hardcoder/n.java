package com.tencent.mm.hardcoder;

/* loaded from: classes14.dex */
public abstract class n {

    /* renamed from: a */
    public static m f64278a;

    public static void a(String str, String str2) {
        m mVar;
        if (!HardCoderJNI.isHcDebug() || (mVar = f64278a) == null) {
            return;
        }
        mVar.d(str, str2);
    }

    public static void b(String str, String str2) {
        m mVar = f64278a;
        if (mVar == null) {
            return;
        }
        mVar.e(str, str2);
    }

    public static void c(String str, String str2) {
        m mVar = f64278a;
        if (mVar == null) {
            return;
        }
        mVar.i(str, str2);
    }
}
