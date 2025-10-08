package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.EditText;

/* loaded from: classes7.dex */
public final class fc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f138267d;

    public fc(EditText editText) {
        this.f138267d = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText = this.f138267d;
        if (editText.findFocus() == null) {
            editText.requestFocus();
        }
    }
}
