package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r1 f95666d;

    public q1(r1 r1Var) {
        this.f95666d = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = this.f95666d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r1Var.f95704e.f95797f.f94792p;
        if (cVar != null) {
            cVar.c();
            r1Var.f95704e.f95797f.f94792p.notifyDataSetChanged();
        }
    }
}
