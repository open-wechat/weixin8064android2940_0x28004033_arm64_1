package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes9.dex */
public final class d2 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final long f143003d;

    /* renamed from: e, reason: collision with root package name */
    public final xa3.u f143004e;

    /* renamed from: f, reason: collision with root package name */
    public final int f143005f;

    public d2(long j16, xa3.u musicMv, int i16) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        this.f143003d = j16;
        this.f143004e = musicMv;
        this.f143005f = i16;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f143003d;
    }

    @Override // c75.c
    public int h() {
        return 5;
    }
}
