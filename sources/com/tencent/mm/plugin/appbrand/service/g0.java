package com.tencent.mm.plugin.appbrand.service;

import java.util.Map;

/* loaded from: classes8.dex */
public class g0 implements com.tencent.mm.plugin.appbrand.jsapi.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f83502a;

    public g0(c0 c0Var) {
        this.f83502a = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.i
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if ("requireRenderContext".equals(str) || "onWxServiceInit".equals(str)) {
            return true;
        }
        Map map = g11.j.f235055a;
        if (c0Var instanceof com.tencent.mm.plugin.appbrand.d) {
            return true;
        }
        if ("loadLibFiles".equals(str)) {
            return false;
        }
        return this.f83502a.isRunning();
    }
}
