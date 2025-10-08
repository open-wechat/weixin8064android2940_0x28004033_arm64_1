package com.tencent.mm.plugin.fav.ui;

import android.view.View;

/* loaded from: classes13.dex */
public final class l9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ r9 f95574a;

    /* renamed from: b */
    public final /* synthetic */ View f95575b;

    /* renamed from: c */
    public final /* synthetic */ int f95576c;

    /* renamed from: d */
    public final /* synthetic */ vz1.d2 f95577d;

    public l9(r9 r9Var, View view, int i16, vz1.d2 d2Var) {
        this.f95574a = r9Var;
        this.f95575b = view;
        this.f95576c = i16;
        this.f95577d = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95574a.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.m(this.f95575b, this.f95576c, this.f95577d);
    }
}
