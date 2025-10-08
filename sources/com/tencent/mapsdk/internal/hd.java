package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class hd extends hh {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "wtc")
    public int f31175a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "bwtc")
    public int f31176b;

    public hd() {
    }

    private void a() {
        this.f31175a++;
    }

    private void b() {
        this.f31176b++;
    }

    public hd(long j16) {
        super(j16);
    }
}
