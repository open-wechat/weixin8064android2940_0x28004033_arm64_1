package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.view.FinderFavDrawer;

/* loaded from: classes2.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f105192d;

    /* renamed from: e */
    public final /* synthetic */ e8 f105193e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f105194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(boolean z16, e8 e8Var, di5.l lVar) {
        super(1);
        this.f105192d = z16;
        this.f105193e = e8Var;
        this.f105194f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "refreshData " + this.f105192d, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String userName = this.f105193e.a().getUserName();
        this.f105193e.getClass();
        com.tencent.mm.plugin.finder.view.r8 r8Var = FinderFavDrawer.B;
        new g32.x3(userName, 0, this.f105193e.f100771f, this.f105193e.a().getId(), 2).j().i(new u7(this.f105193e)).s(new w7(this.f105194f, this.f105193e, this.f105192d, jCurrentTimeMillis, task)).m(this.f105193e);
        return oh5.f0.f319900a;
    }
}
