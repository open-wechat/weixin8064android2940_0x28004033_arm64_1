package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f100456d;

    public b1(j1 j1Var) {
        this.f100456d = j1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.N().p()).intValue() == 3) {
            a20Var.N().m();
        }
        this.f100456d.u().t();
    }
}
