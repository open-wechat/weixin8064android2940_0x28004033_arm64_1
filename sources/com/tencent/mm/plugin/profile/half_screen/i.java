package com.tencent.mm.plugin.profile.half_screen;

import android.widget.TextView;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import yy0.t1;

/* loaded from: classes.dex */
public final class i implements i80.p {

    /* renamed from: a */
    public final /* synthetic */ ModDescriptionUI f144699a;

    /* renamed from: b */
    public final /* synthetic */ MMLimitedClearEditText f144700b;

    public i(ModDescriptionUI modDescriptionUI, MMLimitedClearEditText mMLimitedClearEditText) {
        this.f144699a = modDescriptionUI;
        this.f144700b = mMLimitedClearEditText;
    }

    @Override // i80.p
    public final void a(String str) {
        ModDescriptionUI modDescriptionUI = this.f144699a;
        modDescriptionUI.f144637t[1] = 1;
        if (!t1.b(str)) {
            modDescriptionUI.f144637t[2] = 1;
        }
        StringBuilder sb6 = new StringBuilder();
        MMLimitedClearEditText mMLimitedClearEditText = this.f144700b;
        sb6.append((Object) mMLimitedClearEditText.getText());
        sb6.append(str);
        mMLimitedClearEditText.setText(sb6.toString());
        mMLimitedClearEditText.clearFocus();
        TextView textView = modDescriptionUI.f144628h;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
