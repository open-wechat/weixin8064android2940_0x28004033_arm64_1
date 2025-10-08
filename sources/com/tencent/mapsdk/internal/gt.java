package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gt extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31123a;

    public gt() {
        this.f31123a = 0;
    }

    private int a() {
        int i16 = this.f31123a + 1;
        this.f31123a = i16;
        return i16;
    }

    public gt(long j16) {
        super(j16);
        this.f31123a = 0;
    }
}
