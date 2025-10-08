package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class ys implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lt f105306d;

    public ys(lt ltVar) {
        this.f105306d = ltVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352589b = -2;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = this.f105306d.f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.Q(q3Var);
        }
    }
}
