package com.tencent.mm.ui.tools;

import android.text.Editable;
import android.widget.EditText;

/* loaded from: classes12.dex */
public class l implements y45.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197229a;

    public l(ActionBarSearchView actionBarSearchView) {
        this.f197229a = actionBarSearchView;
    }

    public void a(EditText editText, int i16, int i17) {
        EditText editText2;
        zb zbVar = this.f197229a.f196744i;
        if (zbVar.f197577e && (editText2 = (EditText) zbVar.f197574b.get()) != null && editText == editText2) {
            Editable text = editText2.getText();
            int selectionStart = editText2.getSelectionStart();
            int selectionEnd = editText2.getSelectionEnd();
            if (selectionStart < 0 || selectionEnd < selectionStart) {
                return;
            }
            if (selectionStart == selectionEnd) {
                yb ybVarC = zbVar.c(text, selectionStart);
                if (ybVarC == null || !ybVarC.f197537c) {
                    return;
                }
                editText2.setTextKeepState(text);
                editText2.setSelection(ybVarC.f197535a + ybVarC.f197536b);
                return;
            }
            yb ybVarC2 = zbVar.c(text, selectionStart);
            if (ybVarC2 != null && ybVarC2.f197537c) {
                selectionStart = ybVarC2.f197535a + ybVarC2.f197536b;
            }
            if (selectionStart >= selectionEnd) {
                editText2.setTextKeepState(text);
                editText2.setSelection(selectionStart);
                return;
            }
            yb ybVarC3 = zbVar.c(text, selectionEnd);
            if (ybVarC3 == null || !ybVarC3.f197537c) {
                return;
            }
            editText2.setTextKeepState(text);
            editText2.setSelection(selectionStart, ybVarC3.f197535a);
        }
    }
}
