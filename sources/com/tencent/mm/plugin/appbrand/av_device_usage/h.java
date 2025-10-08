package com.tencent.mm.plugin.appbrand.av_device_usage;

/* loaded from: classes8.dex */
public final class h extends j {

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f72296b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(b41.d scene, di5.a dataGetter) {
        super(scene, false, null);
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(dataGetter, "dataGetter");
        this.f72296b = dataGetter;
    }

    @Override // com.tencent.mm.plugin.appbrand.av_device_usage.j
    public boolean a() {
        return ((Boolean) this.f72296b.invoke()).booleanValue();
    }
}
