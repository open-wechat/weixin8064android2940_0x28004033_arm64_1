package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class no implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f124689d;

    public no(int i16) {
        this.f124689d = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof no) {
            return this.f124689d == ((no) obj).f124689d ? 0 : 1;
        }
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f124689d;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
