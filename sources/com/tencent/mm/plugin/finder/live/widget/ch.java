package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class ch implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ dh f111440d;

    /* renamed from: e */
    public final /* synthetic */ hh f111441e;

    public ch(dh dhVar, hh hhVar) {
        this.f111440d = dhVar;
        this.f111441e = hhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Window windowB;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f111440d.f198375d;
        if (v1Var != null && (windowB = v1Var.b()) != null) {
            windowB.setSoftInputMode(18);
        }
        hh hhVar = this.f111441e;
        EditText editText = hhVar.f111982o;
        hhVar.getClass();
        if (editText != null) {
            editText.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 0);
        }
    }
}
