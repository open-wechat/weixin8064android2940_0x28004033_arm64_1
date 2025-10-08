package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gr extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31116a;

    public gr() {
        this.f31116a = 0;
    }

    private int a() {
        int i16 = this.f31116a + 1;
        this.f31116a = i16;
        return i16;
    }

    public gr(long j16) {
        super(j16);
        this.f31116a = 0;
    }
}
