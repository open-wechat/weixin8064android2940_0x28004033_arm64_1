package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(b7 b7Var) {
        super(0);
        this.f105253d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strF = com.tencent.mm.sdk.platformtools.k2.f(this.f105253d.f100473d);
        return Boolean.valueOf(kotlin.jvm.internal.o.b(strF, "zh_CN") || kotlin.jvm.internal.o.b(strF, "zh_TW") || kotlin.jvm.internal.o.b(strF, "zh_HK"));
    }
}
