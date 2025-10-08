package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.view.FinderFavDrawer;

/* loaded from: classes2.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f103053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(e8 e8Var) {
        super(1);
        this.f103053d = e8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreData before lastBuffer ");
        if (this.f103053d.f100771f == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f103053d.f100771f;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb6.toString(), null);
        String userName = this.f103053d.a().getUserName();
        this.f103053d.getClass();
        com.tencent.mm.plugin.finder.view.r8 r8Var = FinderFavDrawer.B;
        new g32.x3(userName, 0, this.f103053d.f100771f, this.f103053d.a().getId(), 2).j().i(new p7(this.f103053d)).s(new q7(this.f103053d, task)).m(this.f103053d);
        return oh5.f0.f319900a;
    }
}
