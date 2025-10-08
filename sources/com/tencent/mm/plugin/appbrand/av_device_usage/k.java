package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final /* synthetic */ class k extends kotlin.jvm.internal.m implements di5.a {
    public k(Object obj) {
        super(0, obj, o.class, "checkIsAppBrandLivePusherInUse", "checkIsAppBrandLivePusherInUse()Z", 0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        synchronized (((o) this.receiver)) {
            z16 = ((HashSet) o.f72314j.get(b41.d.f11851h)) != null ? !r1.isEmpty() : false;
        }
        m2.j("MicroMsg.AVDeviceUsageDatas", "checkIsAppBrandLivePusherInUse, " + z16, null);
        return Boolean.valueOf(z16);
    }
}
