package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gy extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31130a;

    public gy() {
        this.f31130a = 0;
    }

    private int a() {
        int i16 = this.f31130a + 1;
        this.f31130a = i16;
        return i16;
    }

    public gy(long j16) {
        super(j16);
        this.f31130a = 0;
    }
}
