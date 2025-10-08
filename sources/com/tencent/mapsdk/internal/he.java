package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class he extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31177a;

    public he() {
        this.f31177a = 0;
    }

    private int a() {
        int i16 = this.f31177a + 1;
        this.f31177a = i16;
        return i16;
    }

    public he(long j16) {
        super(j16);
        this.f31177a = 0;
    }
}
