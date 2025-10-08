package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public abstract class l5 {
    public static boolean a() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return (nt0.w1.k() & 2097152) == 2097152;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, k5.class);
        if (iPCBoolean == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }
}
