package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class u1 {
    public static String a() {
        String strB = b();
        w6.v(strB);
        return strB;
    }

    public static String b() {
        String str;
        synchronized (vj0.b.class) {
            str = vj0.b.e() + "appbrand/jscache/";
        }
        return str;
    }

    public static String c() {
        String strD = d();
        w6.v(strD);
        return strD;
    }

    public static String d() {
        String str;
        synchronized (vj0.b.class) {
            str = vj0.b.e() + "appbrand/snapshotjscache/";
        }
        return str;
    }
}
