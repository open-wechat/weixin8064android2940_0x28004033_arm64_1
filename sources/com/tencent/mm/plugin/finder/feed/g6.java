package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(b7 b7Var) {
        super(1);
        this.f100930d = b7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        b7 b7Var = this.f100930d;
        b7Var.f100476g.c(jLongValue);
        y2 y2Var = b7Var.f100483p;
        if (y2Var != null) {
            y2Var.a(jLongValue, 0L, false);
        }
        return oh5.f0.f319900a;
    }
}
