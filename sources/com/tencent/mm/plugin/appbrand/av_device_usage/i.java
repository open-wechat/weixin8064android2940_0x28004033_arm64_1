package com.tencent.mm.plugin.appbrand.av_device_usage;

/* loaded from: classes8.dex */
public final class i extends j {

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.g0 f72299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(b41.d scene, androidx.lifecycle.j0 mutable) {
        super(scene, true, null);
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(mutable, "mutable");
        this.f72299b = mutable;
    }

    @Override // com.tencent.mm.plugin.appbrand.av_device_usage.j
    public boolean a() {
        Boolean bool = (Boolean) this.f72299b.getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }
}
