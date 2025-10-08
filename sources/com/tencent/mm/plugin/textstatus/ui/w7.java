package com.tencent.mm.plugin.textstatus.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class w7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusEditActivity f164420d;

    public w7(TextStatusEditActivity textStatusEditActivity) {
        this.f164420d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusEditActivity textStatusEditActivity = this.f164420d;
        Object systemService = textStatusEditActivity.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(textStatusEditActivity.Z6(), 0);
    }
}
