package com.tencent.mm.normsgcontent;

import com.tencent.mm.normsgcontent.e;

/* loaded from: classes6.dex */
public abstract class b {
    public static byte[] a(String str, String str2, String str3, int i16, int i17) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        byte[] bArrAa = e.m.aa(str, str2, str3, i16, i17);
        return bArrAa == null ? new byte[0] : bArrAa;
    }
}
