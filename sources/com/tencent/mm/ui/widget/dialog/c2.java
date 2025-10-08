package com.tencent.mm.ui.widget.dialog;

import android.view.View;

/* loaded from: classes3.dex */
public class c2 extends o9.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f198362a;

    public c2(v1 v1Var) {
        this.f198362a = v1Var;
    }

    @Override // o9.c
    public void a(View view, float f16) {
    }

    @Override // o9.c
    public void b(View view, int i16) {
        if (i16 == 4) {
            v1 v1Var = this.f198362a;
            if (v1Var.e() && v1Var.f198616d.isShowing()) {
                v1Var.o();
            }
        }
    }
}
