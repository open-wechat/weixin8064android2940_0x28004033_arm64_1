package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class x extends ue0.e {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f72334e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.b0 f72335d;

    public x(androidx.lifecycle.b0 lifecycleRegistry) {
        kotlin.jvm.internal.o.g(lifecycleRegistry, "lifecycleRegistry");
        this.f72335d = lifecycleRegistry;
    }

    @Override // ue0.f
    public void f(Bundle bundle) {
        if (bundle != null && bundle.getBoolean("lifecycleOnDestroy", false)) {
            m2.j("MicroMsg.AVDeviceUsageClientService", "LifecycleSendStub.onCallback, onDestroy", null);
            ue.e.e(new w(this));
        }
    }
}
