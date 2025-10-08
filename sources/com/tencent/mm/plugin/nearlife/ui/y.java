package com.tencent.mm.plugin.nearlife.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class y implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143527d;

    public y(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143527d = nearLifeCreatePoiUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143527d;
        if (nearLifeCreatePoiUI.f143446m.getText().toString().trim().length() == 0 || nearLifeCreatePoiUI.f143447n.getText().toString().trim().length() == 0 || nearLifeCreatePoiUI.f143448o.getText().toString().trim().length() == 0) {
            nearLifeCreatePoiUI.enableOptionMenu(0, false);
        } else {
            nearLifeCreatePoiUI.enableOptionMenu(0, true);
        }
    }
}
