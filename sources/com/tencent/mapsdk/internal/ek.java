package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.List;

/* loaded from: classes11.dex */
public class ek extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "layers")
    public List<ej> f30728a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "enable")
    private int f30729b;

    private List<ej> b() {
        return this.f30728a;
    }

    public final boolean a() {
        return this.f30729b == 1;
    }

    public String toString() {
        return "DataLayerInfo{enable=" + this.f30729b + ", layers=" + this.f30728a + '}';
    }
}
