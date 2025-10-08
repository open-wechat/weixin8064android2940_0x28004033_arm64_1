package com.tencent.mm.ui.base.preference;

import android.content.DialogInterface;
import android.widget.EditText;

/* loaded from: classes9.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f186251d;

    /* renamed from: e */
    public final /* synthetic */ EditPreference f186252e;

    public m(EditPreference editPreference, EditText editText) {
        this.f186252e = editPreference;
        this.f186251d = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EditPreference editPreference = this.f186252e;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = editPreference.M;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        editPreference.N = this.f186251d.getText().toString();
        o oVar = editPreference.L;
        if (oVar != null) {
            oVar.a(true);
        }
        q0 q0Var = editPreference.K;
        if (q0Var != null) {
            q0Var.a(editPreference, editPreference.N);
        }
    }
}
