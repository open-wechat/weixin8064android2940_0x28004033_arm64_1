package com.tencent.mm.plugin.webview.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class g implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174683d;

    public g(CreateAvatarUI createAvatarUI) {
        this.f174683d = createAvatarUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        CreateAvatarUI createAvatarUI = this.f174683d;
        if (!createAvatarUI.f173545t) {
            if (createAvatarUI.f173534f.getText().toString().equals("")) {
                createAvatarUI.enableOptionMenu(false);
                return;
            } else {
                createAvatarUI.enableOptionMenu(true);
                return;
            }
        }
        if (!createAvatarUI.f173534f.getText().toString().equals(createAvatarUI.f173547v) || createAvatarUI.f173548w) {
            createAvatarUI.enableOptionMenu(true);
        } else {
            createAvatarUI.enableOptionMenu(false);
        }
    }
}
