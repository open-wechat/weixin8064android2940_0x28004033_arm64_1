package com.tencent.mm.minigame;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.io.File;
import java.util.Arrays;
import s65.a1;

/* loaded from: classes8.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f65021a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f65022b;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f65022b = vs4.c.a() || v9.f182561c;
    }

    public static /* synthetic */ void d(f0 f0Var, String str, c0 c0Var, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            c0Var = c0.f64987g;
        }
        f0Var.c(str, c0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.tencent.luggage.sdk.jsapi.component.service.x r10, java.lang.String r11, java.util.Map r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.f0.a(com.tencent.luggage.sdk.jsapi.component.service.x, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String b(File file) {
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((file.length() / 1024.0f) / 1024.0f)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public final void c(String message, c0 showToast) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(showToast, "showToast");
        m2.j("WVA.JsApiOperateWVA", message, null);
        if (showToast.f64989d) {
            a1.f(new e0(message));
        }
    }
}
