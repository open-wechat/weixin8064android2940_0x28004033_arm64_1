package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f126602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f126603e;

    public i1(l1 l1Var, c1 c1Var) {
        this.f126602d = l1Var;
        this.f126603e = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f126602d.I3(false, this.f126603e);
    }
}
