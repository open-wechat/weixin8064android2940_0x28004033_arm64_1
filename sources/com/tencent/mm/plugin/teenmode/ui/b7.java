package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tenpay.android.wechat.TempSecureEditText;

/* loaded from: classes7.dex */
public final class b7 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f163042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f163043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f163044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TempSecureEditText f163045h;

    public b7(TeenModePrivatePwdUI teenModePrivatePwdUI, boolean z16, View.OnFocusChangeListener onFocusChangeListener, int i16, TempSecureEditText tempSecureEditText) {
        this.f163041d = teenModePrivatePwdUI;
        this.f163042e = z16;
        this.f163043f = onFocusChangeListener;
        this.f163044g = i16;
        this.f163045h = tempSecureEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163041d;
        teenModePrivatePwdUI.hideVKB();
        boolean zIsFocused = view.isFocused();
        boolean z17 = this.f163042e;
        if (!zIsFocused || z17) {
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new a7(teenModePrivatePwdUI, z17, this.f163045h), 200L);
        } else {
            Object systemService = teenModePrivatePwdUI.getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new z6(teenModePrivatePwdUI, view, this.f163044g), 300L);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f163043f;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
