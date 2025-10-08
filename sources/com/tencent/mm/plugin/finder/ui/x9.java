package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class x9 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderModifyNameUI f122240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f122241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f122242f;

    public x9(FinderModifyNameUI finderModifyNameUI, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f122240d = finderModifyNameUI;
        this.f122241e = f0Var;
        this.f122242f = h0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        FinderModifyNameUI finderModifyNameUI = this.f122240d;
        int i16 = finderModifyNameUI.E;
        if (i16 != 2 || editable == null) {
            if (i16 == 1) {
                finderModifyNameUI.V6();
                return;
            }
            return;
        }
        EditText editText = finderModifyNameUI.f120967r;
        if (editText == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        a45.f fVarB = a45.f.b(editText);
        int iU6 = finderModifyNameUI.U6();
        fVarB.f1004f = 1;
        fVarB.f1003e = iU6;
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        fVarB.f999a = true;
        fVarB.d(finderModifyNameUI);
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) editable.getSpans(0, editable.length(), ForegroundColorSpan.class);
        kotlin.jvm.internal.o.d(foregroundColorSpanArr);
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            editable.removeSpan(foregroundColorSpan);
        }
        j42.q0.f(editable.toString(), true, new w9(editable));
        EditText editText2 = finderModifyNameUI.f120967r;
        if (editText2 == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        Editable text = editText2.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        int i17 = 0;
        for (int i18 = 0; i18 < text.length(); i18++) {
            if (text.charAt(i18) == '\n') {
                i17++;
            }
        }
        int i19 = i17 + 1;
        Integer numValueOf = Integer.valueOf(i19);
        kotlin.jvm.internal.f0 f0Var = this.f122241e;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "afterText change %d, %d", numValueOf, Integer.valueOf(f0Var.f292775d));
        int i26 = finderModifyNameUI.H;
        kotlin.jvm.internal.h0 h0Var = this.f122242f;
        if (i19 > i26) {
            if (i19 > f0Var.f292775d) {
                f0Var.f292775d = i19;
                EditText editText3 = finderModifyNameUI.f120967r;
                if (editText3 == null) {
                    kotlin.jvm.internal.o.o("edit");
                    throw null;
                }
                String str = (String) h0Var.f292782d;
                editText3.setText(str != null ? str : "");
                EditText editText4 = finderModifyNameUI.f120967r;
                if (editText4 == null) {
                    kotlin.jvm.internal.o.o("edit");
                    throw null;
                }
                String str2 = (String) h0Var.f292782d;
                editText4.setSelection(str2 != null ? str2.length() : 0);
            } else {
                h0Var.f292782d = editable.toString();
                f0Var.f292775d = i19;
            }
            FinderModifyNameUI finderModifyNameUI2 = this.f122240d;
            String string = finderModifyNameUI2.getString(R.string.d0x, finderModifyNameUI2.getString(R.string.f5h));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            FinderModifyNameUI.Y6(finderModifyNameUI2, string, null, null, 6, null);
            return;
        }
        if (com.tencent.mm.ui.tools.q3.f(editable.toString()) <= finderModifyNameUI.G) {
            h0Var.f292782d = editable.toString();
            f0Var.f292775d = i19;
            return;
        }
        EditText editText5 = finderModifyNameUI.f120967r;
        if (editText5 == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        String str3 = (String) h0Var.f292782d;
        editText5.setText(str3 != null ? str3 : "");
        EditText editText6 = finderModifyNameUI.f120967r;
        if (editText6 == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        String str4 = (String) h0Var.f292782d;
        editText6.setSelection(str4 != null ? str4.length() : 0);
        FinderModifyNameUI finderModifyNameUI3 = this.f122240d;
        String string2 = finderModifyNameUI3.getString(R.string.mhr);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        FinderModifyNameUI.Y6(finderModifyNameUI3, string2, null, null, 6, null);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        Character chW0;
        FinderModifyNameUI finderModifyNameUI = this.f122240d;
        if (finderModifyNameUI.E == 2 && i18 == 1) {
            boolean z16 = false;
            if (charSequence != null && (chW0 = wk5.p0.w0(charSequence, i16)) != null && chW0.charValue() == '@') {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "at auto goto", null);
                Intent intent = new Intent();
                intent.putExtra("key_scene", 2);
                intent.putExtra("KEY_ENTER_SCENE", 1);
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).gf(finderModifyNameUI, 20001, intent, 3);
            }
        }
    }
}
