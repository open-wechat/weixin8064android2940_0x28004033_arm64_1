package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes3.dex */
public final class s8 implements nb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r9 f95759a;

    public s8(r9 r9Var) {
        this.f95759a = r9Var;
    }

    @Override // com.tencent.mm.plugin.fav.ui.nb
    public final void a() {
        r9 r9Var = this.f95759a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.c();
        s65.a1.f(new r8(r9Var));
    }
}
