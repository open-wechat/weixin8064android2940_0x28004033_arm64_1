package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f127992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(b9 b9Var) {
        super(0);
        this.f127992d = b9Var;
    }

    @Override // di5.a
    public Object invoke() {
        b9 b9Var = this.f127992d;
        b9Var.G3();
        b9Var.G3();
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "requestInit CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(b9Var.f125846o, null, null, new w8(b9Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
