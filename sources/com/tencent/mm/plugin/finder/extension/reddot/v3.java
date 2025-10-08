package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f100172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(r4 r4Var) {
        super(0);
        this.f100172d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f100172d.v().getInteger(2) > 0);
    }
}
