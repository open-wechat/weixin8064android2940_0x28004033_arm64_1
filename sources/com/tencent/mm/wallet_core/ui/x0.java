package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class x0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f200906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f200907e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f200908f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f200909g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f200910h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200911i;

    public x0(WalletBaseUI walletBaseUI, boolean z16, View view, EditText editText, int i16, View.OnFocusChangeListener onFocusChangeListener) {
        this.f200911i = walletBaseUI;
        this.f200906d = z16;
        this.f200907e = view;
        this.f200908f = editText;
        this.f200909g = i16;
        this.f200910h = onFocusChangeListener;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        boolean zIsFocused = view.isFocused();
        WalletBaseUI walletBaseUI = this.f200911i;
        if (!zIsFocused || this.f200906d) {
            Pattern pattern = r1.f200865a;
            View view2 = this.f200907e;
            if (view2 instanceof EditHintPasswdView) {
                r1.r0(view2, walletBaseUI.mKeyboard);
            }
            new q3().postDelayed(new w0(this), 200L);
        } else {
            ((InputMethodManager) walletBaseUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new q3().postDelayed(new v0(this, view), 300L);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f200910h;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
