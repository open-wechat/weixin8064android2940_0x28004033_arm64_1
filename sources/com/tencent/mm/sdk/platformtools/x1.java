package com.tencent.mm.sdk.platformtools;

/* loaded from: classes7.dex */
public abstract class x1 {
    public static boolean a(String str) {
        if (x8.K0(str) || !com.tencent.mm.vfs.w6.k(str)) {
            return false;
        }
        return MMJpegOptim.checkIntegrity(rj.w.a(str, false));
    }

    public static boolean b(String str, String str2, int i16) {
        return !x8.K0(str) && !x8.K0(str2) && com.tencent.mm.vfs.w6.k(str) && MMJpegOptim.convertToProgressive(rj.w.a(str, false), rj.w.a(str2, false), i16) == 0;
    }
}
