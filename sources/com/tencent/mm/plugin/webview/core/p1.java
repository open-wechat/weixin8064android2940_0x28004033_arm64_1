package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class p1 {
    public p1(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return com.tencent.mm.sdk.platformtools.m2.g() == 0 && vs4.c.a();
    }

    public final boolean b() {
        if (a()) {
            return true;
        }
        return s1.a().getBoolean("webview_use_a8key_lite_header", false);
    }
}
