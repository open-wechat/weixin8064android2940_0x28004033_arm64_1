package com.tencent.mm.ui.contact;

/* loaded from: classes.dex */
public final class u8 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final v8 f194260d;

    /* renamed from: e, reason: collision with root package name */
    public int f194261e;

    public u8(v8 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f194260d = data;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f194260d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f194261e;
    }
}
