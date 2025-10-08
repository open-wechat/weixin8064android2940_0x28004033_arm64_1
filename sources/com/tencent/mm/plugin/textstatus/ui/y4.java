package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class y4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDoWhatActivity f164455d;

    public y4(TextStatusDoWhatActivity textStatusDoWhatActivity) {
        this.f164455d = textStatusDoWhatActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f164455d;
        EditText editText = textStatusDoWhatActivity.f163591y;
        if (editText != null) {
            editText.removeTextChangedListener(textStatusDoWhatActivity.A);
        }
        String strValueOf = String.valueOf(editable);
        int iE = com.tencent.mm.ui.tools.q3.e(strValueOf, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
        textStatusDoWhatActivity.M6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivity", "afterTextChanged inputCount:" + iE, null);
        String strValueOf2 = String.valueOf(editable);
        int i16 = textStatusDoWhatActivity.f163589w;
        boolean z16 = false;
        if (iE > i16) {
            String strH = com.tencent.mm.ui.tools.q3.h(strValueOf2, i16);
            if (editable != null) {
                editable.replace(strH.length(), strValueOf2.length(), "");
            }
            TextView textView = textStatusDoWhatActivity.C;
            if (textView != null) {
                textView.setVisibility(0);
            }
            s44.d1 d1Var = textStatusDoWhatActivity.f163579m;
            if (d1Var != null) {
                d1Var.f218990q++;
            }
        } else {
            TextView textView2 = textStatusDoWhatActivity.C;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            HashMap map = textStatusDoWhatActivity.f163586t;
            if (map != null) {
                if (map.containsKey(strValueOf)) {
                    String str = (String) map.get(strValueOf);
                    p64.f.U(p64.i.a(), textStatusDoWhatActivity.f163592z, str, null, null, null, false, false, 124, null);
                    textStatusDoWhatActivity.f163578i = new a64.d(strValueOf, str);
                } else {
                    p64.f.U(p64.i.a(), textStatusDoWhatActivity.f163592z, "userdefine", null, null, null, false, false, 124, null);
                    textStatusDoWhatActivity.f163578i = new a64.d(strValueOf, "userdefine");
                }
            }
        }
        EditText editText2 = textStatusDoWhatActivity.f163591y;
        if (editText2 != null) {
            editText2.addTextChangedListener(textStatusDoWhatActivity.A);
        }
        View view = textStatusDoWhatActivity.f163590x;
        Button button = view != null ? (Button) view.findViewById(R.id.c9z) : null;
        if (button == null) {
            return;
        }
        if (editable != null && editable.length() == 0) {
            z16 = true;
        }
        button.setEnabled(!z16);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
