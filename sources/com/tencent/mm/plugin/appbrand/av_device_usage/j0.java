package com.tencent.mm.plugin.appbrand.av_device_usage;

import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class j0 {
    public j0(kotlin.jvm.internal.i iVar) {
    }

    public final ParcelableAVDeviceUsageScene a(b41.d raw) {
        kotlin.jvm.internal.o.g(raw, "raw");
        for (ParcelableAVDeviceUsageScene parcelableAVDeviceUsageScene : ParcelableAVDeviceUsageScene.values()) {
            if (raw == parcelableAVDeviceUsageScene.f72274d) {
                return parcelableAVDeviceUsageScene;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
