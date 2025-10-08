package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class w implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f148684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f148685f;

    public w(a0 a0Var, EditText editText, com.tencent.mm.ui.widget.dialog.g0 g0Var) {
        this.f148685f = a0Var;
        this.f148683d = editText;
        this.f148684e = g0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = this.f148683d.length();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f148684e;
        if (length > 0) {
            g0Var.y(this.f148685f.f148304a.getResources().getColor(R.color.Link_100));
        } else {
            g0Var.y(-2141754475);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
