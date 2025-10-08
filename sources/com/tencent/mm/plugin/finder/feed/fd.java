package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class fd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f100855d;

    /* renamed from: e */
    public final /* synthetic */ FinderItem f100856e;

    /* renamed from: f */
    public final /* synthetic */ hd f100857f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f100858g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(boolean z16, FinderItem finderItem, hd hdVar, di5.l lVar) {
        super(1);
        this.f100855d = z16;
        this.f100856e = finderItem;
        this.f100857f = hdVar;
        this.f100858g = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "refreshData " + this.f100855d, null);
        new g32.y3(this.f100856e, this.f100857f.getScene(), this.f100857f.f101048u, this.f100857f.f101037g).j().i(new cd(this.f100857f)).s(new ed(this.f100858g, this.f100857f, this.f100855d, this.f100856e, System.currentTimeMillis(), task)).m(this.f100857f);
        return oh5.f0.f319900a;
    }
}
