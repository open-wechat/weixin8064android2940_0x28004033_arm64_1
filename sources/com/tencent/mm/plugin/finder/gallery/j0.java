package com.tencent.mm.plugin.finder.gallery;

import sf2.j5;

/* loaded from: classes2.dex */
public final class j0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f105552d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f105553e;

    public j0(i0 galleryTabData) {
        kotlin.jvm.internal.o.g(galleryTabData, "galleryTabData");
        this.f105552d = galleryTabData;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof j0) && ((j0) obj).f105552d.f105549a == this.f105552d.f105549a) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f105552d.f105549a;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
