package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f200767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f200768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f200769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200770g;

    public d0(WalletBaseUI walletBaseUI, boolean z16, int i16, EditText editText) {
        this.f200770g = walletBaseUI;
        this.f200767d = z16;
        this.f200768e = i16;
        this.f200769f = editText;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/WalletBaseUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBaseUI walletBaseUI = this.f200770g;
        boolean zIsShown = walletBaseUI.mKBLayout.isShown();
        boolean z16 = this.f200767d;
        if (!zIsShown && !z16) {
            walletBaseUI.showTenpayKB();
            walletBaseUI.setKBMode(this.f200768e);
        } else if (z16) {
            walletBaseUI.hideTenpayKB();
            ((InputMethodManager) walletBaseUI.getContext().getSystemService("input_method")).showSoftInput(this.f200769f, 0);
        }
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/WalletBaseUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
