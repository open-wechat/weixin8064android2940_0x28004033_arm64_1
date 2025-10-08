package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f100254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.y7 f100255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16, pp2.y7 y7Var) {
        super(0);
        this.f100254d = j16;
        this.f100255e = y7Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f100254d);
        sb6.append(';');
        sb6.append(this.f100255e);
        return sb6.toString();
    }
}
