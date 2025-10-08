package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gz extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31131a;

    public gz() {
        this.f31131a = 0;
    }

    private int a() {
        int i16 = this.f31131a + 1;
        this.f31131a = i16;
        return i16;
    }

    public gz(long j16) {
        super(j16);
        this.f31131a = 0;
    }
}
