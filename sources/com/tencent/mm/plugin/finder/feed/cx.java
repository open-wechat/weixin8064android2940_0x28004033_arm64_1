package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class cx implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f100655e;

    public cx(yx yxVar, s65.q3 q3Var) {
        this.f100654d = yxVar;
        this.f100655e = q3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx yxVar = this.f100654d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout.u(((gz) orVar).g(), null, 1, null);
        }
        yxVar.onRefreshEnd(this.f100655e);
    }
}
