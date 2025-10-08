package com.tencent.mm.plugin.finder.service;

/* loaded from: classes3.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f118596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Throwable th6) {
        super(0);
        this.f118596d = th6;
    }

    @Override // di5.a
    public Object invoke() {
        String message = this.f118596d.getMessage();
        return message == null ? "" : message;
    }
}
