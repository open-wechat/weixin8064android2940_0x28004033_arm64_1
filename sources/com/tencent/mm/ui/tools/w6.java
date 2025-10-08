package com.tencent.mm.ui.tools;

import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f197487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k7 f197488e;

    public w6(k7 k7Var, FragmentActivity fragmentActivity) {
        this.f197488e = k7Var;
        this.f197487d = fragmentActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById;
        View currentFocus;
        IBinder windowToken;
        k7 k7Var = this.f197488e;
        if (k7Var.f197213f == null) {
            com.tencent.mm.sdk.platformtools.m2.s(k7Var.f197208a, "want to collapse search view, but search menu item is null", null);
            return;
        }
        FragmentActivity fragmentActivity = this.f197487d;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            k7Var.getClass();
            InputMethodManager inputMethodManager = (InputMethodManager) fragmentActivity.getSystemService("input_method");
            if (inputMethodManager != null && (currentFocus = fragmentActivity.getCurrentFocus()) != null && (windowToken = currentFocus.getWindowToken()) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        }
        View actionView = k7Var.f197213f.getActionView();
        if (actionView == null || (viewFindViewById = actionView.findViewById(R.id.d98)) == null) {
            return;
        }
        viewFindViewById.clearFocus();
    }
}
