package com.tencent.mm.plugin.webview.ui.tools;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class e implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174046d;

    public e(CreateAvatarUI createAvatarUI) {
        this.f174046d = createAvatarUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 == 6 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            CreateAvatarUI createAvatarUI = this.f174046d;
            createAvatarUI.f173533e = (InputMethodManager) createAvatarUI.getSystemService("input_method");
            InputMethodManager inputMethodManager = createAvatarUI.f173533e;
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                createAvatarUI.f173533e.hideSoftInputFromWindow(createAvatarUI.getCurrentFocus().getWindowToken(), 0);
                createAvatarUI.f173534f.setCursorVisible(false);
                createAvatarUI.getWindow().getDecorView().requestFocus();
            }
        }
        return false;
    }
}
