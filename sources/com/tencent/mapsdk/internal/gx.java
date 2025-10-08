package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gx extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31129a;

    public gx() {
        this.f31129a = 0;
    }

    private int a() {
        int i16 = this.f31129a + 1;
        this.f31129a = i16;
        return i16;
    }

    public gx(long j16) {
        super(j16);
        this.f31129a = 0;
    }
}
