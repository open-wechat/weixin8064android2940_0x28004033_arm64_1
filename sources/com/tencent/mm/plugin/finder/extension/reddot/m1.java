package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f99924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(s1 s1Var) {
        super(0);
        this.f99924d = s1Var;
    }

    @Override // di5.a
    public Object invoke() {
        k9.f99848b.observeForever(new l1(this.f99924d));
        return oh5.f0.f319900a;
    }
}
