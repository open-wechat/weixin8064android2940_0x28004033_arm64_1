package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class k implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k f77054a = new k();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u1
    public boolean a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 appPauseType) {
        AppBrandRuntime runtime;
        r11.h hVar;
        kotlin.jvm.internal.o.g(appPauseType, "appPauseType");
        if (com.tencent.mm.plugin.appbrand.w0.HIDE != appPauseType) {
            return true;
        }
        r11.b bVar = r11.b.FOREGROUND;
        r11.b bVarB = null;
        com.tencent.mm.plugin.appbrand.y yVar = lVar instanceof com.tencent.mm.plugin.appbrand.y ? (com.tencent.mm.plugin.appbrand.y) lVar : null;
        if (yVar != null && (runtime = yVar.getRuntime()) != null && (hVar = runtime.M) != null) {
            bVarB = hVar.b();
        }
        return bVar != bVarB;
    }

    public String toString() {
        return "AutoPauseIfNotNavigateStrategyLU";
    }
}
