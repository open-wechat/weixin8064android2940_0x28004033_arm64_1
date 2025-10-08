package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;

/* loaded from: classes13.dex */
public final class a9 implements w02.i {

    /* renamed from: a */
    public final /* synthetic */ r9 f94902a;

    public a9(r9 r9Var) {
        this.f94902a = r9Var;
    }

    @Override // w02.i
    public final void a(String str) {
        r9 r9Var = this.f94902a;
        if (r9Var.getContext() instanceof FavBaseUI) {
            Activity context = r9Var.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.FavBaseUI");
            ((FavBaseUI) context).a7(str);
        }
    }
}
