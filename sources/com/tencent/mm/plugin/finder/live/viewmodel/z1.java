package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e2 f111083d;

    public z1(e2 e2Var) {
        this.f111083d = e2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e2 e2Var = this.f111083d;
        EditText editText = e2Var.f110609n;
        if (editText != null) {
            editText.requestFocus();
        }
        AppCompatActivity appCompatActivity = e2Var.f110602d;
        MMActivity mMActivity = appCompatActivity instanceof MMActivity ? (MMActivity) appCompatActivity : null;
        if (mMActivity != null) {
            mMActivity.showVKB();
        }
    }
}
