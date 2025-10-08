package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class yw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105312d;

    public yw(yx yxVar) {
        this.f105312d = yxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h42.n nVarM3;
        androidx.recyclerview.widget.e2 e2Var;
        yx yxVar = this.f105312d;
        MMActivity context = yxVar.f105314g;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(yxVar.f105321p)) == null || (e2Var = nVarM3.f258951o) == null) {
            return;
        }
        e2Var.b();
    }
}
