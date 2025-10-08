package com.tencent.mm.plugin.teenmode.ui;

import android.view.inputmethod.InputMethodManager;
import com.tenpay.android.wechat.TempSecureEditText;

/* loaded from: classes7.dex */
public final class a7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f163033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TempSecureEditText f163034f;

    public a7(TeenModePrivatePwdUI teenModePrivatePwdUI, boolean z16, TempSecureEditText tempSecureEditText) {
        this.f163032d = teenModePrivatePwdUI;
        this.f163033e = z16;
        this.f163034f = tempSecureEditText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163032d;
        teenModePrivatePwdUI.hideTenpayKB();
        if (this.f163033e) {
            Object systemService = teenModePrivatePwdUI.getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(this.f163034f, 0);
        }
    }
}
