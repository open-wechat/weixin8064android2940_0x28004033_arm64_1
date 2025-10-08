package com.tencent.mm.pluginsdk.res.downloader.model;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f179354a;

    /* renamed from: b, reason: collision with root package name */
    public final String f179355b;

    /* renamed from: c, reason: collision with root package name */
    public final String f179356c;

    /* renamed from: d, reason: collision with root package name */
    public final int f179357d;

    /* renamed from: e, reason: collision with root package name */
    public final int f179358e;

    /* renamed from: f, reason: collision with root package name */
    public final String f179359f;

    /* renamed from: g, reason: collision with root package name */
    public final long f179360g;

    /* renamed from: h, reason: collision with root package name */
    public final String f179361h;

    /* renamed from: i, reason: collision with root package name */
    public final String f179362i;

    /* renamed from: j, reason: collision with root package name */
    public final String f179363j;

    /* renamed from: k, reason: collision with root package name */
    public final int f179364k;

    /* renamed from: l, reason: collision with root package name */
    public volatile int f179365l;

    public a(String str, String str2, String str3, int i16, int i17, String str4, long j16, String str5, String str6, String str7, int i18) {
        this.f179354a = str;
        this.f179355b = str2;
        this.f179356c = str3;
        this.f179357d = i16;
        this.f179358e = i17;
        this.f179365l = i17;
        this.f179359f = str4;
        this.f179360g = j16;
        this.f179362i = str6;
        this.f179363j = str7;
        this.f179361h = str5;
        this.f179364k = i18;
    }

    public String toString() {
        return "BaseResDownloadRequest | urlKey='" + this.f179355b + "', networkType=" + this.f179357d + ", expireTime=" + this.f179360g + ", fileVersion=" + this.f179356c + ", maxRetryTimes=" + this.f179358e + ", md5='" + this.f179361h + "', groupId1='" + this.f179362i + "', groupId2='" + this.f179363j + "', filePath='" + this.f179359f + "', retryTimes=" + this.f179365l + ", status=0, priority=" + this.f179364k;
    }
}
