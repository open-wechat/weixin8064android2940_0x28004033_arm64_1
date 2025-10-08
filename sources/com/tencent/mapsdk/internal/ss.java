package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.List;

/* loaded from: classes11.dex */
public class ss extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = oa.b.LEVEL)
    public int[] f32951a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "districts")
    public List<st> f32952b;

    private void a(int[] iArr) {
        this.f32951a = iArr;
    }

    private List<st> b() {
        return this.f32952b;
    }

    private void a(List<st> list) {
        this.f32952b = list;
    }

    private int[] a() {
        return this.f32951a;
    }
}
