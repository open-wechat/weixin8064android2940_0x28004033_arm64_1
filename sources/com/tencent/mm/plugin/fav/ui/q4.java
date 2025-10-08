package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f95672d;

    public q4(r4 r4Var) {
        this.f95672d = r4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = this.f95672d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r4Var.f95709e.f95778f.f94855o;
        if (cVar != null) {
            cVar.c();
            r4Var.f95709e.f95778f.f94855o.notifyDataSetChanged();
        }
    }
}
