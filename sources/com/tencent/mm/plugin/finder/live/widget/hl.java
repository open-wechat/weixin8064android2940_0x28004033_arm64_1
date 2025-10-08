package com.tencent.mm.plugin.finder.live.widget;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final class hl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kl f111992d;

    public hl(kl klVar) {
        this.f111992d = klVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kl klVar = this.f111992d;
        klVar.f112333o.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) klVar.f112325d.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(klVar.f112333o, 0);
        }
    }
}
