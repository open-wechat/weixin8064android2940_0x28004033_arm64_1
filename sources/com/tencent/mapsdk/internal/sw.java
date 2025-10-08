package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;

/* loaded from: classes11.dex */
public class sw extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "error")
    public int f32977a = Integer.MIN_VALUE;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "info")
    public sv f32978b;

    private int a() {
        return this.f32977a;
    }

    private sv b() {
        return this.f32978b;
    }

    private void a(int i16) {
        this.f32977a = i16;
    }

    private void a(sv svVar) {
        this.f32978b = svVar;
    }
}
