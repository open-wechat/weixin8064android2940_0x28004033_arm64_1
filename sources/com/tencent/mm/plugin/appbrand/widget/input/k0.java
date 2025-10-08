package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.KeyEvent;

/* loaded from: classes12.dex */
public class k0 implements q4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86254a;

    public k0(p0 p0Var) {
        this.f86254a = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.q4
    public boolean a(int i16, KeyEvent keyEvent) {
        if (i16 != 67) {
            return false;
        }
        p0 p0Var = this.f86254a;
        if (l5.d(p0Var.f86341q.getText())) {
            return false;
        }
        p0Var.u(p0Var.f86341q.getText().toString());
        return true;
    }
}
