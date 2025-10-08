package com.tencent.mm.plugin.appbrand.widget.input;

import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public abstract class z5 {
    public static final String a() {
        String str;
        synchronized (vj0.b.class) {
            str = vj0.b.D() + "appbrand/secureInput/";
        }
        w6.v(str);
        return w6.i(str, true);
    }
}
