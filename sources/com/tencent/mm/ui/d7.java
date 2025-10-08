package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditText;

/* loaded from: classes9.dex */
public class d7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f195395d;

    public d7(f7 f7Var) {
        this.f195395d = f7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        f7 f7Var = this.f195395d;
        String string = f7Var.f195464e.getText().toString();
        f7Var.f195464e.setText("");
        f7Var.f195464e.clearFocus();
        MMLimitedClearEditText mMLimitedClearEditText = f7Var.f195464e;
        int i17 = yy0.t1.f440489a;
        MMFragmentActivity mMFragmentActivity = f7Var.f195460a;
        if (mMLimitedClearEditText != null && (inputMethodManager = (InputMethodManager) mMFragmentActivity.getSystemService("input_method")) != null && (windowToken = mMLimitedClearEditText.getWindowToken()) != null) {
            try {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Util", "hide VKB(View) exception %s", e16);
            }
        }
        if (string == null || string.equals("")) {
            tw4.e1.m(mMFragmentActivity, R.string.k67, R.string.f46545yv, new b7(this));
            return;
        }
        if (f7Var.f195468i == null) {
            f7Var.f195468i = new a7(f7Var);
        }
        nt0.n8.e().a(384, f7Var.f195468i);
        com.tencent.mm.modelsimple.m1 m1Var = new com.tencent.mm.modelsimple.m1(1, string, "", "", "", false);
        nt0.n8.e().g(m1Var);
        f7Var.f195466g = tw4.e1.P(f7Var.f195460a, f7Var.c(R.string.f46545yv), f7Var.c(R.string.irw), true, true, new c7(this, m1Var));
    }
}
