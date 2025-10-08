package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f100379e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(b7 b7Var, long j16) {
        super(0);
        this.f100378d = b7Var;
        this.f100379e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        tn2.n nVar = this.f100378d.f100482o;
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.DrawerPresenter", "onJumpToLastViewed viewCallback is null!!!", null);
        } else {
            nVar.A(true);
            kotlinx.coroutines.l.d(us4.m.a(nVar.s()), kotlinx.coroutines.p1.f293214a, null, new z6(this.f100378d, this.f100379e, nVar, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
