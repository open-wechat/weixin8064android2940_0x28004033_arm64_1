package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tenpay.android.wechat.MyKeyboardWindow;

/* loaded from: classes7.dex */
public final class z6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f163301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f163302f;

    public z6(TeenModePrivatePwdUI teenModePrivatePwdUI, View view, int i16) {
        this.f163300d = teenModePrivatePwdUI;
        this.f163301e = view;
        this.f163302f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163300d;
        View view = teenModePrivatePwdUI.f163008r;
        if (view == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        boolean zIsShown = view.isShown();
        View view2 = this.f163301e;
        if (!zIsShown && view2.isShown()) {
            teenModePrivatePwdUI.showTenpayKB();
        }
        MyKeyboardWindow myKeyboardWindow = teenModePrivatePwdUI.f163007q;
        if (myKeyboardWindow == null) {
            kotlin.jvm.internal.o.o("mKeyboard");
            throw null;
        }
        myKeyboardWindow.setXMode(this.f163302f);
        MyKeyboardWindow myKeyboardWindow2 = teenModePrivatePwdUI.f163007q;
        if (myKeyboardWindow2 == null) {
            kotlin.jvm.internal.o.o("mKeyboard");
            throw null;
        }
        kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.widget.EditText");
        myKeyboardWindow2.setInputEditText((EditText) view2);
        Object systemService = teenModePrivatePwdUI.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view2.getWindowToken(), 0);
    }
}
