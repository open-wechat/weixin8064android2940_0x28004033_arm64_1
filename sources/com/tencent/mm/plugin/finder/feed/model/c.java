package com.tencent.mm.plugin.finder.feed.model;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f101866a;

    /* renamed from: b, reason: collision with root package name */
    public final String f101867b;

    /* renamed from: c, reason: collision with root package name */
    public final int f101868c;

    /* renamed from: d, reason: collision with root package name */
    public final int f101869d;

    /* renamed from: e, reason: collision with root package name */
    public final String f101870e;

    /* renamed from: f, reason: collision with root package name */
    public final String f101871f;

    /* renamed from: g, reason: collision with root package name */
    public final String f101872g;

    /* renamed from: h, reason: collision with root package name */
    public final String f101873h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f101874i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f101875j;

    public c(String str, String str2, int i16, int i17, String str3, String str4, String str5, String str6, byte[] MMListenItemByteArray, byte[] bArr) {
        kotlin.jvm.internal.o.g(MMListenItemByteArray, "MMListenItemByteArray");
        this.f101866a = str;
        this.f101867b = str2;
        this.f101868c = i16;
        this.f101869d = i17;
        this.f101870e = str3;
        this.f101871f = str4;
        this.f101872g = str5;
        this.f101873h = str6;
        this.f101874i = MMListenItemByteArray;
        this.f101875j = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f101866a, cVar.f101866a) && kotlin.jvm.internal.o.b(this.f101867b, cVar.f101867b) && this.f101868c == cVar.f101868c && this.f101869d == cVar.f101869d && kotlin.jvm.internal.o.b(this.f101870e, cVar.f101870e) && kotlin.jvm.internal.o.b(this.f101871f, cVar.f101871f) && kotlin.jvm.internal.o.b(this.f101872g, cVar.f101872g) && kotlin.jvm.internal.o.b(this.f101873h, cVar.f101873h) && kotlin.jvm.internal.o.b(this.f101874i, cVar.f101874i) && kotlin.jvm.internal.o.b(this.f101875j, cVar.f101875j);
    }

    public int hashCode() {
        String str = this.f101866a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f101867b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f101868c)) * 31) + Integer.hashCode(this.f101869d)) * 31;
        String str3 = this.f101870e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f101871f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f101872g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f101873h;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + Arrays.hashCode(this.f101874i)) * 31;
        byte[] bArr = this.f101875j;
        return iHashCode6 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "AudioInfo(title=" + this.f101866a + ", cover=" + this.f101867b + ", duration=" + this.f101868c + ", listenType=" + this.f101869d + ", listenId=" + this.f101870e + ", categoryId=" + this.f101871f + ", baseListenId=" + this.f101872g + ", feedId=" + this.f101873h + ", MMListenItemByteArray=" + Arrays.toString(this.f101874i) + ", MMListenCategoryItemByteArray=" + Arrays.toString(this.f101875j) + ')';
    }
}
