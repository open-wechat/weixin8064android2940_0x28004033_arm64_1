package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z8 f105270d;

    public y8(z8 z8Var) {
        this.f105270d = z8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42.c cVarO0;
        MMActivity context = this.f105270d.f101370d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (cVarO0 = pp2.k9.O0(jzVar, 0, 1, null)) == null) {
            return;
        }
        cVarO0.b(new fk2.n5(0));
    }
}
