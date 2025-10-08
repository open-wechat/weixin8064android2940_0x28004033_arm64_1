package com.tencent.mm.ui.tools;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class k implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197194d;

    public k(ActionBarSearchView actionBarSearchView) {
        this.f197194d = actionBarSearchView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        EditText editText;
        yb ybVarC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ActionBarSearchView$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        boolean z16 = false;
        if (i16 != 67) {
            ie0.a.i(false, this, "com/tencent/mm/ui/tools/ActionBarSearchView$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        zb zbVar = this.f197194d.f196744i;
        if (zbVar.f197577e && (editText = (EditText) zbVar.f197574b.get()) != null && zbVar.f197573a != null) {
            Editable text = editText.getText();
            int selectionStart = editText.getSelectionStart();
            if (selectionStart == editText.getSelectionEnd() && (ybVarC = zbVar.c(text, selectionStart)) != null && ybVarC.f197537c) {
                int i17 = ybVarC.f197536b;
                int i18 = ybVarC.f197535a;
                text.delete(i18, i17 + i18);
                editText.setTextKeepState(text);
                editText.setSelection(i18);
                z16 = true;
            }
        }
        ie0.a.i(z16, this, "com/tencent/mm/ui/tools/ActionBarSearchView$6", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return z16;
    }
}
