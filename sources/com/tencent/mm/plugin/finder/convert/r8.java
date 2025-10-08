package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class r8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98734e;

    public r8(od odVar, c75.s0 s0Var) {
        this.f98733d = odVar;
        this.f98734e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f98734e;
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        this.f98733d.C(s0Var, (BaseFinderFeed) obj);
    }
}
