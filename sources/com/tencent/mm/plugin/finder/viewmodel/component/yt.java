package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class yt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f128422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f128423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128424f;

    public yt(BaseFinderFeed baseFinderFeed, bu buVar, c75.s0 s0Var) {
        this.f128422d = baseFinderFeed;
        this.f128423e = buVar;
        this.f128424f = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (bu.B.get(Long.valueOf(this.f128422d.getItemId())) != null) {
            bu buVar = this.f128423e;
            buVar.getClass();
            System.currentTimeMillis();
            c75.s0 s0Var = this.f128424f;
            buVar.j4(s0Var, new ut(buVar, s0Var));
        }
    }
}
