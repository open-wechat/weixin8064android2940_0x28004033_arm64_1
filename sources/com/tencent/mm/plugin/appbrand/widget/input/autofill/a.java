package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class a implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f86045d;

    public a(c cVar) {
        this.f86045d = cVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        c cVar = this.f86045d;
        e0 e0Var = cVar.f86059f;
        if (e0Var == null || cVar.f86060g) {
            return;
        }
        e0Var.a("", d0.CANCEL);
    }
}
