package com.tencent.mm.vfs;

/* loaded from: classes5.dex */
public final class d0 extends u {

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f199578b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(v cleanType, di5.l cleanerCreator) {
        super(cleanType.f199900d);
        kotlin.jvm.internal.o.g(cleanType, "cleanType");
        kotlin.jvm.internal.o.g(cleanerCreator, "cleanerCreator");
        this.f199578b = cleanerCreator;
    }

    @Override // com.tencent.mm.vfs.u
    public di5.l a() {
        return this.f199578b;
    }
}
