package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f103103d;

    public s1(b2 b2Var) {
        this.f103103d = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.N().p()).intValue() == 3) {
            a20Var.N().m();
        }
        hi2.a1 a1Var = ((l2) this.f103103d.e()).f102684e;
        a1Var.getClass();
        d05.e.launch$default(a1Var, null, null, new hi2.x0(a1Var, null), 3, null);
    }
}
