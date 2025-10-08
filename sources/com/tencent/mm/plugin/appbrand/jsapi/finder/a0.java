package com.tencent.mm.plugin.appbrand.jsapi.finder;

/* loaded from: classes8.dex */
public final class a0 implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiNavigateToMiniProgramForFinderProductShare$createNavigatorCallback$1$onNavigateResult$1 f76405d;

    public a0(JsApiNavigateToMiniProgramForFinderProductShare$createNavigatorCallback$1$onNavigateResult$1 jsApiNavigateToMiniProgramForFinderProductShare$createNavigatorCallback$1$onNavigateResult$1) {
        this.f76405d = jsApiNavigateToMiniProgramForFinderProductShare$createNavigatorCallback$1$onNavigateResult$1;
    }

    @Override // r11.f
    public final void a(String str, r11.b state) {
        kotlin.jvm.internal.o.g(state, "state");
        int iOrdinal = state.ordinal();
        if (iOrdinal == 0 || iOrdinal == 3) {
            dead();
        }
    }
}
