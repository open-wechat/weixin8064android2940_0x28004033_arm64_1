package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.EditText;

/* loaded from: classes12.dex */
public enum b {
    ;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(EditText editText, ge1.i iVar) {
        if (editText == 0 || iVar == null) {
            return;
        }
        Float f16 = iVar.f237710k;
        if (f16 != null && f16.floatValue() != editText.getTextSize()) {
            editText.setTextSize(iVar.f237710k.floatValue());
        }
        Integer num = iVar.f237709j;
        if (num != null) {
            editText.setTextColor(num.intValue());
        }
        if (iVar.f237708i == null) {
            editText.setBackground(null);
        } else if (editText.getBackground() == null || !(editText.getBackground() instanceof ColorDrawable) || ((ColorDrawable) editText.getBackground()).getColor() != iVar.f237708i.intValue()) {
            editText.setBackground(new ColorDrawable(iVar.f237708i.intValue()));
        }
        String str = iVar.f237714o;
        ge1.d dVar = ge1.d.NORMAL;
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                editText.setHint("");
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(iVar.f237714o);
                int length = iVar.f237714o.length();
                ge1.d dVar2 = (ge1.d) ge1.e.a(iVar.f237715p, ge1.d.class);
                if (dVar2 == null) {
                    dVar2 = dVar;
                }
                spannableStringBuilder.setSpan(new StyleSpan(dVar2.f237699d), 0, length, 18);
                if (iVar.f237717r != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iVar.f237717r.intValue()), 0, length, 18);
                }
                if (iVar.f237716q != null) {
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iVar.f237716q.intValue(), false), 0, length, 18);
                }
                editText.setHint(spannableStringBuilder);
            }
        }
        String str2 = iVar.f237712m;
        if (str2 != null) {
            ge1.d dVar3 = (ge1.d) ge1.e.a(str2, ge1.d.class);
            if (dVar3 != null) {
                dVar = dVar3;
            }
            Typeface typefaceCreate = Typeface.create("sans-serif", dVar.f237699d);
            if (typefaceCreate != null) {
                editText.setTypeface(typefaceCreate);
            }
        }
        ge1.h hVar = (ge1.h) ge1.e.a(iVar.f237707h, ge1.h.class);
        ge1.h hVar2 = ge1.h.LEFT;
        if (hVar == null) {
            hVar = hVar2;
        }
        s4 s4Var = (s4) editText;
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0) {
            ((d4) s4Var).j(3);
        } else if (iOrdinal == 1) {
            ((d4) s4Var).j(5);
        } else if (iOrdinal == 2) {
            ((d4) s4Var).j(1);
        }
        editText.setVisibility(l5.c(iVar.f237719t) ? 8 : 0);
        ((d4) s4Var).setFixed(l5.c(iVar.f237723x));
    }

    public static void b(EditText editText, int i16, int i17) {
        if (editText == null || editText.getEditableText() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandInputCommStyleHelper", "applySelection, invalid input %s", editText);
            return;
        }
        if (i16 <= -2) {
            i16 = editText.getSelectionStart();
        } else if (i16 == -1 || i16 > editText.getText().length()) {
            i16 = editText.getText().length();
        }
        if (i17 <= -2) {
            i17 = editText.getSelectionEnd();
        } else if (i17 == -1 || i17 > editText.getText().length()) {
            i17 = editText.getText().length();
        }
        if (i16 > i17) {
            i16 = i17;
        }
        Selection.removeSelection(editText.getEditableText());
        editText.setSelection(i16, i17);
    }

    public static b valueOf(String str) {
        s.e.a(Enum.valueOf(b.class, str));
        return null;
    }
}
