package com.tencent.mm.pluginsdk.res.downloader.model;

import android.os.Bundle;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f179424a;

    /* renamed from: b, reason: collision with root package name */
    public final String f179425b;

    /* renamed from: c, reason: collision with root package name */
    public final String f179426c;

    /* renamed from: d, reason: collision with root package name */
    public final long f179427d;

    /* renamed from: e, reason: collision with root package name */
    public final String f179428e;

    /* renamed from: f, reason: collision with root package name */
    public final String f179429f;

    /* renamed from: g, reason: collision with root package name */
    public final int f179430g;

    /* renamed from: h, reason: collision with root package name */
    public final Exception f179431h;

    /* renamed from: i, reason: collision with root package name */
    public final int f179432i;

    /* renamed from: j, reason: collision with root package name */
    public final Bundle f179433j;

    public v(String str, String str2, String str3, String str4, long j16, String str5, int i16, Exception exc, int i17) {
        this.f179433j = new Bundle();
        this.f179429f = str;
        this.f179424a = str2;
        this.f179425b = str3;
        this.f179426c = str4;
        this.f179427d = j16;
        this.f179428e = str5;
        this.f179430g = i16;
        this.f179431h = exc;
        this.f179432i = i17;
    }

    public String toString() {
        return "NetworkResponse{urlKey='" + this.f179424a + "', url='" + this.f179425b + "', filePath='" + this.f179426c + "', contentLength=" + this.f179427d + ", contentType='" + this.f179428e + "', status=" + this.f179430g + ", e=" + this.f179431h + '}';
    }

    public v(String str, String str2, String str3, String str4, long j16, String str5, int i16, Exception exc) {
        this(str, str2, str3, str4, j16, str5, i16, exc, -1);
    }

    public v(u uVar, int i16, long j16, String str) {
        this(uVar.c(), uVar.f179413a, uVar.f179418f, uVar.b(), j16, str, i16, null, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(i iVar, int i16, long j16, String str) {
        x xVar = (x) iVar;
        this(iVar.getGroupId(), xVar.f(), iVar.a(), xVar.e(), j16, str, i16, null, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(i iVar, Exception exc, int i16, int i17) {
        x xVar = (x) iVar;
        this(iVar.getGroupId(), xVar.f(), iVar.a(), xVar.e(), -1L, null, i17, exc, i16);
    }
}
