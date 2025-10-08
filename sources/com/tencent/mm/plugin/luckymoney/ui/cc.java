package com.tencent.mm.plugin.luckymoney.ui;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class cc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f138136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f138137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f138138f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditText f138139g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138140h;

    public cc(WcPayKeyboard wcPayKeyboard, View view, boolean z16, EditText editText, LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138136d = wcPayKeyboard;
        this.f138137e = view;
        this.f138138f = z16;
        this.f138139g = editText;
        this.f138140h = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcPayKeyboard wcPayKeyboard = this.f138136d;
        ObjectAnimator objectAnimator = wcPayKeyboard.F;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        ObjectAnimator objectAnimator2 = wcPayKeyboard.G;
        if (objectAnimator2 != null) {
            objectAnimator2.end();
        }
        boolean zIsShown = wcPayKeyboard.isShown();
        View view = this.f138137e;
        if (!zIsShown && view.isShown()) {
            wcPayKeyboard.setIsOnlySupportInteger(this.f138138f);
            wcPayKeyboard.u();
        }
        wcPayKeyboard.setInputEditText(this.f138139g);
        Object systemService = this.f138140h.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
