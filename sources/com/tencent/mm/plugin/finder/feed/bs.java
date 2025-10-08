package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class bs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ js f100552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(js jsVar) {
        super(0);
        this.f100552d = jsVar;
    }

    @Override // di5.a
    public Object invoke() {
        js jsVar = this.f100552d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = jsVar.i().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.postDelayed(new as(jsVar), 200L);
        }
        return oh5.f0.f319900a;
    }
}
