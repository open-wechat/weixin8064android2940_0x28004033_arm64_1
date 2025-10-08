package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gw extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31128a;

    public gw() {
        this.f31128a = 0;
    }

    private int a() {
        int i16 = this.f31128a + 1;
        this.f31128a = i16;
        return i16;
    }

    public gw(long j16) {
        super(j16);
        this.f31128a = 0;
    }
}
