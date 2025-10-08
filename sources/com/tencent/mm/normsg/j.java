package com.tencent.mm.normsg;

import android.content.Intent;
import com.tencent.mm.normsg.c;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class j {
    public static boolean a() {
        return c.p.ag();
    }

    public static int b() {
        return c.p.ao();
    }

    public static byte[] c(long j16, e eVar, a aVar, long j17, e eVar2, a aVar2) {
        return c.p.ar(j16, eVar, aVar, j17, eVar2, aVar2);
    }

    public static byte[] d(String str, long j16, String str2, int i16) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return c.p.an(str, j16, str2, i16);
    }

    public static byte[] e(int i16) {
        return c.p.aa(i16, 0, 0);
    }

    public static byte[] f(int i16, int i17, int i18) {
        return c.p.aa(i16, i17, i18);
    }

    public static byte[] g(Intent intent) {
        return intent == null ? new byte[0] : c.p.am(intent);
    }

    public static byte[] h(byte[] bArr) {
        return c.p.as(bArr);
    }

    public static byte[] i(String str) {
        return c.p.au(str);
    }

    public static byte[] j(int i16, String str, long j16, int i17, String str2) {
        return c.p.ap(i16, str == null ? "" : str, j16, i17, str2 == null ? "" : str2);
    }

    public static byte[] k(int i16, List list, int i17) {
        return c.p.at(i16, list, i17);
    }

    public static byte[] l(String str, String str2, String str3, String str4, String str5, int i16) {
        return c.p.aq(str == null ? "" : str, str2 == null ? "" : str2, str3 == null ? "" : str3, str4 == null ? "" : str4, str5 == null ? "" : str5, i16);
    }

    public static byte[] m(int i16) {
        return c.p.ae(i16);
    }

    public static byte[] n(int i16) {
        return c.p.af(i16);
    }

    public static byte[] o() {
        return c.p.ad();
    }

    public static String p(String str, boolean z16) {
        return c.p.ac(str, z16);
    }

    public static boolean q() {
        return c.p.al();
    }

    public static boolean r() {
        return c.p.ab();
    }
}
