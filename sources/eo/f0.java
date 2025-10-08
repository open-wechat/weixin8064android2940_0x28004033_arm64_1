package eo;

import vn.w1;

/* loaded from: classes3.dex */
public abstract class f0 {
    public static boolean a() {
        String strA = w1.a("ro.mediatek.platform");
        return strA != null && (strA.startsWith("MT") || strA.startsWith("mt"));
    }
}
