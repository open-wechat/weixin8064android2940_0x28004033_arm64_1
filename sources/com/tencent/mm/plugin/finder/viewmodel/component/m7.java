package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t7 f127089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(t7 t7Var) {
        super(0);
        this.f127089d = t7Var;
    }

    @Override // di5.a
    public Object invoke() {
        t7 t7Var = this.f127089d;
        t7Var.G3();
        t7Var.G3();
        com.tencent.mm.sdk.platformtools.m2.j(t7Var.f127879p, "requestInit CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(t7Var.f127878o, null, null, new o7(t7Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
