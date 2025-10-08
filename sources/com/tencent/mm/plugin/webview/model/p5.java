package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m6;

/* loaded from: classes6.dex */
public abstract class p5 {
    public static void a(String str, int i16) {
        b(str, i16, "", 0L);
    }

    public static void b(String str, int i16, String str2, long j16) {
        m6 m6Var = z8.f181549a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22999, Integer.valueOf(i16), ba.a(str), str2, Long.valueOf(j16));
    }
}
