package com.tencent.mm.wallet_core.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class a implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditHintView f200748d;

    public a(EditHintView editHintView) {
        this.f200748d = editHintView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        EditHintView editHintView = this.f200748d;
        if (editHintView.a() != editHintView.f200726t) {
            editHintView.getClass();
        }
        editHintView.b();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        EditHintView editHintView = this.f200748d;
        if (editHintView.f200732z == 4 && editHintView.a()) {
            editHintView.f200732z = 0;
            editHintView.f200716g.ClearInput();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
