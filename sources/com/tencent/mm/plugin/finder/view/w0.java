package com.tencent.mm.plugin.finder.view;

/* loaded from: classes9.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f125210a;

    /* renamed from: b, reason: collision with root package name */
    public de5.c f125211b;

    public w0(long j16) {
    }

    public final void a() {
        de5.c cVar = this.f125211b;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f125211b = null;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f125210a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f125210a = null;
    }
}
