package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f148557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f148558f;

    public p(a0 a0Var, EditText editText, com.tencent.mm.ui.widget.dialog.g0 g0Var) {
        this.f148558f = a0Var;
        this.f148556d = editText;
        this.f148557e = g0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = this.f148556d.length();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f148557e;
        if (length > 0) {
            g0Var.y(this.f148558f.f148304a.getResources().getColor(R.color.Link_100));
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
