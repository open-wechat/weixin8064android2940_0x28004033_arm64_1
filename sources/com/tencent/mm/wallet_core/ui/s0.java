package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class s0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f200868d = true;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f200869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f200870f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f200871g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200872h;

    public s0(WalletBaseUI walletBaseUI, boolean z16, EditText editText, View.OnFocusChangeListener onFocusChangeListener) {
        this.f200872h = walletBaseUI;
        this.f200869e = z16;
        this.f200870f = editText;
        this.f200871g = onFocusChangeListener;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            ((InputMethodManager) this.f200872h.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new q3().postDelayed(new q0(this, view), 300L);
        } else {
            new q3().postDelayed(new r0(this), 200L);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f200871g;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
