package com.tencent.mm.modelimage;

/* loaded from: classes3.dex */
public final class p2 implements un4.a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f67028a;

    /* renamed from: b, reason: collision with root package name */
    public final String f67029b;

    public p2(boolean z16, String weAppSourceUsername) {
        kotlin.jvm.internal.o.g(weAppSourceUsername, "weAppSourceUsername");
        this.f67028a = z16;
        this.f67029b = weAppSourceUsername;
    }

    @Override // un4.a
    public boolean a() {
        return this.f67028a;
    }

    @Override // un4.a
    public un4.b b(un4.b msgSrc) {
        kotlin.jvm.internal.o.g(msgSrc, "msgSrc");
        msgSrc.L(this.f67029b);
        return msgSrc;
    }
}
