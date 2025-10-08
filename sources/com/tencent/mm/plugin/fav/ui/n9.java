package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes3.dex */
public final class n9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95619d;

    public n9(r9 r9Var) {
        this.f95619d = r9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "do refresh job", null);
        r9 r9Var = this.f95619d;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.c();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
        if (cVar2 != null) {
            cVar2.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
    }
}
