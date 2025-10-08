package com.tencent.mm.plugin.datareport.cgi;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f91267a;

    /* renamed from: b, reason: collision with root package name */
    public final int f91268b;

    /* renamed from: c, reason: collision with root package name */
    public final String f91269c;

    /* renamed from: d, reason: collision with root package name */
    public final int f91270d;

    public a(int i16, int i17, String str, int i18) {
        this.f91267a = 0;
        this.f91268b = 0;
        this.f91269c = "";
        this.f91270d = 0;
        this.f91267a = i16;
        this.f91268b = i17;
        this.f91269c = str;
        this.f91270d = i18;
    }

    public String toString() {
        return "CgiRouterInfo{businessId=" + this.f91267a + ", cmdId=" + this.f91268b + ", cgiPath='" + this.f91269c + "', tryCount=" + this.f91270d + '}';
    }
}
