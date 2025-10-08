package com.tencent.maas.model;

import com.tencent.maas.model.WMMaterialInfo;

/* loaded from: classes5.dex */
public class WMMaterialCategory {

    /* renamed from: a, reason: collision with root package name */
    public final WMMaterialInfo.WMMaterialType f29793a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29794b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29795c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29796d;

    public WMMaterialCategory(int i16, long j16, String str, String str2) {
        this.f29793a = WMMaterialInfo.WMMaterialType.a(i16);
        this.f29794b = j16;
        this.f29795c = str;
        this.f29796d = str2;
    }

    public long getCategoryID() {
        return this.f29794b;
    }

    public String getCategoryName() {
        return this.f29795c;
    }

    public WMMaterialInfo.WMMaterialType getMaterialType() {
        return this.f29793a;
    }

    public String getThumbnailURL() {
        return this.f29796d;
    }

    public String toString() {
        return "MJMaterialCategory{materialType=" + this.f29793a + ", categoryID='" + this.f29794b + "', categoryName='" + this.f29795c + "', thumbnailURL='" + this.f29796d + "'}";
    }
}
