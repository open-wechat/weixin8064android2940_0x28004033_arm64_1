package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class m5 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164169d;

    public m5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164169d = textStatusDoWhatActivityV2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164169d;
        EditText editText = textStatusDoWhatActivityV2.f163614s1;
        if (editText != null) {
            editText.removeTextChangedListener(textStatusDoWhatActivityV2.f163618u1);
        }
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        if (mMEditText != null) {
            mMEditText.removeTextChangedListener(textStatusDoWhatActivityV2.f163618u1);
        }
        String strValueOf = String.valueOf(editable);
        boolean z16 = false;
        nt1.m mVar = new nt1.m(String.valueOf(editable), 0);
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        int iA = mVar.a(o3Var);
        textStatusDoWhatActivityV2.N6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "afterTextChanged inputCount:" + iA, null);
        String.valueOf(editable);
        int i16 = textStatusDoWhatActivityV2.f163610q1;
        if (iA > i16) {
            String strB = mVar.b(i16, o3Var);
            EditText editText2 = textStatusDoWhatActivityV2.D;
            if (editText2 == null && (editText2 = textStatusDoWhatActivityV2.f163614s1) == null) {
                editText2 = null;
            }
            if (editText2 != null) {
                editText2.setText(z05.d.a(textStatusDoWhatActivityV2, strB));
                editText2.setSelection(editText2.getText().length());
            }
            s44.d1 d1Var = textStatusDoWhatActivityV2.f163605o;
            if (d1Var != null) {
                d1Var.f218990q++;
            }
            TextView textView = textStatusDoWhatActivityV2.S6().f163475m;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = textStatusDoWhatActivityV2.f163599g;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            WxRecyclerView wxRecyclerView = textStatusDoWhatActivityV2.f163598f;
            if (wxRecyclerView != null) {
                wxRecyclerView.performHapticFeedback(3, 2);
            }
        } else {
            TextView textView3 = textStatusDoWhatActivityV2.S6().f163475m;
            if (textView3 != null) {
                textView3.setVisibility(4);
            }
            TextView textView4 = textStatusDoWhatActivityV2.f163599g;
            if (textView4 != null) {
                textView4.setVisibility(4);
            }
            HashMap map = textStatusDoWhatActivityV2.f163607p0;
            if (map != null) {
                if (textStatusDoWhatActivityV2.T6().y()) {
                    if (map.containsKey(strValueOf)) {
                        String str = (String) map.get(strValueOf);
                        textStatusDoWhatActivityV2.P = str != null ? str : "userdefine";
                        p64.f.U(textStatusDoWhatActivityV2.T6(), textStatusDoWhatActivityV2.G, textStatusDoWhatActivityV2.P, null, null, null, false, false, 124, null);
                    } else {
                        textStatusDoWhatActivityV2.P = "userdefine";
                        p64.f.U(textStatusDoWhatActivityV2.T6(), textStatusDoWhatActivityV2.G, textStatusDoWhatActivityV2.P, null, null, null, false, false, 124, null);
                    }
                } else if (textStatusDoWhatActivityV2.T6().w()) {
                    if (map.containsKey(strValueOf)) {
                        String str2 = (String) map.get(strValueOf);
                        p64.f.U(p64.i.a(), textStatusDoWhatActivityV2.f163616t1, str2, null, null, null, false, false, 124, null);
                        textStatusDoWhatActivityV2.f163604n = new a64.d(strValueOf, str2);
                    } else {
                        p64.f.U(p64.i.a(), textStatusDoWhatActivityV2.f163616t1, "userdefine", null, null, null, false, false, 124, null);
                        textStatusDoWhatActivityV2.f163604n = new a64.d(strValueOf, "userdefine");
                    }
                }
            }
        }
        EditText editText3 = textStatusDoWhatActivityV2.f163614s1;
        if (editText3 != null) {
            editText3.addTextChangedListener(textStatusDoWhatActivityV2.f163618u1);
        }
        MMEditText mMEditText2 = textStatusDoWhatActivityV2.D;
        if (mMEditText2 != null) {
            mMEditText2.addTextChangedListener(textStatusDoWhatActivityV2.f163618u1);
        }
        View view = textStatusDoWhatActivityV2.f163612r1;
        Button button = view != null ? (Button) view.findViewById(R.id.c9z) : null;
        if (button != null) {
            if (editable != null && editable.length() == 0) {
                z16 = true;
            }
            button.setEnabled(!z16);
        }
        textStatusDoWhatActivityV2.P6();
        MMEditText mMEditText3 = textStatusDoWhatActivityV2.D;
        if (mMEditText3 != null) {
            mMEditText3.getText();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string;
        Objects.toString(charSequence);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164169d;
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        if (mMEditText != null) {
            boolean z16 = false;
            if (charSequence != null && (string = charSequence.toString()) != null) {
                if (!(string.length() == 0)) {
                    z16 = true;
                }
            }
            if (z16) {
                mMEditText.setHint("");
            } else {
                mMEditText.setHint(textStatusDoWhatActivityV2.getString(R.string.jva));
            }
        }
    }
}
