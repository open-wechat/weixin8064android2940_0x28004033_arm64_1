package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public final class h implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final u1 f76980a;

    /* renamed from: b, reason: collision with root package name */
    public final u1 f76981b;

    public h(u1 left, u1 right) {
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(right, "right");
        this.f76980a = left;
        this.f76981b = right;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u1
    public boolean a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.w0 appPauseType) {
        kotlin.jvm.internal.o.g(appPauseType, "appPauseType");
        return this.f76980a.a(lVar, appPauseType) && this.f76981b.a(lVar, appPauseType);
    }

    public String toString() {
        return "AutoPauseCombinedStrategy(left=" + this.f76980a + ", right=" + this.f76981b + ')';
    }
}
