package com.tencent.maas.moviecomposing.segments;

/* loaded from: classes6.dex */
public class GeographicInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29966a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29967b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29968c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29969d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29970e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29971f;

    public GeographicInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f29966a = str;
        this.f29967b = str2;
        this.f29968c = str3;
        this.f29969d = str4;
        this.f29970e = str5;
        this.f29971f = str6;
    }

    public String getAddress() {
        String str = this.f29971f;
        return str == null ? "" : str;
    }

    public String getCity() {
        String str = this.f29968c;
        return str == null ? "" : str;
    }

    public String getCountry() {
        String str = this.f29967b;
        return str == null ? "" : str;
    }

    public String getName() {
        String str = this.f29970e;
        return str == null ? "" : str;
    }

    public String getProvince() {
        String str = this.f29966a;
        return str == null ? "" : str;
    }

    public String getRegion() {
        String str = this.f29969d;
        return str == null ? "" : str;
    }
}
