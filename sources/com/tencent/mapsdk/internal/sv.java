package com.tencent.mapsdk.internal;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import java.util.List;

/* loaded from: classes11.dex */
public final class sv extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    public static int f32967a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final int f32968b = 1000;

    /* renamed from: c, reason: collision with root package name */
    public static int f32969c = 100;

    /* renamed from: d, reason: collision with root package name */
    public static final int f32970d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final int f32971e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final int f32972f = 7;

    /* renamed from: g, reason: collision with root package name */
    @Json(name = ProviderConstants.API_COLNAME_FEATURE_VERSION)
    public int f32973g;

    /* renamed from: h, reason: collision with root package name */
    @Json(name = "frontier")
    public su f32974h;

    /* renamed from: i, reason: collision with root package name */
    @Json(name = "ver_data")
    public List<sr> f32975i;

    /* renamed from: j, reason: collision with root package name */
    @Json(name = "detail")
    public List<ss> f32976j;

    private int a() {
        return this.f32973g;
    }

    private su b() {
        return this.f32974h;
    }

    private List<sr> c() {
        return this.f32975i;
    }

    private List<ss> d() {
        return this.f32976j;
    }

    private void a(int i16) {
        this.f32973g = i16;
    }

    private void b(List<ss> list) {
        this.f32976j = list;
    }

    private void a(su suVar) {
        this.f32974h = suVar;
    }

    private void a(List<sr> list) {
        this.f32975i = list;
    }
}
