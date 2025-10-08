package com.tencent.mm.plugin.ipcall.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes10.dex */
public class m implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ o f134453d;

    public m(o oVar) {
        this.f134453d = oVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) throws IOException {
        String strT1 = x8.T1(charSequence.toString());
        boolean zContains = strT1.contains(" ");
        o oVar = this.f134453d;
        if (zContains) {
            strT1 = strT1.replace(" ", "");
            oVar.f134476c.setText(x8.r(strT1));
        } else if ((!oVar.f134495v.equals(strT1) || i18 > 0) && x8.K0(strT1)) {
            oVar.f134495v = strT1;
            oVar.f134476c.setText("");
        }
        if (cz2.c.m(strT1)) {
            String strA = cz2.c.a(strT1);
            if (!x8.K0(strA)) {
                oVar.f134475b.setText("+" + strA);
                oVar.f134476c.setText(cz2.c.b(strT1));
            }
        } else if (!strT1.equals(oVar.f134495v)) {
            oVar.f134495v = strT1;
            oVar.f134476c.setText(strT1);
            TextView textView = oVar.f134475b;
            if (x8.K0(textView.getText().toString())) {
                textView.setText("+" + cz2.c.h());
            }
        }
        n nVar = oVar.f134474a;
        if (nVar != null) {
            String string = oVar.f134476c.getText().toString();
            IPCallDialUI iPCallDialUI = (IPCallDialUI) nVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "onModifyPhoneNumberByUser:phoneNumber:%s,mPhoneNumber:%s", string, iPCallDialUI.f134129r);
            int i19 = iPCallDialUI.f134135x;
            if (i19 == 2 || i19 == -1 || iPCallDialUI.f134129r.equals(string)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "modifyCountryCodeByUsder", null);
            iPCallDialUI.f134135x = 2;
            if (iPCallDialUI.f134134w == 1) {
                iPCallDialUI.f134134w = 2;
            } else {
                iPCallDialUI.f134134w = 4;
            }
        }
    }
}
