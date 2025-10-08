package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hj extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "customLayerTimes")
    public int f31206a;

    public hj() {
    }

    private int a() {
        int i16 = this.f31206a + 1;
        this.f31206a = i16;
        return i16;
    }

    public hj(long j16) {
        super(j16);
    }
}
