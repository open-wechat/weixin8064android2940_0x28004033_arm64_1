package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class gv extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "showCount")
    public int f31127a;

    public gv() {
        this.f31127a = 0;
    }

    private int a() {
        int i16 = this.f31127a + 1;
        this.f31127a = i16;
        return i16;
    }

    public gv(long j16) {
        super(j16);
        this.f31127a = 0;
    }
}
