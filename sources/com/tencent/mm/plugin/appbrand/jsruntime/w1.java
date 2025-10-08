package com.tencent.mm.plugin.appbrand.jsruntime;

import android.content.Context;

@cv4.b
/* loaded from: classes8.dex */
public final class w1 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        oh5.g gVar = com.tencent.mm.plugin.appbrand.utils.s.f85293a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.s.f85293a).getValue()).booleanValue()) {
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
            v55.i1.a("V8EnvPreloader.preload", v1.f79129d);
        }
    }
}
