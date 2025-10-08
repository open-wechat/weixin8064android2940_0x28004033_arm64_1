package com.tencent.mm.storage;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes4.dex */
public class w6 {

    /* renamed from: c, reason: collision with root package name */
    public static final w6 f183857c = new w6("timeline");

    /* renamed from: d, reason: collision with root package name */
    public static final w6 f183858d = new w6("album_friend");

    /* renamed from: e, reason: collision with root package name */
    public static final w6 f183859e = new w6("album_self");

    /* renamed from: f, reason: collision with root package name */
    public static final w6 f183860f = new w6("album_stranger");

    /* renamed from: g, reason: collision with root package name */
    public static final w6 f183861g = new w6("profile_friend");

    /* renamed from: h, reason: collision with root package name */
    public static final w6 f183862h = new w6("profile_stranger");

    /* renamed from: i, reason: collision with root package name */
    public static final w6 f183863i = new w6(FFmpegMetadataRetriever.METADATA_KEY_COMMENT);

    /* renamed from: j, reason: collision with root package name */
    public static final w6 f183864j = new w6("comment_detail");

    /* renamed from: k, reason: collision with root package name */
    public static final w6 f183865k = new w6("other");

    /* renamed from: l, reason: collision with root package name */
    public static final w6 f183866l = new w6("snssight");

    /* renamed from: m, reason: collision with root package name */
    public static final w6 f183867m = new w6("fts");

    /* renamed from: n, reason: collision with root package name */
    public static final w6 f183868n = new w6("storysight");

    /* renamed from: o, reason: collision with root package name */
    public static final w6 f183869o = new w6("storyalbum");

    /* renamed from: a, reason: collision with root package name */
    public final String f183870a;

    /* renamed from: b, reason: collision with root package name */
    public int f183871b = 0;

    public w6(String str) {
        this.f183870a = "";
        this.f183870a = str;
    }

    public static w6 a() {
        return new w6("album_self");
    }

    public static w6 c() {
        return new w6("snssight");
    }

    public static w6 d() {
        return new w6("timeline");
    }

    public w6 b(int i16) {
        this.f183871b = i16;
        return this;
    }

    public boolean equals(Object obj) {
        return obj instanceof w6 ? ((w6) obj).f183870a.equals(this.f183870a) : super.equals(obj);
    }

    public String toString() {
        return this.f183870a + "@" + this.f183871b;
    }
}
