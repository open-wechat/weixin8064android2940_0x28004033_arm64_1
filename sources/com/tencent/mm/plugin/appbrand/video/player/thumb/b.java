package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b implements i63.a {

    /* renamed from: a, reason: collision with root package name */
    public final j63.p f85614a;

    /* renamed from: b, reason: collision with root package name */
    public final String f85615b;

    /* renamed from: c, reason: collision with root package name */
    public final String f85616c;

    /* renamed from: d, reason: collision with root package name */
    public long f85617d;

    /* renamed from: e, reason: collision with root package name */
    public long f85618e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f85619f;

    /* renamed from: g, reason: collision with root package name */
    public String f85620g;

    /* renamed from: h, reason: collision with root package name */
    public int f85621h;

    public b(j63.p onePlayContext, String mediaId, String localPath) {
        kotlin.jvm.internal.o.g(onePlayContext, "onePlayContext");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(localPath, "localPath");
        this.f85614a = onePlayContext;
        this.f85615b = mediaId;
        this.f85616c = localPath;
        this.f85620g = "";
    }

    @Override // i63.a
    public boolean a() {
        long j16 = this.f85617d;
        if (j16 > 0) {
            long j17 = this.f85618e;
            if (j17 > 0 && j17 == j16) {
                return true;
            }
        }
        return false;
    }

    @Override // i63.a
    public long b() {
        return this.f85618e;
    }

    @Override // i63.a
    public long c() {
        return this.f85617d;
    }

    @Override // i63.a
    public void d(String fileFormat) {
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        this.f85620g = fileFormat;
        m2.j(((j63.q) this.f85614a).f("MemoryCache"), "updateFileFormat:".concat(fileFormat), null);
    }

    @Override // i63.a
    public boolean e() {
        return this.f85619f;
    }

    @Override // i63.a
    public void f(int i16) {
        m2.j(((j63.q) this.f85614a).f("MemoryCache"), "markStateError:" + i16, null);
    }

    @Override // i63.a
    public void g(long j16, long j17, int i16) {
        this.f85617d = j17;
        this.f85618e = j16;
        this.f85621h = i16;
    }

    @Override // i63.a
    public String getFilePath() {
        return this.f85616c;
    }

    @Override // i63.a
    public void h() {
        this.f85619f = true;
    }
}
