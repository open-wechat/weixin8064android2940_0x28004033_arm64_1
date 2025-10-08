package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes3.dex */
public final class w2 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final v2 f143161d;

    public w2(v2 lyricInfo) {
        kotlin.jvm.internal.o.g(lyricInfo, "lyricInfo");
        this.f143161d = lyricInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f143161d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 7;
    }
}
