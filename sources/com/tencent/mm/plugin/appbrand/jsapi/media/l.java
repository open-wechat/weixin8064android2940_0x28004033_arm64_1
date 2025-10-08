package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public final class l implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final l f77070a = new l();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u1
    public boolean a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 appPauseType) {
        kotlin.jvm.internal.o.g(appPauseType, "appPauseType");
        return com.tencent.mm.plugin.appbrand.w0.LAUNCH_NATIVE_PAGE != appPauseType;
    }

    public String toString() {
        return "AutoPauseIfNotOpenNativeStrategy";
    }
}
