package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gq extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31115a;

    public gq() {
        this.f31115a = 0;
    }

    private int a() {
        int i16 = this.f31115a + 1;
        this.f31115a = i16;
        return i16;
    }

    public gq(long j16) {
        super(j16);
        this.f31115a = 0;
    }
}
