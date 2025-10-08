package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class qm implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f124866d;

    public qm(int i16) {
        this.f124866d = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof qm) {
            return this.f124866d == ((qm) obj).f124866d ? 0 : 1;
        }
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f124866d;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
