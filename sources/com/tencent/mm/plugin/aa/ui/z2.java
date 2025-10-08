package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class z2 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68685d;

    public z2(LaunchAAUI launchAAUI) {
        this.f68685d = launchAAUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        boolean zIsFocused = view.isFocused();
        LaunchAAUI launchAAUI = this.f68685d;
        if (zIsFocused) {
            launchAAUI.f68330q.setPadding(0, is4.a.b(launchAAUI.getContext(), 12), 0, is4.a.b(launchAAUI.getContext(), 16));
            launchAAUI.f68330q.setHint("");
            ((InputMethodManager) launchAAUI.getContext().getSystemService("input_method")).showSoftInput(launchAAUI.f68330q, 0);
        } else if (launchAAUI.f68330q.getText().length() > 0) {
            launchAAUI.f68330q.setPadding(0, is4.a.b(launchAAUI.getContext(), 12), 0, is4.a.b(launchAAUI.getContext(), 16));
        } else {
            launchAAUI.f68330q.setPadding(0, is4.a.b(launchAAUI.getContext(), 28), 0, is4.a.b(launchAAUI.getContext(), 16));
            launchAAUI.f68330q.setHint(launchAAUI.getString(R.string.g_z));
        }
    }
}
