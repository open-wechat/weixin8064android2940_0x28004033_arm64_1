package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(b7 b7Var) {
        super(1);
        this.f100844d = b7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.V(new e6(this.f100844d));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "getQrcode err " + it.f66520a + ' ' + it.f66521b, null);
        return oh5.f0.f319900a;
    }
}
