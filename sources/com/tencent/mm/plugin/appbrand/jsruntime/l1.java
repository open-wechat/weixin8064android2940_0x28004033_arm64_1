package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public abstract class l1 {
    public static String a() {
        String str;
        synchronized (vj0.b.class) {
            str = vj0.b.e() + "appbrand/shadercache/";
        }
        w6.v(str);
        return str;
    }
}
