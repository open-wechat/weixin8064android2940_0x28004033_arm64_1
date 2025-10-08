package com.tencent.mm.normsg;

import android.view.MotionEvent;
import com.tencent.mm.normsg.c;

/* loaded from: classes11.dex */
public abstract class l {
    public static String a(String str) {
        return c.p.dk(str);
    }

    public static byte[] b(String str) {
        return c.p.dj(str, false);
    }

    public static byte[] c(String str, boolean z16) {
        return c.p.dj(str, z16);
    }

    public static byte[] d(String str) {
        return c.p.de(str);
    }

    public static boolean e(String str) {
        return c.p.dd(str);
    }

    public static void f(String str, MotionEvent motionEvent) {
        c.p.dg(str, motionEvent, 1);
    }

    public static void g(String str, MotionEvent motionEvent, boolean z16) {
        c.p.dg(str, motionEvent, z16 ? 2 : 3);
    }

    public static void h(String str) {
        c.p.db(str);
    }

    public static void i(String str, String str2) {
        c.p.df(str, str2, "");
    }

    public static void j(String str, String str2, String str3) {
        c.p.df(str, str2, str3);
    }

    public static void k(String str) {
        c.p.da(str);
    }

    public static void l(String str) {
        c.p.dh(str);
    }

    public static void m(String str) {
        c.p.dc(str);
    }
}
