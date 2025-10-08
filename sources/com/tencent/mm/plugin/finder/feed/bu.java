package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class bu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f100555d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu(ju juVar) {
        super(0);
        this.f100555d = juVar;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutF = ((ou) this.f100555d.c()).f();
        refreshLoadMoreLayoutF.postDelayed(new wt(refreshLoadMoreLayoutF, false), 0L);
        return oh5.f0.f319900a;
    }
}
