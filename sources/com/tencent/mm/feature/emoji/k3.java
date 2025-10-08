package com.tencent.mm.feature.emoji;

import android.content.Context;
import wq4.fa0;

/* loaded from: classes.dex */
public final class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fa0 f62494e;

    public k3(Context context, int i16, int i17, fa0 fa0Var) {
        this.f62493d = context;
        this.f62494e = fa0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f62493d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        i1Var.f198461i = new i3(1001, 1000);
        i1Var.f198469q = new j3(1001, this.f62494e, context, 1000);
        i1Var.u();
    }
}
