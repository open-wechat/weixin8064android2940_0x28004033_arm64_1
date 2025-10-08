package com.tencent.mm.pluginsdk.res.downloader.model;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class u implements k {

    /* renamed from: a, reason: collision with root package name */
    public final String f179413a;

    /* renamed from: b, reason: collision with root package name */
    public final int f179414b;

    /* renamed from: c, reason: collision with root package name */
    public final String f179415c;

    /* renamed from: d, reason: collision with root package name */
    public final String f179416d;

    /* renamed from: e, reason: collision with root package name */
    public final int f179417e;

    /* renamed from: f, reason: collision with root package name */
    public final String f179418f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f179419g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public volatile int f179420h = 15000;

    /* renamed from: i, reason: collision with root package name */
    public volatile int f179421i = 20000;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f179422j = 15000;

    /* renamed from: k, reason: collision with root package name */
    public final int f179423k;

    public u(String str, String str2, String str3, String str4, String str5, String str6, int i16, int i17, int i18) {
        this.f179413a = str;
        this.f179415c = str2;
        this.f179416d = str4;
        this.f179418f = str5;
        this.f179423k = i16;
        this.f179414b = i17;
        this.f179417e = Math.max(i18, 0);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.k
    public String a() {
        return this.f179413a;
    }

    public String b() {
        return this.f179415c;
    }

    public String c() {
        return this.f179416d;
    }
}
