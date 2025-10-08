package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes.dex */
public abstract class l1 {
    public static final r4 a() {
        r4 r4VarH = r4.H("__webcompt_command");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public static final void b(String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (m2.g() == 0 && vs4.c.a()) {
            x3.h(new k1(str));
        }
        m2.j("WebComptCommand", str, null);
    }
}
