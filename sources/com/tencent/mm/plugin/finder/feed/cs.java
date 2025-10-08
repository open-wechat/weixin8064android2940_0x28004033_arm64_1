package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class cs implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ js f100648d;

    public cs(js jsVar) {
        this.f100648d = jsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352589b = -2;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f100648d.i().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.Q(q3Var);
        }
    }
}
