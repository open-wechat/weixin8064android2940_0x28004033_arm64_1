package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f99604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c3 c3Var) {
        super(0);
        this.f99604d = c3Var;
    }

    @Override // di5.a
    public Object invoke() {
        k9.f99852d.observeForever(new a3(this.f99604d));
        return oh5.f0.f319900a;
    }
}
