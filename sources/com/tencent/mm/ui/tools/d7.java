package com.tencent.mm.ui.tools;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f197083d;

    /* renamed from: e */
    public final /* synthetic */ e7 f197084e;

    public d7(e7 e7Var, View view) {
        this.f197084e = e7Var;
        this.f197083d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((InputMethodManager) this.f197084e.f197105d.getSystemService("input_method")).showSoftInput(this.f197083d.findViewById(R.id.d98), 0);
    }
}
