package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f100149d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(r4 r4Var) {
        super(0);
        this.f100149d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4Var = this.f100149d;
        return new u4(r4Var.f100024a, r4Var.v().getInteger(1), new t3(r4Var));
    }
}
