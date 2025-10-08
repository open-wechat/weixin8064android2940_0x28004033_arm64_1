package com.tencent.mm.plugin.finder.playlist;

import sf2.j5;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ss0 f115384d;

    /* renamed from: e, reason: collision with root package name */
    public int f115385e;

    /* renamed from: f, reason: collision with root package name */
    public int f115386f;

    public e(ss0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f115384d = info;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return e.class.hashCode();
    }
}
