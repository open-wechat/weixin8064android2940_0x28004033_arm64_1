package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class qh implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f98660a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ji f98661b;

    public qh(kotlin.jvm.internal.c0 c0Var, ji jiVar) {
        this.f98660a = c0Var;
        this.f98661b = jiVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        xm2.o9 o9Var;
        if (this.f98660a.f292771d || (o9Var = this.f98661b.C) == null) {
            return;
        }
        o9Var.play();
    }
}
