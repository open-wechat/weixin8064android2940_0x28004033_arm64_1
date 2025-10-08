package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r1 f148587d;

    /* renamed from: e */
    public final /* synthetic */ EditText f148588e;

    /* renamed from: f */
    public final /* synthetic */ a0 f148589f;

    public q(a0 a0Var, com.tencent.mm.ui.widget.dialog.r1 r1Var, EditText editText) {
        this.f148589f = a0Var;
        this.f148587d = r1Var;
        this.f148588e = editText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = this.f148587d;
        if (r1Var.f198589c != null) {
            if (this.f148588e.length() > 0) {
                r1Var.f198589c.y(this.f148589f.f148304a.getResources().getColor(R.color.Link_100));
                r1Var.f198589c.g(-1).setEnabled(true);
            } else {
                r1Var.f198589c.y(-2141754475);
                r1Var.f198589c.g(-1).setEnabled(false);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
