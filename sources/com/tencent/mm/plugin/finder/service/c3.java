package com.tencent.mm.plugin.finder.service;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f118575d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(Throwable th6) {
        super(0);
        this.f118575d = th6;
    }

    @Override // di5.a
    public Object invoke() {
        String message = this.f118575d.getMessage();
        return message == null ? "" : message;
    }
}
