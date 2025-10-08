package com.tencent.mm.plugin.textstatus.ui;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class e9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163961d;

    public e9(TextStatusEditActivity textStatusEditActivity) {
        this.f163961d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusEditActivity textStatusEditActivity = this.f163961d;
        Object systemService = textStatusEditActivity.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(textStatusEditActivity.Z6(), 0);
    }
}
