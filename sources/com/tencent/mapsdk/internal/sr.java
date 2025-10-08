package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public final class sr extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    public static final int f32946a = 1;

    /* renamed from: b, reason: collision with root package name */
    public static final int f32947b = 2;

    /* renamed from: c, reason: collision with root package name */
    public static final int f32948c = 3;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "scenetype")
    public int f32949d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "tilesrc")
    public sx f32950e;

    private int a() {
        return this.f32949d;
    }

    private sx b() {
        return this.f32950e;
    }

    private void c() {
        this.f32949d = 1;
    }

    private void a(sx sxVar) {
        this.f32950e = sxVar;
    }
}
