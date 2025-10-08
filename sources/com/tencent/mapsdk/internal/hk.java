package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hk extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    private int f31207a;

    public hk() {
        this.f31207a = 0;
    }

    public final int a() {
        int i16 = this.f31207a + 1;
        this.f31207a = i16;
        return i16;
    }

    public hk(long j16) {
        super(j16);
        this.f31207a = 0;
    }
}
