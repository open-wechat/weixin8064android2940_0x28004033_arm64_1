package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class ia implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ la f101127d;

    public ia(la laVar) {
        this.f101127d = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42.n nVarM3;
        androidx.recyclerview.widget.e2 e2Var;
        la laVar = this.f101127d;
        MMActivity context = laVar.f103190d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(laVar.f101410m)) == null || (e2Var = nVarM3.f258951o) == null) {
            return;
        }
        e2Var.b();
    }
}
