package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.View;

/* loaded from: classes12.dex */
public class f implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f86067d;

    public f(k kVar) {
        this.f86067d = kVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        k kVar = this.f86067d;
        if (z16) {
            kVar.d();
            return;
        }
        s sVar = kVar.f86074b;
        if (sVar.b()) {
            c0 c0Var = (c0) sVar.f86028d.getAdapter();
            sVar.a();
            c cVar = (c) c0Var;
            cVar.f86058e.f86074b.f86026b.setOnDismissListener(null);
            cVar.f86058e = null;
        }
    }
}
