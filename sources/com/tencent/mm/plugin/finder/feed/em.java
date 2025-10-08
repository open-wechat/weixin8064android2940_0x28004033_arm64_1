package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes.dex */
public final class em extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f100804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f100804d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = (Runnable) this.f100804d.f292782d;
        if (runnable != null) {
            runnable.run();
        }
        return oh5.f0.f319900a;
    }
}
