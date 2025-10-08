package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hc extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    private int f31174a;

    public hc() {
        this.f31174a = 0;
    }

    public final int a() {
        int i16 = this.f31174a + 1;
        this.f31174a = i16;
        return i16;
    }

    public hc(long j16) {
        super(j16);
        this.f31174a = 0;
    }
}
