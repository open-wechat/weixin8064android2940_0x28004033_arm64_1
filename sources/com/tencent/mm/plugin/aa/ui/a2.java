package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class a2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f68371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f68372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f68373f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseAAPresenterActivity f68374g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(BaseAAPresenterActivity baseAAPresenterActivity, boolean z16, EditText editText, int i16) {
        super(false);
        this.f68374g = baseAAPresenterActivity;
        this.f68371d = z16;
        this.f68372e = editText;
        this.f68373f = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        BaseAAPresenterActivity baseAAPresenterActivity = this.f68374g;
        boolean zIsShown = ((WalletBaseUI) baseAAPresenterActivity).mKBLayout.isShown();
        EditText editText = this.f68372e;
        boolean z16 = this.f68371d;
        if (!zIsShown && !z16) {
            baseAAPresenterActivity.showTenpayKB();
            BaseAAPresenterActivity.Q6(baseAAPresenterActivity, editText);
            baseAAPresenterActivity.setKBMode(this.f68373f);
        } else if (z16) {
            baseAAPresenterActivity.hideTenpayKB();
            ((InputMethodManager) baseAAPresenterActivity.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
        }
    }
}
