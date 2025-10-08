package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hi extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31205a;

    public hi() {
        this.f31205a = 0;
    }

    private int a() {
        int i16 = this.f31205a + 1;
        this.f31205a = i16;
        return i16;
    }

    public hi(long j16) {
        super(j16);
        this.f31205a = 0;
    }
}
