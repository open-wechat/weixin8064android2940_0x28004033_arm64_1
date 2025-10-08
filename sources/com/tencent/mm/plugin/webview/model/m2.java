package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public final class m2 implements wd1.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f172948a;

    public m2(u2 u2Var) {
        this.f172948a = u2Var;
    }

    @Override // wd1.i1
    public void a(wd1.h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        u2 u2Var = this.f172948a;
        int i16 = item.f390668h;
        u2Var.f173072i = i16;
        a3 a3Var = u2Var.f173067d;
        if (a3Var == null) {
            return;
        }
        a3Var.f172736i = i16;
    }
}
